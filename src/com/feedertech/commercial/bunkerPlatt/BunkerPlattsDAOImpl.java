package com.feedertech.commercial.bunkerPlatt;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFDataFormat;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.bunkerRequest.BunkerRequestBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.master.port.PortMasterMsgUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class BunkerPlattsDAOImpl implements BunkerPlattsDAO {
	// private final static Logger LOGGER =
	// LoggerFactory.getLogger(TenderCalendarDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	ExportLogDAO exportdao;
	

	@SuppressWarnings("deprecation")
	@Override
	public BunkerPlattsResultBean getListME(BunkerPlatts bean) throws CustomException {

		BunkerPlattsResultBean Bean = new BunkerPlattsResultBean();
		try {			
			//Bean.setPsaList(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST_PSA, new BeanPropertyRowMapper<>(BunkerPlatts.class)));
			//Bean.setDataList(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST, new BeanPropertyRowMapper<>(BunkerPlatts.class)));
			String condition = " and 1=1 ";
			boolean validtn = false;
			if (bean.getFromDateFilter() != null && !bean.getFromDateFilter().isEmpty()) {
				condition += " and from_date::date>=to_date('"+bean.getFromDateFilter()+"','DD/MM/YYYY')";
				validtn = true;
			}
			if (bean.getToDateFilter() != null && !bean.getToDateFilter().isEmpty()) {
				condition += " and from_date::date<=to_date('"+bean.getToDateFilter()+"','DD/MM/YYYY')";
				validtn = true;
			}
			if (!validtn) {
				condition = " group by from_date  order by from_date desc limit 10 ";
			} else {
				condition += " group by from_date  order by from_date desc ";
			}
			
			Bean.setDataListME(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST_NEW_WITH_DIFFERENCE_MiddleEast + condition, new BeanPropertyRowMapper<>(BunkerPlatts.class)));

			for (BunkerPlatts beanInn : Bean.getDataListME()) {
				if (beanInn.getPort().contains("-")) {
					String[] portValues = beanInn.getPort().split("-");
					String[] lowSulphur = beanInn.getLowsulphur().split("-");
					String[] mgSulphur = beanInn.getMgsulphur().split("-");
					String[] mgoHighSulphur = beanInn.getMgohighsulphur().split("-");
					String[] highSulphur = beanInn.getHighsulphur().split("-");
					String[] mopsSulphur = beanInn.getMopssulphur().split("-");
					String[] bioFuel = beanInn.getBiofuel().split("-");
					String[] bioFuelUcome = beanInn.getBiofuelUcome().split("-");
					String[] bioFuelFame = beanInn.getBiofuelFame().split("-");

					String[] lowSulphurDiff = beanInn.getLowsulphurDiff().split("#");
					String[] mgSulphurDiff = beanInn.getMgsulphurDiff().split("#");
					String[] mgoHighSulphurDiff = beanInn.getMgohighsulphurDiff().split("#");
					String[] highSulphurDiff = beanInn.getHighsulphurDiff().split("#");
					String[] mopsSulphurDiff = beanInn.getMopssulphurDiff().split("#");
					String[] mopsSulphurPrevValue = beanInn.getMopssulphurPrevValue().split("#");
					String[] bioFuelDiff = beanInn.getBioFuelDiff().split("#");
					String[] bioFuelUcomeDiff = beanInn.getBioFuelUcomeDiff().split("#");
					String[] bioFuelFameDiff = beanInn.getBioFuelFameDiff().split("#");
					for (int i=0; i<portValues.length; i++) {
						if (portValues[i].equalsIgnoreCase("AEFUJ")) {
							beanInn.setVlsfoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsFUJ(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelFUJ(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeFUJ(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameFUJ(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsFUJPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("AEKLF")) {
							beanInn.setVlsfoKHOR(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoKHOR(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoKHOR(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoKHOR(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsKHOR(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelKHOR(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeKHOR(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameKHOR(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsKHORPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("INNSA")) {
							beanInn.setVlsfoMUM(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoMUM(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoMUM(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoMUM(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsMUM(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelMUM(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeMUM(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameMUM(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsMUMPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("LKCMB")) {
							beanInn.setVlsfoCOL(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoCOL(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoCOL(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoCOL(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsCOL(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelCOL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeCOL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameCOL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsCOLPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("KWSAA")) {
							beanInn.setVlsfoKUWA(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoKUWA(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoKUWA(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoKUWA(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsKUWA(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelKUWA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeKUWA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameKUWA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsKUWAPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						}
					}					
				} else {
					if (beanInn.getPort().equalsIgnoreCase("AEFUJ")) {
						beanInn.setVlsfoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsFUJPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("AEKLF")) {
						beanInn.setVlsfoKHOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoKHOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoKHOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoKHOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsKHOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelKHOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeKHOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameKHOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsKHORPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameKHORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("INNSA")) {
						beanInn.setVlsfoMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsMUMPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("LKCMB")) {
						beanInn.setVlsfoCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsCOLPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("KWSAA")) {
						beanInn.setVlsfoKUWA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoKUWA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoKUWA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoKUWA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsKUWA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelKUWA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeKUWA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameKUWA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsKUWAPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameKUWADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		try {
			auditLogDao.auditLogForInsertList("","F3607","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}		
		return Bean;
	}
	

	@SuppressWarnings("deprecation")
	@Override
	public BunkerPlattsResultBean getListAP(BunkerPlatts bean) throws CustomException {

		BunkerPlattsResultBean Bean = new BunkerPlattsResultBean();
		try {			
			//Bean.setPsaList(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST_PSA, new BeanPropertyRowMapper<>(BunkerPlatts.class)));
			//Bean.setDataList(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST, new BeanPropertyRowMapper<>(BunkerPlatts.class)));
			String condition = " and 1=1 ";
			boolean validtn = false;
			if (bean.getFromDateFilter() != null && !bean.getFromDateFilter().isEmpty()) {
				condition += " and from_date::date>=to_date('"+bean.getFromDateFilter()+"','DD/MM/YYYY')";
				validtn = true;
			}
			if (bean.getToDateFilter() != null && !bean.getToDateFilter().isEmpty()) {
				condition += " and from_date::date<=to_date('"+bean.getToDateFilter()+"','DD/MM/YYYY')";
				validtn = true;
			}
			if (!validtn) {
				condition = " group by from_date  order by from_date desc limit 10 ";
			} else {
				condition += " group by from_date  order by from_date desc ";
			}
			
			Bean.setDataListAP(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST_NEW_WITH_DIFFERENCE_AsiaPacific + condition, new BeanPropertyRowMapper<>(BunkerPlatts.class)));

			for (BunkerPlatts beanInn : Bean.getDataListAP()) {
				if (beanInn.getPort().contains("-")) {
					String[] portValues = beanInn.getPort().split("-");
					String[] lowSulphur = beanInn.getLowsulphur().split("-");
					String[] mgSulphur = beanInn.getMgsulphur().split("-");
					String[] mgoHighSulphur = beanInn.getMgohighsulphur().split("-");
					String[] highSulphur = beanInn.getHighsulphur().split("-");
					String[] mopsSulphur = beanInn.getMopssulphur().split("-");
					String[] bioFuel = beanInn.getBiofuel().split("-");
					String[] bioFuelUcome = beanInn.getBiofuelUcome().split("-");
					String[] bioFuelFame = beanInn.getBiofuelFame().split("-");

					String[] lowSulphurDiff = beanInn.getLowsulphurDiff().split("#");
					String[] mgSulphurDiff = beanInn.getMgsulphurDiff().split("#");
					String[] mgoHighSulphurDiff = beanInn.getMgohighsulphurDiff().split("#");
					String[] highSulphurDiff = beanInn.getHighsulphurDiff().split("#");
					String[] mopsSulphurDiff = beanInn.getMopssulphurDiff().split("#");
					String[] mopsSulphurPrevValue = beanInn.getMopssulphurPrevValue().split("#");
					String[] bioFuelDiff = beanInn.getBioFuelDiff().split("#");
					String[] bioFuelUcomeDiff = beanInn.getBioFuelUcomeDiff().split("#");
					String[] bioFuelFameDiff = beanInn.getBioFuelFameDiff().split("#");
					for (int i=0; i<portValues.length; i++) {
						if (portValues[i].equalsIgnoreCase("SGSIN")) {
							beanInn.setVlsfoSIN(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoSIN(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoSIN(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoSIN(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsSIN(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelSIN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeSIN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameSIN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsSINPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("KRKAN")) {
							beanInn.setVlsfoSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsSKOREAPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("KRINC")) {
							beanInn.setVlsfoSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsSKOREAWPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("CNSHA")) {
							beanInn.setVlsfoSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsSHANKAIPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("HKHKG")) {
							beanInn.setVlsfoHONKON(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoHONKON(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoHONKON(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoHONKON(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsHONKON(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelHONKON(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeHONKON(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameHONKON(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsHONKONPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("OSAKA")) {
							beanInn.setVlsfoJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsJAPANPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("JPFKY")) {
							beanInn.setVlsfoWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsWJAPANPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("KRPUS")) {
							beanInn.setVlsfoBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsBUSANPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("CNZOS")) {
							beanInn.setVlsfoZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsZHOUSPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("AUMEL")) {
							beanInn.setVlsfoMELBON(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoMELBON(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoMELBON(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoMELBON(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsMELBON(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelMELBON(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeMELBON(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameMELBON(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsMELBONPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("AUSYD")) {
							beanInn.setVlsfoSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsSYDNYPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						}
					}					
				} else {
					if (beanInn.getPort().equalsIgnoreCase("SGSIN")) {
						beanInn.setVlsfoSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsSINPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("KRKAN")) {
						beanInn.setVlsfoSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSKOREA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsSKOREAPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSKOREADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("KRINC")) {
						beanInn.setVlsfoSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSKOREAW(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsSKOREAWPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSKOREAWDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("CNSHA")) {
						beanInn.setVlsfoSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSHANKAI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsSHANKAIPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSHANKAIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("HKHKG")) {
						beanInn.setVlsfoHONKON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoHONKON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoHONKON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoHONKON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsHONKON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelHONKON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeHONKON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameHONKON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsHONKONPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameHONKONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("OSAKA")) {
						beanInn.setVlsfoJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsJAPANPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("JPFKY")) {
						beanInn.setVlsfoWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameWJAPAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsWJAPANPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameWJAPANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("KRPUS")) {
						beanInn.setVlsfoBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameBUSAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsBUSANPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameBUSANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("CNZOS")) {
						beanInn.setVlsfoZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameZHOUS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsZHOUSPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameZHOUSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("AUMEL")) {
						beanInn.setVlsfoMELBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMELBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMELBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMELBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMELBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelMELBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeMELBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameMELBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsMELBONPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameMELBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("AUSYD")) {
						beanInn.setVlsfoSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSYDNY(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsSYDNYPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSYDNYDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return Bean;
	}
	

	@SuppressWarnings("deprecation")
	@Override
	public BunkerPlattsResultBean getListEurope(BunkerPlatts bean) throws CustomException {

		BunkerPlattsResultBean Bean = new BunkerPlattsResultBean();
		try {			
			//Bean.setPsaList(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST_PSA, new BeanPropertyRowMapper<>(BunkerPlatts.class)));
			//Bean.setDataList(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST, new BeanPropertyRowMapper<>(BunkerPlatts.class)));
			String condition = " and 1=1 ";
			boolean validtn = false;
			if (bean.getFromDateFilter() != null && !bean.getFromDateFilter().isEmpty()) {
				condition += " and from_date::date>=to_date('"+bean.getFromDateFilter()+"','DD/MM/YYYY')";
				validtn = true;
			}
			if (bean.getToDateFilter() != null && !bean.getToDateFilter().isEmpty()) {
				condition += " and from_date::date<=to_date('"+bean.getToDateFilter()+"','DD/MM/YYYY')";
				validtn = true;
			}
			if (!validtn) {
				condition = " group by from_date  order by from_date desc limit 10 ";
			} else {
				condition += " group by from_date  order by from_date desc ";
			}
			
			Bean.setDataListEurope(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST_NEW_WITH_DIFFERENCE_Europe + condition, new BeanPropertyRowMapper<>(BunkerPlattsBeanEurope.class)));

			for (BunkerPlattsBeanEurope beanInn : Bean.getDataListEurope()) {
				if (beanInn.getPort().contains("-")) {
					String[] portValues = beanInn.getPort().split("-");
					String[] lowSulphur = beanInn.getLowsulphur().split("-");
					String[] mgSulphur = beanInn.getMgsulphur().split("-");
					String[] mgoHighSulphur = beanInn.getMgohighsulphur().split("-");
					String[] highSulphur = beanInn.getHighsulphur().split("-");
					String[] mopsSulphur = beanInn.getMopssulphur().split("-");
					String[] bioFuel = beanInn.getBiofuel().split("-");
					String[] bioFuelUcome = beanInn.getBiofuelUcome().split("-");
					String[] bioFuelFame = beanInn.getBiofuelFame().split("-");

					String[] lowSulphurDiff = beanInn.getLowsulphurDiff().split("#");
					String[] mgSulphurDiff = beanInn.getMgsulphurDiff().split("#");
					String[] mgoHighSulphurDiff = beanInn.getMgohighsulphurDiff().split("#");
					String[] highSulphurDiff = beanInn.getHighsulphurDiff().split("#");
					String[] mopsSulphurDiff = beanInn.getMopssulphurDiff().split("#");
					String[] mopsSulphurPrevValue = beanInn.getMopssulphurPrevValue().split("#");
					String[] bioFuelDiff = beanInn.getBioFuelDiff().split("#");
					String[] bioFuelUcomeDiff = beanInn.getBioFuelUcomeDiff().split("#");
					String[] bioFuelFameDiff = beanInn.getBioFuelFameDiff().split("#");
					for (int i=0; i<portValues.length; i++) {
						if (portValues[i].equalsIgnoreCase("ESALG")) {
							beanInn.setVlsfoALG(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoALG(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoALG(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoALG(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsALG(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelALG(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeALG(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameALG(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsALGPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("GIGIB")) {
							beanInn.setVlsfoGIB(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoGIB(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoGIB(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoGIB(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsGIB(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelGIB(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeGIB(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameGIB(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsGIBPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("BEANR")) {
							beanInn.setVlsfoANTWER(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoANTWER(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoANTWER(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoANTWER(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsANTWER(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelANTWER(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeANTWER(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameANTWER(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsANTWERPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("FRIRK")) {
							beanInn.setVlsfoDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsDUNKIPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("ZADUR")) {
							beanInn.setVlsfoDURB(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoDURB(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoDURB(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoDURB(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsDURB(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelDURB(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeDURB(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameDURB(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsDURBPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("SEGOT")) {
							beanInn.setVlsfoGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsGOTHENPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("PLGDN")) {
							beanInn.setVlsfoGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsGDANSKPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("DEHAM")) {
							beanInn.setVlsfoHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsHAMBUPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("TRIST")) {
							beanInn.setVlsfoISTAN(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoISTAN(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoISTAN(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoISTAN(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsISTAN(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelISTAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeISTAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameISTAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsISTANPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("ESLPA")) {
							beanInn.setVlsfoLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsLASPALPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("PTLIS")) {
							beanInn.setVlsfoLISBON(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoLISBON(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoLISBON(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoLISBON(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsLISBON(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelLISBON(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeLISBON(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameLISBON(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsLISBONPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("TGLFW")) {
							beanInn.setVlsfoLOME(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoLOME(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoLOME(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoLOME(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsLOME(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelLOME(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeLOME(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameLOME(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsLOMEPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("MTMAR")) {
							beanInn.setVlsfoMALTA(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoMALTA(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoMALTA(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoMALTA(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsMALTA(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelMALTA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeMALTA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameMALTA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsMALTAPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("GRPIR")) {
							beanInn.setVlsfoPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomePIRAE(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfamePIRAE(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsPIRAEPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomePIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfamePIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("NLRTM")) {
							beanInn.setVlsfoROTT(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoROTT(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoROTT(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoROTT(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsROTT(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelROTT(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeROTT(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameROTT(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsROTTPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("FOBMED")) {
							beanInn.setVlsfoFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsFOBMEDPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						}
					}					
				} else {
					if (beanInn.getPort().equalsIgnoreCase("ESALG")) {
						beanInn.setVlsfoALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsALGPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("GIGIB")) {
						beanInn.setVlsfoGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsGIBPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("BEANR")) {
						beanInn.setVlsfoANTWER(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoANTWER(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoANTWER(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoANTWER(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsANTWER(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelANTWER(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeANTWER(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameANTWER(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsANTWERPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameANTWERDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("FRIRK")) {
						beanInn.setVlsfoDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameDUNKI(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsDUNKIPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameDUNKIDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("ZADUR")) {
						beanInn.setVlsfoDURB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoDURB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoDURB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoDURB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsDURB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelDURB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeDURB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameDURB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsDURBPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameDURBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("SEGOT")) {
						beanInn.setVlsfoGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameGOTHEN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsGOTHENPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameGOTHENDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("PLGDN")) {
						beanInn.setVlsfoGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameGDANSK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsGDANSKPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameGDANSKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("DEHAM")) {
						beanInn.setVlsfoHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameHAMBU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsHAMBUPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameHAMBUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("TRIST")) {
						beanInn.setVlsfoISTAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoISTAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoISTAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoISTAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsISTAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelISTAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeISTAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameISTAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsISTANPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameISTANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("ESLPA")) {
						beanInn.setVlsfoLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameLASPAL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsLASPALPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameLASPALDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("PTLIS")) {
						beanInn.setVlsfoLISBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoLISBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoLISBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoLISBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsLISBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelLISBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeLISBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameLISBON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsLISBONPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameLISBONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("TGLFW")) {
						beanInn.setVlsfoLOME(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoLOME(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoLOME(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoLOME(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsLOME(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelLOME(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeLOME(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameLOME(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsLOMEPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("MTMAR")) {
						beanInn.setVlsfoMALTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMALTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMALTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMALTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMALTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelMALTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeMALTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameMALTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsMALTAPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameMALTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("GRPIR")) {
						beanInn.setVlsfoPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomePIRAE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfamePIRAE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsPIRAEPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomePIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfamePIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("NLRTM")) {
						beanInn.setVlsfoROTT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoROTT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoROTT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoROTT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsROTT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelROTT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeROTT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameROTT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsROTTPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameROTTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("FOBMED")) {
						beanInn.setVlsfoFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameFOBMED(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsFOBMEDPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameFOBMEDDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return Bean;
	}
	

	@SuppressWarnings("deprecation")
	@Override
	public BunkerPlattsResultBean getListAmerica(BunkerPlatts bean) throws CustomException {

		BunkerPlattsResultBean Bean = new BunkerPlattsResultBean();
		try {			
			//Bean.setPsaList(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST_PSA, new BeanPropertyRowMapper<>(BunkerPlatts.class)));
			//Bean.setDataList(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST, new BeanPropertyRowMapper<>(BunkerPlatts.class)));
			String condition = " and 1=1 ";
			boolean validtn = false;
			if (bean.getFromDateFilter() != null && !bean.getFromDateFilter().isEmpty()) {
				condition += " and from_date::date>=to_date('"+bean.getFromDateFilter()+"','DD/MM/YYYY')";
				validtn = true;
			}
			if (bean.getToDateFilter() != null && !bean.getToDateFilter().isEmpty()) {
				condition += " and from_date::date<=to_date('"+bean.getToDateFilter()+"','DD/MM/YYYY')";
				validtn = true;
			}
			if (!validtn) {
				condition = " group by from_date  order by from_date desc limit 10 ";
			} else {
				condition += " group by from_date  order by from_date desc ";
			}
			
			Bean.setDataListAmerica(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST_NEW_WITH_DIFFERENCE_America + condition, new BeanPropertyRowMapper<>(BunkerPlattsBeanAmerica.class)));

			for (BunkerPlattsBeanAmerica beanInn : Bean.getDataListAmerica()) {
				if (beanInn.getPort().contains("-")) {
					String[] portValues = beanInn.getPort().split("-");
					String[] lowSulphur = beanInn.getLowsulphur().split("-");
					String[] mgSulphur = beanInn.getMgsulphur().split("-");
					String[] mgoHighSulphur = beanInn.getMgohighsulphur().split("-");
					String[] highSulphur = beanInn.getHighsulphur().split("-");
					String[] mopsSulphur = beanInn.getMopssulphur().split("-");
					String[] bioFuel = beanInn.getMopssulphur().split("-");
					String[] bioFuelUcome = beanInn.getMopssulphur().split("-");
					String[] bioFuelFame = beanInn.getMopssulphur().split("-");

					String[] lowSulphurDiff = beanInn.getLowsulphurDiff().split("#");
					String[] mgSulphurDiff = beanInn.getMgsulphurDiff().split("#");
					String[] mgoHighSulphurDiff = beanInn.getMgohighsulphurDiff().split("#");
					String[] highSulphurDiff = beanInn.getHighsulphurDiff().split("#");
					String[] mopsSulphurDiff = beanInn.getMopssulphurDiff().split("#");
					String[] mopsSulphurPrevValue = beanInn.getMopssulphurPrevValue().split("#");
					String[] bioFuelDiff = beanInn.getMopssulphurPrevValue().split("#");
					String[] bioFuelUcomeDiff = beanInn.getMopssulphurPrevValue().split("#");
					String[] bioFuelFameDiff = beanInn.getMopssulphurPrevValue().split("#");
					for (int i=0; i<portValues.length; i++) {
						if (portValues[i].equalsIgnoreCase("USLAX")) {
							beanInn.setVlsfoLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsLOSANGPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("USSFO")) {
							beanInn.setVlsfoSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsSANFRANPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("USNYC")) {
							beanInn.setVlsfoNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsNEWYORPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("ARBUE")) {
							beanInn.setVlsfoBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsBUENOSPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("PECLL")) {
							beanInn.setVlsfoCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsCALLAOPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("COCTG")) {
							beanInn.setVlsfoCARTA(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoCARTA(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoCARTA(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoCARTA(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsCARTA(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelCARTA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeCARTA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameCARTA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsCARTAPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("USCHS")) {
							beanInn.setVlsfoCHARL(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoCHARL(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoCHARL(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoCHARL(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsCHARL(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelCHARL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeCHARL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameCHARL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsCHARLPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("ECGYE")) {
							beanInn.setVlsfoGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsGUAYAPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("USHOU")) {
							beanInn.setVlsfoHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsHOUSTONPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("ECLLD")) {
							beanInn.setVlsfoLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsLIBERTPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("UYMVD")) {
							beanInn.setVlsfoMONTE(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoMONTE(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoMONTE(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoMONTE(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsMONTE(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelMONTE(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeMONTE(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameMONTE(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsMONTEPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("CAMTR")) {
							beanInn.setVlsfoMONTR(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoMONTR(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoMONTR(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoMONTR(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsMONTR(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelMONTR(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeMONTR(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameMONTR(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsMONTRPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("USMSY")) {
							beanInn.setVlsfoNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsNEWORLPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("USORF")) {
							beanInn.setVlsfoNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsNORFOLKPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("USPHL")) {
							beanInn.setVlsfoPHILA(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoPHILA(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoPHILA(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoPHILA(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsPHILA(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelPHILA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomePHILA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfamePHILA(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoPHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoPHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoPHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoPHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsPHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsPHILAPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelPHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomePHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfamePHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("SANTOS")) {
							beanInn.setVlsfoSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsSANTOSPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("USSEA")) {
							beanInn.setVlsfoSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsSEATTLPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("CAYVR")) {
							beanInn.setVlsfoVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));
							beanInn.setBiofuelVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));
							beanInn.setBiofuelucomeVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));
							beanInn.setBiofuelfameVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));

							beanInn.setVlsfoVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsVANCOUPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
							beanInn.setBiofuelVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelDiff[i].toString())));
							beanInn.setBiofuelucomeVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcomeDiff[i].toString())));
							beanInn.setBiofuelfameVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFameDiff[i].toString())));
						}
					}					
				} else {
					if (beanInn.getPort().equalsIgnoreCase("USLAX")) {
						beanInn.setVlsfoLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameLOSANG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsLOSANGPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameLOSANGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("USSFO")) {
						beanInn.setVlsfoSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSANFRAN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsSANFRANPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSANFRANDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("USNYC")) {
						beanInn.setVlsfoNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameNEWYOR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsNEWYORPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameNEWYORDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("ARBUE")) {
						beanInn.setVlsfoBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameBUENOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsBUENOSPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameBUENOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("PECLL")) {
						beanInn.setVlsfoCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameCALLAO(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsCALLAOPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameCALLAODiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("COCTG")) {
						beanInn.setVlsfoCARTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoCARTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoCARTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoCARTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsCARTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelCARTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeCARTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameCARTA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsCARTAPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameCARTADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("USCHS")) {
						beanInn.setVlsfoCHARL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoCHARL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoCHARL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoCHARL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsCHARL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelCHARL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeCHARL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameCHARL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsCHARLPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameCHARLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("ECGYE")) {
						beanInn.setVlsfoGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameGUAYA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsGUAYAPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameGUAYADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("USHOU")) {
						beanInn.setVlsfoHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameHOUSTON(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsHOUSTONPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameHOUSTONDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("ECLLD")) {
						beanInn.setVlsfoLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameLIBERT(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsLIBERTPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameLIBERTDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("UYMVD")) {
						beanInn.setVlsfoMONTE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMONTE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMONTE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMONTE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMONTE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelMONTE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeMONTE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameMONTE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsMONTEPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameMONTEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("CAMTR")) {
						beanInn.setVlsfoMONTR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMONTR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMONTR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMONTR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMONTR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelMONTR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeMONTR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameMONTR(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsMONTRPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameMONTRDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("USMSY")) {
						beanInn.setVlsfoNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameNEWORL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsNEWORLPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameNEWORLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("USORF")) {
						beanInn.setVlsfoNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameNORFOLK(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsNORFOLKPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameNORFOLKDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("USPHL")) {
						beanInn.setVlsfoPHILA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoPHILA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoPHILA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoPHILA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsPHILA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelPHILA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomePHILA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfamePHILA(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoPHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoPHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoPHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoPHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsPHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsPHILAPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelPHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomePHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfamePHILADiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("SANTOS")) {
						beanInn.setVlsfoSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSANTOS(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsSANTOSPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSANTOSDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("USSEA")) {
						beanInn.setVlsfoSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSEATTL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsSEATTLPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameSEATTLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("CAYVR")) {
						beanInn.setVlsfoVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setBiofuelVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameVANCOU(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));

						beanInn.setVlsfoVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsVANCOUPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
						beanInn.setBiofuelVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuel().toString())));
						beanInn.setBiofuelucomeVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelUcome().toString())));
						beanInn.setBiofuelfameVANCOUDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getBiofuelFame().toString())));
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return Bean;
	}

	@SuppressWarnings("deprecation")
	@Override
	public BunkerPlattsResultBean getTenderList(BunkerPlatts bean) throws CustomException {

		BunkerPlattsResultBean Bean = new BunkerPlattsResultBean();
		List<String> dateRange = new ArrayList<>(); 
		List<BunkerPlattsBean> subLits = new ArrayList<>(); 
		try {			
			//Bean.setPsaList(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST_PSA, new BeanPropertyRowMapper<>(BunkerPlatts.class)));
			//Bean.setDataList(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST, new BeanPropertyRowMapper<>(BunkerPlatts.class)));
			String condition = " and 1=1 ";
			boolean validtn = false;
			if (bean.getFromDateFilter() != null && !bean.getFromDateFilter().isEmpty()) {
				condition += " and from_date::date>=to_date('"+bean.getFromDateFilter()+"','DD/MM/YYYY')";
				validtn = true;
			}
			if (bean.getToDateFilter() != null && !bean.getToDateFilter().isEmpty()) {
				condition += " and from_date::date<=to_date('"+bean.getToDateFilter()+"','DD/MM/YYYY')";
				validtn = true;
			}
			if (!validtn) {
				condition = " group by from_date  order by from_date desc limit 10 ";
			} else {
				condition += " group by from_date  order by from_date desc ";
			}
			
			//Bean.setDataList(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST_NEW + condition, new BeanPropertyRowMapper<>(BunkerPlatts.class)));
			Bean.setDataList(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST_NEW_WITH_DIFFERENCE + condition, new BeanPropertyRowMapper<>(BunkerPlatts.class)));

			for (BunkerPlatts beanInn : Bean.getDataList()) {
				if (beanInn.getPort().contains("-")) {
					String[] portValues = beanInn.getPort().split("-");
					String[] lowSulphur = beanInn.getLowsulphur().split("-");
					String[] mgSulphur = beanInn.getMgsulphur().split("-");
					String[] mgoHighSulphur = beanInn.getMgohighsulphur().split("-");
					String[] highSulphur = beanInn.getHighsulphur().split("-");
					String[] mopsSulphur = beanInn.getMopssulphur().split("-");

					String[] lowSulphurDiff = beanInn.getLowsulphurDiff().split("#");
					String[] mgSulphurDiff = beanInn.getMgsulphurDiff().split("#");
					String[] mgoHighSulphurDiff = beanInn.getMgohighsulphurDiff().split("#");
					String[] highSulphurDiff = beanInn.getHighsulphurDiff().split("#");
					String[] mopsSulphurDiff = beanInn.getMopssulphurDiff().split("#");
					String[] mopsSulphurPrevValue = beanInn.getMopssulphurPrevValue().split("#");
					for (int i=0; i<portValues.length; i++) {
						if (portValues[i].equalsIgnoreCase("AEFUJ")) {
							beanInn.setVlsfoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsFUJ(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsFUJPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("SGSIN")) {
							beanInn.setVlsfoSIN(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoSIN(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoSIN(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoSIN(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsSIN(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsSINPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("INNSA")) {
							beanInn.setVlsfoMUM(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoMUM(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoMUM(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoMUM(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsMUM(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsMUMPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("LKCMB")) {
							beanInn.setVlsfoCOL(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoCOL(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoCOL(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoCOL(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsCOL(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsCOLPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("ESALG")) {
							beanInn.setVlsfoALG(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoALG(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoALG(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoALG(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsALG(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsALGPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("GIGIB")) {
							beanInn.setVlsfoGIB(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoGIB(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoGIB(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoGIB(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsGIB(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsGIBPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("INCOK")) {
							beanInn.setVlsfoINC(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoINC(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoINC(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoINC(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsINC(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsINCPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						}
					}					
				} else {
					if (beanInn.getPort().equalsIgnoreCase("AEFUJ")) {
						beanInn.setVlsfoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsFUJPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("SGSIN")) {
						beanInn.setVlsfoSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsSINPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("INNSA")) {
						beanInn.setVlsfoMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsMUMPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("LKCMB")) {
						beanInn.setVlsfoCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsCOLPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("ESALG")) {
						beanInn.setVlsfoALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsALGPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("GIGIB")) {
						beanInn.setVlsfoGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsGIBPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("INCOK")) {
						beanInn.setVlsfoINC(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoINC(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoINC(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoINC(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsINC(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
						beanInn.setMopsINCPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphurPrevValue().toString())));
					}
				}
			}
			List<BunkerPlatts> mappedlist = new ArrayList<>();
			
			mappedlist = jdbcTemplate.query(BunkerPlattsQueryUtil.getBunker_List,new BeanPropertyRowMapper<>(BunkerPlatts.class));
			
			
			for (BunkerPlatts rowss : mappedlist) {
				BunkerPlatts bunkerbean = new BunkerPlatts();

				bunkerbean.setBunkerCode(rowss.getBunkerCode());
				bunkerbean.setPort(rowss.getPort());
				bunkerbean.setDate(rowss.getFromdate());
				bunkerbean.setHighsulphur(rowss.getHighsulphur());
				bunkerbean.setMgohighsulphur(rowss.getMgohighsulphur());
				bunkerbean.setMgsulphur(rowss.getMgsulphur());
				bunkerbean.setLowsulphur(rowss.getLowsulphur());
				bunkerbean.setMopssulphur(rowss.getMopssulphur());
				bunkerbean.setSulphurmgo(rowss.getSulphurmgo());
				bunkerbean.setMopssulphur(rowss.getMopssulphur());
				bunkerbean.setGoppmsulphur(rowss.getGoppmsulphur());
				//insertBunkerDetailPaphos(bunkerbean);
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		try {
			auditLogDao.auditLogForInsertList("","F3607","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return Bean;
	}

	@Override
	public BunkerPlatts addTender(List<BunkerPlatts> BunkerPlatts, String userId) throws CustomException {
		boolean isAdded = false;
		BunkerPlatts bean = new BunkerPlatts();

		// int row1 = 1;

		// String tenderContract = BunkerPlatts.getTenderContract();
		/*
		 * String customer = bunkerplatts.getPort();
		 * 
		 * String startDate = bunkerplatts.getDate(); String endDate =
		 * bunkerplatts.getHighsulphur(); String revalidDate =
		 * bunkerplatts.getLowsulphur(); String contactPerson =
		 * bunkerplatts.getMgsulphur();
		 */
		boolean flag = true;
		try {
			for (BunkerPlatts bunkerbean : BunkerPlatts) {
				if (flag == true) {
					String DBcode = "";
					int checkCount = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.get_count, Integer.class, bunkerbean.getPort(), bunkerbean.getDate());

					if (checkCount == 0) {
						flag = true;
					} else {
						flag = false;
						bean.setDate(bunkerbean.getDate());
					}

					/*
					 * if(checkCount==0){ DBcode =
					 * jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.
					 * GENERATE_CODE, String.class); Object[] params = new
					 * Object[] {DBcode,customer, startDate, endDate,
					 * revalidDate, contactPerson,userId }; int row =
					 * jdbcTemplate.update(BunkerPlattsQueryUtil.
					 * ADD_TENDER_CALENDAR, params);
					 * 
					 * //jdbcTemplate.update(BunkerPlattsQueryUtil.
					 * ADD_TENDER_CALENDAR, params);
					 * 
					 * jdbcTemplate.update(BunkerPlattsQueryUtil.
					 * ADD_TENDER_CALENDAR,new Object[] {DBcode,
					 * bunkerbean.getPort(), bunkerbean.getDate(),
					 * bunkerbean.getHighsulphur(), bunkerbean.getLowsulphur(),
					 * bunkerbean.getMgsulphur(), userId });
					 * 
					 * int tenderContractId =
					 * jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.
					 * select_previous_id, Integer.class); String tenderId =
					 * Integer.toString(tenderContractId); isAdded = true;
					 * UserDetail userDetails = (UserDetail)
					 * SecurityContextHolder.getContext().getAuthentication().
					 * getPrincipal(); UserLog userLog =
					 * userlogDao.userLogForInsert(BunkerPlatts, DBcode,
					 * userDetails.getUserId()); //
					 * auditLogDao.auditLogForInsert(BunkerPlatts, userLog,
					 * null); //bean.setDbCode(DBcode); bean.setSuccess(true);
					 * }else{ bean.setSuccess(false); }
					 */

				}
			}
			if (flag == true) {
				for (BunkerPlatts bunkerbean : BunkerPlatts) {
					String DBcode = "";
					int checkCount = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.get_count, Integer.class, bunkerbean.getPort(), bunkerbean.getDate());

					if (checkCount == 0) {
						DBcode = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.GENERATE_CODE, String.class);

						jdbcTemplate.update(BunkerPlattsQueryUtil.ADD_TENDER_CALENDAR,
								new Object[] { DBcode, bunkerbean.getPort(), bunkerbean.getDate(), bunkerbean.getHighsulphur(), bunkerbean.getLowsulphur(),
										bunkerbean.getMgsulphur(), bunkerbean.getMgohighsulphur(), bunkerbean.getSulphurmgo(), bunkerbean.getMopssulphur(),
										bunkerbean.getGoppmsulphur(), bunkerbean.getBiofuel(), bunkerbean.getBiofuelUcome(), bunkerbean.getBiofuelFame(),  userId });

						isAdded = true;
						UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
						UserLog userLog = userlogDao.userLogForInsert(BunkerPlatts, DBcode, userDetails.getUserId());

						bean.setSuccess(true);
					}
				}
			} else {
				bean.setSuccess(false);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			bean.setSuccess(false);
			// LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
		}

		return bean;

	}
	



	@Override
	public BunkerPlatts addTenderNew(List<BunkerPlattesFileUploadBean> bunkerList) throws CustomException {
		boolean isAdded = false;
		BunkerPlatts bean = new BunkerPlatts();

		boolean flag = true;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			for (BunkerPlattesFileUploadBean bunkerbean : bunkerList) {
				if (flag == true) {
					String DBcode = "";
					int checkCount = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.get_count, Integer.class, bunkerbean.getPort(), bunkerbean.getDate());

					if (checkCount == 0) {
						flag = true;
					} else {
						flag = false;
						bean.setDate(bunkerbean.getDate());
					}

				}
			}
			if (flag == true) {
				for (BunkerPlattesFileUploadBean bunkerbean : bunkerList) {
					String DBcode = "";
					int checkCount = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.get_count, Integer.class, bunkerbean.getPort(), bunkerbean.getDate());

					if (checkCount == 0) {
						DBcode = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.GENERATE_CODE, String.class);

						jdbcTemplate.update(BunkerPlattsQueryUtil.ADD_TENDER_CALENDAR_NEW, new Object[] { DBcode, bunkerbean.getPort(), bunkerbean.getDate(),
								bunkerbean.getVLSFORate(), bunkerbean.getHSFORate(), bunkerbean.getLSMGORate(), bunkerbean.getMGORate(), userDetails.getUserId() });

						isAdded = true;
						UserLog userLog = userlogDao.userLogForInsert(bunkerList, DBcode, userDetails.getUserId());

						bean.setSuccess(true);
					}
				}
			} else {
				bean.setSuccess(false);

			}

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			// LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);

		}

		return bean;

	}

	@Override
	public BunkerPlatts addSpecialCal(List<BunkerPlatts> BunkerPlatts, String userId) throws CustomException {
		BunkerPlatts bean = new BunkerPlatts();
		try {
			int checkCount = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.get_count_SPCL_PORT, Integer.class, BunkerPlatts.get(0).getPort());
			if (checkCount > 0) {
				jdbcTemplate.update(BunkerPlattsQueryUtil.delete_special_port, BunkerPlatts.get(0).getPort());
			}
			for (BunkerPlatts bunkerbean : BunkerPlatts) {
					jdbcTemplate.update(BunkerPlattsQueryUtil.ADD_SPECIAL_PORT,
							new Object[] { bunkerbean.getPort(), bunkerbean.getFromdate(), bunkerbean.getToDate(), bunkerbean.getTermDealT1(), bunkerbean.getTermDealT2(),
									bunkerbean.getTermDealJeddah(), bunkerbean.getCochinDutyPaidValue(), bunkerbean.getVizagDutyPaidValue(), bunkerbean.getCochinDutyPaidPerc(), userId });
					bean.setSuccess(true);	
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			bean.setSuccess(false);
			// LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
		}

		return bean;

	}

	@Override
	public BunkerPlattsResultBean getSpecialCalValues(String portCode) {
		BunkerPlattsResultBean BunkerPlattsResultBean = new BunkerPlattsResultBean();
		try {
			List<BunkerPlatts> bean = new ArrayList<>();
			bean = jdbcTemplate.query(BunkerPlattsQueryUtil.get_Special_port_date, new Object[] { portCode }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
			BunkerPlattsResultBean.setHeaderList(bean);
			BunkerPlattsResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
			BunkerPlattsResultBean.setSuccess(false);
		}
		return BunkerPlattsResultBean;
	}

	@Override
	public BunkerPlattsResultBean getTenderCalendar(String tenderCalendarId) {
		Integer value = null;
		BunkerPlattsResultBean BunkerPlattsResultBean = new BunkerPlattsResultBean();
		try {
			BunkerPlatts bean = new BunkerPlatts();
			bean = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.EDIT, new Object[] { tenderCalendarId }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
			// String
			// fileNames=jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.Editfilename,new
			// Object[]{tenderCalendarId},String.class);
			// bean.setFileNames(fileNames);

			BunkerPlattsResultBean.setBunkerPlatts(bean);

			BunkerPlattsResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			// LOGGER.error("Error in get Exchange Rate List", e);
		}
		return BunkerPlattsResultBean;
	}

	@Override
	public BunkerPlatts updateTenderCalendar(BunkerPlatts BunkerPlatts, String userId) throws CustomException {

		boolean isAdded = false;
		// int tendercalendarid = 0;

		String DbCode = BunkerPlatts.getBunkerCode();

		String customer = BunkerPlatts.getPort();

		String mgohighsulphur = BunkerPlatts.getMgohighsulphur();
		String sulphurmgo = BunkerPlatts.getSulphurmgo();
		String mopssulphur = BunkerPlatts.getMopssulphur();
		String goppmsulphur = BunkerPlatts.getGoppmsulphur();
		String startDate = BunkerPlatts.getDate();
		String endDate = BunkerPlatts.getHighsulphur();
		String revalidDate = BunkerPlatts.getLowsulphur();

		String contactPerson = BunkerPlatts.getMgsulphur();
		BunkerPlatts bean = new BunkerPlatts();
		try {
			// tendercalendarid = BunkerPlatts.getTenderCalendarId();
			// BunkerPlattsResultBean tenderCalendarOld =
			// getD(tendercalendarid);
			Object[] params = new Object[] { mgohighsulphur, sulphurmgo, mopssulphur, goppmsulphur, DbCode, customer, startDate, endDate, revalidDate, contactPerson, userId,
					DbCode };
			int row = jdbcTemplate.update(BunkerPlattsQueryUtil.UPDATE_TENDER_CALENDAR, params);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForUpdate(bean, BunkerPlatts, DbCode, userDetails.getUserId());
			// bean.setDbCode(DbCode);
			bean.setSuccess(true);
			// auditLogDao.auditLogForUpdate(tenderCalendarOld, BunkerPlatts,
			// userLog, null);*/

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			// LOGGER.error("Error in Update PortMaster", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);

		}

		return bean;

	}

	@Override
	public boolean deleteTenderCalendar(String tenderCalendarId) {
		boolean isDeleted = false;
		// BunkerPlattsResultBean tenderCalendar =
		// getTenderCalendar(tenderCalendarId);
		int value = 0;
		BunkerPlatts bean = new BunkerPlatts();
		try {
			// String tenderId = Integer.toString(tenderCalendarId);

			int row = jdbcTemplate.update(BunkerPlattsQueryUtil.delete, tenderCalendarId);
			// int row1 =
			// jdbcTemplate.update(BunkerPlattsQueryUtil.deletedatabankfile,
			// tenderCalendarId);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(bean, tenderCalendarId, userDetails.getUserId());
			// auditLogDao.auditLogForDelete(tenderCalendar, userLog, null);*/
			isDeleted = true;
		} catch (DataAccessException e) {
			// LOGGER.error("Error in Delete Port", e);

		}

		return isDeleted;
	}

	@Override
	public void insertFiles(String dbCode, String filename, String path) {

		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// jdbcTemplate.update(CashBankPaymentQueryUtil.deleteuploadfiles,
			// new Object[] { journal_no });

			jdbcTemplate.update(BunkerPlattsQueryUtil.INSERT_FILES, new Object[] { dbCode, filename, path });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}

	@Override
	public ChartBean getBunkerPlattsQtyValues(String daysandweeks) throws ParseException {
		ChartBean bean = new ChartBean();
		List<BunkerPlatts> days = new ArrayList<>();
		List<BunkerPlatts> psa = new ArrayList<>();
		List<BunkerPlatts> aefuj = new ArrayList<>();
		List<BunkerPlatts> innsa = new ArrayList<>();
		List<BunkerPlatts> lkcmb = new ArrayList<>();
		List<BunkerPlatts> esalg = new ArrayList<>();
		List<BunkerPlatts> gigib = new ArrayList<>();

		try {
			if (daysandweeks.equalsIgnoreCase("Last 3 WEEKS")) {

				days = jdbcTemplate.query(BunkerPlattsQueryUtil.getDays, new BeanPropertyRowMapper<>(BunkerPlatts.class));
				
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getLowsulpharQtyAefuj() != null && !aefuj.get(0).getLowsulpharQtyAefuj().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getLowsulpharQtyAefuj());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getLowsulpharQtyPsa() != null && !psa.get(0).getLowsulpharQtyPsa().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getLowsulpharQtyPsa());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLowsulpharQtyInnsa() != null && !innsa.get(0).getLowsulpharQtyInnsa().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLowsulpharQtyInnsa());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getLowsulpharQtyLkcmb() != null && !lkcmb.get(0).getLowsulpharQtyLkcmb().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getLowsulpharQtyLkcmb());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getLowsulpharQtyEsalg() != null && !esalg.get(0).getLowsulpharQtyEsalg().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getLowsulpharQtyEsalg());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

					int countgigib = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countgigib > 0) {
						gigib = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (gigib.get(0).getLowsulpharQtyGigib() != null && !gigib.get(0).getLowsulpharQtyGigib().isNaN()) {
							bean.addsixChartMeasuresDaily(gigib.get(0).getLowsulpharQtyGigib());
						} else {
							bean.addsixChartMeasuresDaily(null);
						}
					} else {
						bean.addsixChartMeasuresDaily(null);
					}
				}
				
				/*
				 * aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.qtyAEFUJ,
				 * new BeanPropertyRowMapper<>(BunkerPlatts.class)); psa =
				 * jdbcTemplate.query(BunkerPlattsQueryUtil.qtyPSA, new
				 * BeanPropertyRowMapper<>(BunkerPlatts.class)); innsa =
				 * jdbcTemplate.query(BunkerPlattsQueryUtil.qtyINNSA, new
				 * BeanPropertyRowMapper<>(BunkerPlatts.class)); lkcmb =
				 * jdbcTemplate.query(BunkerPlattsQueryUtil.qtyLKCMB, new
				 * BeanPropertyRowMapper<>(BunkerPlatts.class)); esalg =
				 * jdbcTemplate.query(BunkerPlattsQueryUtil.qtyESALG, new
				 * BeanPropertyRowMapper<>(BunkerPlatts.class)); gigib =
				 * jdbcTemplate.query(BunkerPlattsQueryUtil.qtyGIGIB, new
				 * BeanPropertyRowMapper<>(BunkerPlatts.class));
				 * 
				 * for (BunkerPlatts bunkerPlattsBean : days) {
				 * bean.addChartLabelDaily(bunkerPlattsBean.getDate1()); }
				 * 
				 * for (BunkerPlatts bunkerPlattsBean : aefuj) {
				 * bean.addchartMeasuresDaily(bunkerPlattsBean.
				 * getLowsulpharQtyAefuj()); }
				 * 
				 * for (BunkerPlatts bunkerPlattsBean : psa) {
				 * bean.addsecChartMeasuresDaily(bunkerPlattsBean.
				 * getLowsulpharQtyPsa()); }
				 * 
				 * for (BunkerPlatts bunkerPlattsBean : innsa) {
				 * bean.addthreeChartMeasuresDaily(bunkerPlattsBean.
				 * getLowsulpharQtyInnsa()); }
				 * 
				 * for (BunkerPlatts bunkerPlattsBean : lkcmb) {
				 * bean.addfourChartMeasuresDaily(bunkerPlattsBean.
				 * getLowsulpharQtyLkcmb()); }
				 * 
				 * for (BunkerPlatts bunkerPlattsBean : esalg) {
				 * bean.addfiveChartMeasuresDaily(bunkerPlattsBean.
				 * getLowsulpharQtyEsalg()); }
				 * 
				 * for (BunkerPlatts bunkerPlattsBean : gigib) {
				 * bean.addsixChartMeasuresDaily(bunkerPlattsBean.
				 * getLowsulpharQtyGigib()); }
				 */
				 

			} else {

				aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.QTYAEFUJWEEKLY, new BeanPropertyRowMapper<>(BunkerPlatts.class));
				psa = jdbcTemplate.query(BunkerPlattsQueryUtil.QTYPSAWEEKLY, new BeanPropertyRowMapper<>(BunkerPlatts.class));

				for (BunkerPlatts bunkerPlattsBean : aefuj) {

					bean.addChartLabelWeekly(bunkerPlattsBean.getWeekno());
					bean.addchartMeasuresWeekly(bunkerPlattsBean.getAvgAefuj());
				}

				for (BunkerPlatts bunkerPlattsBean : psa) {

					bean.addsecChartMeasuresWeekly(bunkerPlattsBean.getAvgPsa());

				}

			}
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getlist", e);
		}
		return bean;
	}
	

	@Override
	public ChartBean getBunkerPlattsGraphValues(BunkerPlatts objRequestBean) throws ParseException {
		ChartBean bean = new ChartBean();
		List<BunkerPlatts> days = new ArrayList<>();
		List<BunkerPlatts> psa = new ArrayList<>();
		List<BunkerPlatts> aefuj = new ArrayList<>();
		List<BunkerPlatts> innsa = new ArrayList<>();
		List<BunkerPlatts> lkcmb = new ArrayList<>();
		List<BunkerPlatts> esalg = new ArrayList<>();
		List<BunkerPlatts> gigib = new ArrayList<>();

		try {
			if (objRequestBean.getDayWeekId().equalsIgnoreCase("Last 3 WEEKS")) {

				days = jdbcTemplate.query(BunkerPlattsQueryUtil.getDays, new BeanPropertyRowMapper<>(BunkerPlatts.class));
				
				if (objRequestBean.getBunkerType().equalsIgnoreCase("VLSFO")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getVlsfoFUJ() != null && !aefuj.get(0).getVlsfoFUJ().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getVlsfoFUJ());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getVlsfoSIN() != null && !psa.get(0).getVlsfoSIN().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getVlsfoSIN());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getVlsfoMUM() != null && !innsa.get(0).getVlsfoMUM().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getVlsfoMUM());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoCOL() != null && !lkcmb.get(0).getVlsfoCOL().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoCOL());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getVlsfoALG() != null && !esalg.get(0).getVlsfoALG().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getVlsfoALG());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

					int countgigib = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countgigib > 0) {
						gigib = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (gigib.get(0).getVlsfoGIB() != null && !gigib.get(0).getVlsfoGIB().isNaN()) {
							bean.addsixChartMeasuresDaily(gigib.get(0).getVlsfoGIB());
						} else {
							bean.addsixChartMeasuresDaily(null);
						}
					} else {
						bean.addsixChartMeasuresDaily(null);
					}
				}
			} else if (objRequestBean.getBunkerType().equalsIgnoreCase("HSFO")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoFUJ() != null && !aefuj.get(0).getHsfoFUJ().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoFUJ());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getHsfoSIN() != null && !psa.get(0).getHsfoSIN().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getHsfoSIN());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getHsfoMUM() != null && !innsa.get(0).getHsfoMUM().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getHsfoMUM());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getHsfoCOL() != null && !lkcmb.get(0).getHsfoCOL().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getHsfoCOL());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getHsfoALG() != null && !esalg.get(0).getHsfoALG().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getHsfoALG());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

					int countgigib = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countgigib > 0) {
						gigib = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (gigib.get(0).getHsfoGIB() != null && !gigib.get(0).getHsfoGIB().isNaN()) {
							bean.addsixChartMeasuresDaily(gigib.get(0).getHsfoGIB());
						} else {
							bean.addsixChartMeasuresDaily(null);
						}
					} else {
						bean.addsixChartMeasuresDaily(null);
					}
				}
			} else if (objRequestBean.getBunkerType().equalsIgnoreCase("MGO")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getMgoFUJ() != null && !aefuj.get(0).getMgoFUJ().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getMgoFUJ());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoSIN() != null && !psa.get(0).getMgoSIN().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoSIN());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getMgoMUM() != null && !innsa.get(0).getMgoMUM().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getMgoMUM());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getMgoCOL() != null && !lkcmb.get(0).getMgoCOL().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getMgoCOL());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMgoALG() != null && !esalg.get(0).getMgoALG().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMgoALG());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

					int countgigib = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countgigib > 0) {
						gigib = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (gigib.get(0).getMgoGIB() != null && !gigib.get(0).getMgoGIB().isNaN()) {
							bean.addsixChartMeasuresDaily(gigib.get(0).getMgoGIB());
						} else {
							bean.addsixChartMeasuresDaily(null);
						}
					} else {
						bean.addsixChartMeasuresDaily(null);
					}
				}
			} else if (objRequestBean.getBunkerType().equalsIgnoreCase("LSMGO")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getLsmgoFUJ() != null && !aefuj.get(0).getLsmgoFUJ().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getLsmgoFUJ());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getLsmgoSIN() != null && !psa.get(0).getLsmgoSIN().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getLsmgoSIN());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoMUM() != null && !innsa.get(0).getLsmgoMUM().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoMUM());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getLsmgoCOL() != null && !lkcmb.get(0).getLsmgoCOL().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getLsmgoCOL());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getLsmgoALG() != null && !esalg.get(0).getLsmgoALG().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getLsmgoALG());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

					int countgigib = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countgigib > 0) {
						gigib = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (gigib.get(0).getLsmgoGIB() != null && !gigib.get(0).getLsmgoGIB().isNaN()) {
							bean.addsixChartMeasuresDaily(gigib.get(0).getLsmgoGIB());
						} else {
							bean.addsixChartMeasuresDaily(null);
						}
					} else {
						bean.addsixChartMeasuresDaily(null);
					}
				}
			} else if (objRequestBean.getBunkerType().equalsIgnoreCase("MOPS 0.5")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getMopsFUJ() != null && !aefuj.get(0).getMopsFUJ().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getMopsFUJ());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMopsSIN() != null && !psa.get(0).getMopsSIN().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMopsSIN());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getMopsMUM() != null && !innsa.get(0).getMopsMUM().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getMopsMUM());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getMopsCOL() != null && !lkcmb.get(0).getMopsCOL().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getMopsCOL());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsALG() != null && !esalg.get(0).getMopsALG().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsALG());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

					int countgigib = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countgigib > 0) {
						gigib = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (gigib.get(0).getMopsGIB() != null && !gigib.get(0).getMopsGIB().isNaN()) {
							bean.addsixChartMeasuresDaily(gigib.get(0).getMopsGIB());
						} else {
							bean.addsixChartMeasuresDaily(null);
						}
					} else {
						bean.addsixChartMeasuresDaily(null);
					}
				}
			}
				 

			} 
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getlist", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F3625","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return bean;
	}
	

	@Override
	public ChartBean getBunkerPlattsGraphValuesBunkerWise(BunkerPlatts objRequestBean) throws ParseException {
		ChartBean bean = new ChartBean();
		List<BunkerPlatts> days = new ArrayList<>();
		List<BunkerPlatts> psa = new ArrayList<>();
		List<BunkerPlatts> aefuj = new ArrayList<>();
		List<BunkerPlatts> innsa = new ArrayList<>();
		List<BunkerPlatts> lkcmb = new ArrayList<>();
		List<BunkerPlatts> esalg = new ArrayList<>();

		try {
			if (objRequestBean.getDayWeekIdBunkerWise().equalsIgnoreCase("Last 3 WEEKS")) {

				days = jdbcTemplate.query(BunkerPlattsQueryUtil.getDays, new BeanPropertyRowMapper<>(BunkerPlatts.class));
				
				if (objRequestBean.getPort().equalsIgnoreCase("AEFUJ")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoFUJ() != null && !aefuj.get(0).getHsfoFUJ().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoFUJ());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoFUJ() != null && !psa.get(0).getMgoFUJ().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoFUJ());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoFUJ() != null && !innsa.get(0).getLsmgoFUJ().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoFUJ());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoFUJ() != null && !lkcmb.get(0).getVlsfoFUJ().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoFUJ());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsFUJ() != null && !esalg.get(0).getMopsFUJ().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsFUJ());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}
				}
			} else if (objRequestBean.getPort().equalsIgnoreCase("PSA")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoSIN() != null && !aefuj.get(0).getHsfoSIN().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoSIN());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoSIN() != null && !psa.get(0).getMgoSIN().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoSIN());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoSIN() != null && !innsa.get(0).getLsmgoSIN().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoSIN());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoSIN() != null && !lkcmb.get(0).getVlsfoSIN().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoSIN());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsSIN() != null && !esalg.get(0).getMopsSIN().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsSIN());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

				}
			} else if (objRequestBean.getPort().equalsIgnoreCase("INNSA")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoMUM() != null && !aefuj.get(0).getHsfoMUM().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoMUM());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoMUM() != null && !psa.get(0).getMgoMUM().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoMUM());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoMUM() != null && !innsa.get(0).getLsmgoMUM().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoMUM());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoMUM() != null && !lkcmb.get(0).getVlsfoMUM().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoMUM());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsMUM() != null && !esalg.get(0).getMopsMUM().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsMUM());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

				}
			} else if (objRequestBean.getPort().equalsIgnoreCase("LKCMB")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoCOL() != null && !aefuj.get(0).getHsfoCOL().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoCOL());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoCOL() != null && !psa.get(0).getMgoCOL().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoCOL());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoCOL() != null && !innsa.get(0).getLsmgoCOL().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoCOL());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoCOL() != null && !lkcmb.get(0).getVlsfoCOL().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoCOL());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsCOL() != null && !esalg.get(0).getMopsCOL().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsCOL());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}
				}
			} else if (objRequestBean.getPort().equalsIgnoreCase("ESALG")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoALG() != null && !aefuj.get(0).getHsfoALG().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoALG());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoALG() != null && !psa.get(0).getMgoALG().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoALG());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoALG() != null && !innsa.get(0).getLsmgoALG().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoALG());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoALG() != null && !lkcmb.get(0).getVlsfoALG().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoALG());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsALG() != null && !esalg.get(0).getMopsALG().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsALG());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}
				}
			} else if (objRequestBean.getPort().equalsIgnoreCase("GIGIB")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoGIB() != null && !aefuj.get(0).getHsfoGIB().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoGIB());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoGIB() != null && !psa.get(0).getMgoGIB().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoGIB());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoGIB() != null && !innsa.get(0).getLsmgoGIB().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoGIB());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoGIB() != null && !lkcmb.get(0).getVlsfoGIB().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoGIB());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsGIB() != null && !esalg.get(0).getMopsGIB().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsGIB());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}
				}
			}
				 

			}
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getlist", e);
		}
		return bean;
	}
	

	@Override
	public ChartBean getBunkerPlattsGraphValuesYearly(BunkerPlatts objRequestBean) throws ParseException {
		ChartBean bean = new ChartBean();
		List<BunkerPlatts> days = new ArrayList<>();
		List<BunkerPlatts> psa = new ArrayList<>();
		List<BunkerPlatts> aefuj = new ArrayList<>();
		List<BunkerPlatts> innsa = new ArrayList<>();
		List<BunkerPlatts> lkcmb = new ArrayList<>();
		List<BunkerPlatts> esalg = new ArrayList<>();

		try {
				days = jdbcTemplate.query(BunkerPlattsQueryUtil.getDaysYearly, new Object[] { objRequestBean.getYear() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
				
				if (objRequestBean.getPortYear().equalsIgnoreCase("AEFUJ")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoFUJ() != null && !aefuj.get(0).getHsfoFUJ().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoFUJ());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoFUJ() != null && !psa.get(0).getMgoFUJ().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoFUJ());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoFUJ() != null && !innsa.get(0).getLsmgoFUJ().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoFUJ());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoFUJ() != null && !lkcmb.get(0).getVlsfoFUJ().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoFUJ());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsFUJ() != null && !esalg.get(0).getMopsFUJ().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsFUJ());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}
				}
			} else if (objRequestBean.getPortYear().equalsIgnoreCase("PSA")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoSIN() != null && !aefuj.get(0).getHsfoSIN().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoSIN());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoSIN() != null && !psa.get(0).getMgoSIN().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoSIN());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoSIN() != null && !innsa.get(0).getLsmgoSIN().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoSIN());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoSIN() != null && !lkcmb.get(0).getVlsfoSIN().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoSIN());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsSIN() != null && !esalg.get(0).getMopsSIN().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsSIN());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

				}
			} else if (objRequestBean.getPortYear().equalsIgnoreCase("INNSA")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoMUM() != null && !aefuj.get(0).getHsfoMUM().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoMUM());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoMUM() != null && !psa.get(0).getMgoMUM().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoMUM());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoMUM() != null && !innsa.get(0).getLsmgoMUM().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoMUM());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoMUM() != null && !lkcmb.get(0).getVlsfoMUM().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoMUM());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsMUM() != null && !esalg.get(0).getMopsMUM().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsMUM());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

				}
			} else if (objRequestBean.getPortYear().equalsIgnoreCase("LKCMB")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoCOL() != null && !aefuj.get(0).getHsfoCOL().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoCOL());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoCOL() != null && !psa.get(0).getMgoCOL().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoCOL());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoCOL() != null && !innsa.get(0).getLsmgoCOL().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoCOL());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoCOL() != null && !lkcmb.get(0).getVlsfoCOL().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoCOL());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsCOL() != null && !esalg.get(0).getMopsCOL().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsCOL());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}
				}
			} else if (objRequestBean.getPortYear().equalsIgnoreCase("ESALG")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoALG() != null && !aefuj.get(0).getHsfoALG().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoALG());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoALG() != null && !psa.get(0).getMgoALG().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoALG());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoALG() != null && !innsa.get(0).getLsmgoALG().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoALG());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoALG() != null && !lkcmb.get(0).getVlsfoALG().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoALG());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsALG() != null && !esalg.get(0).getMopsALG().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsALG());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}
				}
			} else if (objRequestBean.getPortYear().equalsIgnoreCase("GIGIB")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoGIB() != null && !aefuj.get(0).getHsfoGIB().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoGIB());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoGIB() != null && !psa.get(0).getMgoGIB().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoGIB());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoGIB() != null && !innsa.get(0).getLsmgoGIB().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoGIB());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoGIB() != null && !lkcmb.get(0).getVlsfoGIB().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoGIB());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsGIB() != null && !esalg.get(0).getMopsGIB().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsGIB());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getlist", e);
		}
		return bean;
	}

	@Override
	public ChartBean getBunkerPlattsGraphValuesYearlyPort(BunkerPlatts objRequestBean) throws ParseException {
		ChartBean bean = new ChartBean();
		List<BunkerPlatts> days = new ArrayList<>();
		List<BunkerPlatts> psa = new ArrayList<>();
		List<BunkerPlatts> aefuj = new ArrayList<>();
		List<BunkerPlatts> innsa = new ArrayList<>();
		List<BunkerPlatts> lkcmb = new ArrayList<>();
		List<BunkerPlatts> esalg = new ArrayList<>();
		List<BunkerPlatts> gigib = new ArrayList<>();

		try {
				days = jdbcTemplate.query(BunkerPlattsQueryUtil.getDaysYearly, new Object[] { objRequestBean.getYear() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
				
				if (objRequestBean.getBunkerTypePort().equalsIgnoreCase("HSFO")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getHsfoFUJ() != null && !aefuj.get(0).getHsfoFUJ().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getHsfoFUJ());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getHsfoSIN() != null && !psa.get(0).getHsfoSIN().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getHsfoSIN());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getHsfoMUM() != null && !innsa.get(0).getHsfoMUM().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getHsfoMUM());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getHsfoCOL() != null && !lkcmb.get(0).getHsfoCOL().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getHsfoCOL());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyESALGOnDateCount, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getHsfoALG() != null && !esalg.get(0).getHsfoALG().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getHsfoALG());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

					int countgigib = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.hsfoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countgigib > 0) {
						gigib = jdbcTemplate.query(BunkerPlattsQueryUtil.hsfoqtyGIGIBOnDateCount, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (gigib.get(0).getHsfoGIB() != null && !gigib.get(0).getHsfoGIB().isNaN()) {
							bean.addsixChartMeasuresDaily(gigib.get(0).getHsfoGIB());
						} else {
							bean.addsixChartMeasuresDaily(null);
						}
					} else {
						bean.addsixChartMeasuresDaily(null);
					}
				}
			} else if (objRequestBean.getBunkerTypePort().equalsIgnoreCase("MGO")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getMgoFUJ() != null && !aefuj.get(0).getMgoFUJ().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getMgoFUJ());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMgoSIN() != null && !psa.get(0).getMgoSIN().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMgoSIN());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getMgoMUM() != null && !innsa.get(0).getMgoMUM().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getMgoMUM());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getMgoCOL() != null && !lkcmb.get(0).getMgoCOL().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getMgoCOL());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMgoALG() != null && !esalg.get(0).getMgoALG().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMgoALG());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

					int countgigib = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mgoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countgigib > 0) {
						gigib = jdbcTemplate.query(BunkerPlattsQueryUtil.mgoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (gigib.get(0).getMgoGIB() != null && !gigib.get(0).getMgoGIB().isNaN()) {
							bean.addsixChartMeasuresDaily(gigib.get(0).getMgoGIB());
						} else {
							bean.addsixChartMeasuresDaily(null);
						}
					} else {
						bean.addsixChartMeasuresDaily(null);
					}

				}
			} else if (objRequestBean.getBunkerTypePort().equalsIgnoreCase("LSMGO")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getLsmgoFUJ() != null && !aefuj.get(0).getLsmgoFUJ().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getLsmgoFUJ());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getLsmgoSIN() != null && !psa.get(0).getLsmgoSIN().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getLsmgoSIN());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getLsmgoMUM() != null && !innsa.get(0).getLsmgoMUM().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getLsmgoMUM());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getLsmgoCOL() != null && !lkcmb.get(0).getLsmgoCOL().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getLsmgoCOL());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getLsmgoALG() != null && !esalg.get(0).getLsmgoALG().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getLsmgoALG());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

					int countgigib = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.lsmgoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countgigib > 0) {
						gigib = jdbcTemplate.query(BunkerPlattsQueryUtil.lsmgoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (gigib.get(0).getLsmgoGIB() != null && !gigib.get(0).getLsmgoGIB().isNaN()) {
							bean.addsixChartMeasuresDaily(gigib.get(0).getLsmgoGIB());
						} else {
							bean.addsixChartMeasuresDaily(null);
						}
					} else {
						bean.addsixChartMeasuresDaily(null);
					}

				}
			} else if (objRequestBean.getBunkerTypePort().equalsIgnoreCase("VLSFO")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getVlsfoFUJ() != null && !aefuj.get(0).getVlsfoFUJ().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getVlsfoFUJ());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getVlsfoSIN() != null && !psa.get(0).getVlsfoSIN().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getVlsfoSIN());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getVlsfoMUM() != null && !innsa.get(0).getVlsfoMUM().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getVlsfoMUM());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getVlsfoCOL() != null && !lkcmb.get(0).getVlsfoCOL().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getVlsfoCOL());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getVlsfoALG() != null && !esalg.get(0).getVlsfoALG().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getVlsfoALG());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

					int countgigib = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.vlsfoqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countgigib > 0) {
						gigib = jdbcTemplate.query(BunkerPlattsQueryUtil.vlsfoqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (gigib.get(0).getVlsfoGIB() != null && !gigib.get(0).getVlsfoGIB().isNaN()) {
							bean.addsixChartMeasuresDaily(gigib.get(0).getVlsfoGIB());
						} else {
							bean.addsixChartMeasuresDaily(null);
						}
					} else {
						bean.addsixChartMeasuresDaily(null);
					}
				}
			} else if (objRequestBean.getBunkerTypePort().equalsIgnoreCase("MOPS")) {
				for (BunkerPlatts day : days) {
					bean.addChartLabelDaily(day.getDate1());
					
					int countaefuj = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyAEFUJOnDateCount, Integer.class, day.getDate1());
					if (countaefuj > 0) {
						aefuj = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyAEFUJOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (aefuj.get(0).getMopsFUJ() != null && !aefuj.get(0).getMopsFUJ().isNaN()) {
							bean.addchartMeasuresDaily(aefuj.get(0).getMopsFUJ());
						} else {
							bean.addchartMeasuresDaily(null);
						}
					} else {
						bean.addchartMeasuresDaily(null);
					}

					int countpsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyPSAOnDateCount, Integer.class, day.getDate1());
					if (countpsa > 0) {
						psa = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyPSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (psa.get(0).getMopsSIN() != null && !psa.get(0).getMopsSIN().isNaN()) {
							bean.addsecChartMeasuresDaily(psa.get(0).getMopsSIN());
						} else {
							bean.addsecChartMeasuresDaily(null);
						}
					} else {
						bean.addsecChartMeasuresDaily(null);
					}
					
					int countinnsa = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyINNSAOnDateCount, Integer.class, day.getDate1());
					if (countinnsa > 0) {
						innsa = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyINNSAOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (innsa.get(0).getMopsMUM() != null && !innsa.get(0).getMopsMUM().isNaN()) {
							bean.addthreeChartMeasuresDaily(innsa.get(0).getMopsMUM());
						} else {
							bean.addthreeChartMeasuresDaily(null);
						}
					} else {
						bean.addthreeChartMeasuresDaily(null);
					}

					int countlkcmb = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyLKCMBOnDateCount, Integer.class, day.getDate1());
					if (countlkcmb > 0) {
						lkcmb = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyLKCMBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (lkcmb.get(0).getMopsCOL() != null && !lkcmb.get(0).getMopsCOL().isNaN()) {
							bean.addfourChartMeasuresDaily(lkcmb.get(0).getMopsCOL());
						} else {
							bean.addfourChartMeasuresDaily(null);
						}
					} else {
						bean.addfourChartMeasuresDaily(null);
					}

					int countesalg = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyESALGOnDateCount, Integer.class, day.getDate1());
					if (countesalg > 0) {
						esalg = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyESALGOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (esalg.get(0).getMopsALG() != null && !esalg.get(0).getMopsALG().isNaN()) {
							bean.addfiveChartMeasuresDaily(esalg.get(0).getMopsALG());
						} else {
							bean.addfiveChartMeasuresDaily(null);
						}
					} else {
						bean.addfiveChartMeasuresDaily(null);
					}

					int countgigib = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.mopsqtyGIGIBOnDateCount, Integer.class, day.getDate1());
					if (countgigib > 0) {
						gigib = jdbcTemplate.query(BunkerPlattsQueryUtil.mopsqtyGIGIBOnDate, new Object[] { day.getDate1() }, new BeanPropertyRowMapper<>(BunkerPlatts.class));
						if (gigib.get(0).getMopsGIB() != null && !gigib.get(0).getMopsGIB().isNaN()) {
							bean.addsixChartMeasuresDaily(gigib.get(0).getMopsGIB());
						} else {
							bean.addsixChartMeasuresDaily(null);
						}
					} else {
						bean.addsixChartMeasuresDaily(null);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getlist", e);
		}
		return bean;
	}

	@Override
	public int checkPort(String portCode) throws Exception {
		Integer isPort = 0;
		try {

			isPort = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.CHECK_PORT, Integer.class, portCode);

			// isPort =
			// jdbcTemplate.queryForInt(BunkerPlattsQueryUtil.CHECK_PORT, new
			// Object[] { portCode });

		} catch (Exception e) {

		}
		return isPort;
	}

	@Override
	public int checkPortandDate(String portCode, String date) throws Exception {
		Integer isPort1 = 0;
		try {
			isPort1 = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.get_count, Integer.class, portCode, date);
		} catch (Exception e) {

		}
		return isPort1;
	}

	// upload

	@Override
	@Transactional
	public String uploadFile(ArrayList<BunkerPlattesFileUploadBean> bunkerList, BunkerPlattesFileUploadBean objFileUploadBean2) throws Exception {

		int value = 0, detailValue = 0;
		String createdBy = "";
		BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			int[] types1 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };

			Object[] params1 = new Object[] { objFileUploadBean2.getPort(), objFileUploadBean2.getDate(), objFileUploadBean2.getLowsulphur(), objFileUploadBean2.getHighsulphur(),
					objFileUploadBean2.getLsmgo(), objFileUploadBean2.getMgohighsulphur(), objFileUploadBean2.getMgo5() };

			value = jdbcTemplate.update(BunkerPlattsQueryUtil.sInsertAEFUJport, params1);

		} catch (Exception e) {
			e.getMessage();
			e.printStackTrace();
		}
		return createdBy;

	}

	@Override
	@Transactional
	public String uploadpsaportFile(ArrayList<BunkerPlattesFileUploadBean> bunkerList, BunkerPlattesFileUploadBean objFileUploadBean2) throws Exception {

		int value = 0, detailValue = 0;
		String createdBypsa = "";
		BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			int[] types1 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };

			/*
			 * Object[] params1 = new Object[]
			 * {objFileUploadBean.getPort(),objFileUploadBean.getDate(),
			 * objFileUploadBean.getLowsulphur(),
			 * objFileUploadBean.getMgsulphur(),objFileUploadBean.
			 * getMgohighsulphur(),objFileUploadBean.getSulphurmgo(),
			 * objFileUploadBean.getMopssulphur(),objFileUploadBean.
			 * getGoppmsulphur()};
			 */

			Object[] params1 = new Object[] { objFileUploadBean2.getPort(), objFileUploadBean2.getDate(), objFileUploadBean2.getLowsulphur(), objFileUploadBean2.getHighsulphur(),
					objFileUploadBean2.getLsmgo(), objFileUploadBean2.getMgohighsulphur(), objFileUploadBean2.getGoppmsulphur(), objFileUploadBean2.getMopssulphur() };

			value = jdbcTemplate.update(BunkerPlattsQueryUtil.sInsertpsaport, params1);

		} catch (Exception e) {
			e.getMessage();
			e.printStackTrace();
		}
		return createdBypsa;

	}

	@Override
	public List getPort(String voyage) {
		ArrayList PortList = new ArrayList();
		List<Map<String, Object>> indianPortRowMap = jdbcTemplate.queryForList(BunkerPlattsQueryUtil.GET_PORT_CHECK, new Object[] { voyage });
		for (Map row : indianPortRowMap) {
			PortList.add(row.get("pol"));
		}
		System.out.println("indianPortList" + PortList);
		return PortList;
	}

	@Override
	public HashMap<String, String> getMandatoryFields() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BunkerPlattsResultBean getviewVlsfoMgoList(BunkerPlatts objBean) throws SQLException {
		// TODO Auto-generated method stub

		BunkerPlattsResultBean rbean = new BunkerPlattsResultBean();
		String whereConhead = "";
		String whereCon = "";
		
		List tableData = new ArrayList<>();	
		List avgList = new ArrayList<>();	
		List headerList = new ArrayList<>();
		List<BunkerPlatts> excelheader = new ArrayList<>();
		
		
		Connection connection = null;
		connection = jdbcTemplate.getDataSource().getConnection();
		ResultSet result = null;

		try {
			
			
			if(objBean.getBunkerType().equalsIgnoreCase("VLSFO")) {
								
				if(objBean.getFromdatevlsfo() != null && !objBean.getFromdatevlsfo().isEmpty()) {
					whereCon = " where date >= to_timestamp('"+objBean.getFromdatevlsfo()+"','dd/mm/yyyy') ";
					whereConhead = " where from_date >= to_timestamp('"+objBean.getFromdatevlsfo()+"','dd/mm/yyyy') ";
				}
				
				if(objBean.getToDatevlsfo() != null && !objBean.getToDatevlsfo().isEmpty()) {
					whereCon = whereCon + " and date <= to_timestamp('"+objBean.getToDatevlsfo()+"','dd/mm/yyyy') ";
					whereConhead = whereConhead + " and from_date <= to_timestamp('"+objBean.getToDatevlsfo()+"','dd/mm/yyyy') ";
				}
				
				System.out.print(BunkerPlattsQueryUtil.GET_Port_Headers+whereConhead+" ORDER BY port asc");
				List<Map<String,Object>> rowss = jdbcTemplate.queryForList(BunkerPlattsQueryUtil.GET_Port_Headers+whereConhead+" ORDER BY port asc");
				
				for(Map row:rowss) {
					BunkerPlatts bean = new BunkerPlatts();
					bean.setPort(row.get("port").toString());
					excelheader.add(bean);
					
					String port = row.get("port").toString();
					headerList.add(port);
				}
			

				StringBuilder queryBuilder = new StringBuilder();

				queryBuilder.append("SELECT to_char(date,'dd/mm/yyyy') as date,orderdate, ");
				for (int i=0;i<headerList.size();i++) {
				  queryBuilder.append("coalesce(sum(").append(headerList.get(i)).append("), 0) AS ").append(headerList.get(i)).append(", ");
				}
				queryBuilder.delete(queryBuilder.length() - 2, queryBuilder.length());  // Remove the trailing comma and space

				queryBuilder.append(" FROM crosstab ( ");
				queryBuilder.append("$$select from_date,from_date as orderdate, port, sum((null_or_empty(low_sulphur, '0'))::numeric)::int as lowsulphur from bunker_platts group by port, from_date$$, ");
				queryBuilder.append("$$select unnest('{" + String.join(",", headerList) + "}'::text[])$$ ) AS ct ");
				queryBuilder.append("(date timestamp,orderdate character varying, ").append(String.join(" numeric, ", headerList)).append(" numeric) ");
				queryBuilder.append( whereCon +" GROUP BY orderdate,date ORDER BY orderdate DESC");

				String finalQuery = queryBuilder.toString();


				System.out.print(finalQuery);
				Statement stmt = connection.createStatement();
				result = stmt.executeQuery(finalQuery);
				
				

				while (result.next()) {
				    Map<String, Object> row = new HashMap<>();
				    ResultSetMetaData metaData = result.getMetaData();
				    int columnCount = metaData.getColumnCount();

				    for (int i = 1; i <= columnCount; i++) {
				        String columnName = metaData.getColumnName(i);
				        Object columnValue = result.getObject(i);
				        row.put(columnName, columnValue);
				    }

				    tableData.add(row);
				}
				
				String avgquery = "with a as(select count(*) portcount,port,sum((null_or_empty(low_sulphur,'0'))::numeric)::int as lowsulphur from bunker_platts "
						+ whereConhead + " group by port order by port asc)"
						+ "	select port,avg(lowsulphur/portcount) as avgmg from a group by port order by port asc";
				//" select port,sum((null_or_empty(low_sulphur,'0'))::numeric)::int as lowsulphur from bunker_platts "+ whereConhead + " group by port order by port asc";
				avgList = jdbcTemplate.queryForList(avgquery);
				
				
			}else if(objBean.getBunkerType().equalsIgnoreCase("LSMGO")) {
				

				if(objBean.getFromdate() != null && !objBean.getFromdate().isEmpty()) {
					whereCon = " where date >= to_timestamp('"+objBean.getFromdate()+"','dd/mm/yyyy') ";
					whereConhead = " where from_date >= to_timestamp('"+objBean.getFromdate()+"','dd/mm/yyyy') ";
				}
				
				if(objBean.getToDate() != null && !objBean.getToDate().isEmpty()) {
					whereCon = whereCon + " and date <= to_timestamp('"+objBean.getToDate()+"','dd/mm/yyyy') ";
					whereConhead = whereConhead + " and from_date <= to_timestamp('"+objBean.getToDate()+"','dd/mm/yyyy')";
				}

				List<Map<String, Object>> rowss = jdbcTemplate.queryForList(BunkerPlattsQueryUtil.GET_Port_Headers + whereConhead + " ORDER BY port asc");

				for (Map row : rowss) {
					BunkerPlatts bean = new BunkerPlatts();
					bean.setPort(row.get("port").toString());
					excelheader.add(bean);
					
					String port = row.get("port").toString();
					headerList.add(port);
				}
				
				StringBuilder queryBuilder = new StringBuilder();

				queryBuilder.append("SELECT to_char(date,'dd/mm/yyyy') as date,orderdate, ");
				for (int i=0;i<headerList.size();i++) {
				  queryBuilder.append("coalesce(sum(").append(headerList.get(i)).append("), 0) AS ").append(headerList.get(i)).append(", ");
				}
				queryBuilder.delete(queryBuilder.length() - 2, queryBuilder.length());  // Remove the trailing comma and space

				queryBuilder.append(" FROM crosstab ( ");
				queryBuilder.append("$$select from_date,from_date as orderdate, port, sum((null_or_empty(mgo_sulphur, '0'))::numeric)::int as mgsulphur from bunker_platts group by port, from_date$$, ");
				queryBuilder.append("$$select unnest('{" + String.join(",", headerList) + "}'::text[])$$ ) AS ct ");
				queryBuilder.append("(date timestamp,orderdate character varying, ").append(String.join(" numeric, ", headerList)).append(" numeric) ");
				queryBuilder.append( whereCon +" GROUP BY orderdate,date ORDER BY orderdate DESC");

				String finalQuery = queryBuilder.toString();


				System.out.print(finalQuery);
				Statement stmt = connection.createStatement();
				result = stmt.executeQuery(finalQuery);
				
				

				while (result.next()) {
				    Map<String, Object> row = new HashMap<>();
				    ResultSetMetaData metaData = result.getMetaData();
				    int columnCount = metaData.getColumnCount();

				    for (int i = 1; i <= columnCount; i++) {
				        String columnName = metaData.getColumnName(i);
				        Object columnValue = result.getObject(i);
				        row.put(columnName, columnValue);
				    }

				    tableData.add(row);
				}
				
				String avgquery = "with a as(select count(*) portcount,port,sum((null_or_empty(mgo_sulphur,'0'))::numeric)::int as mgsulphur from bunker_platts "
						+ whereConhead + " group by port order by port asc)"
						+ "	select port,avg(mgsulphur/portcount) as avgmg from a group by port order by port asc";
						
						//" select port,sum((null_or_empty(mgo_sulphur,'0'))::numeric)::int as mgsulphur from bunker_platts "+ whereConhead + " group by port order by port asc";
				avgList = jdbcTemplate.queryForList(avgquery);
			}
			
			rbean.setSearchlist(tableData);
			rbean.setAvglist(avgList);
			rbean.setHeaderList(excelheader);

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
			return rbean;
	}

	@Override
	public BunkerPlattsResultBean InsertPdfRate(List<BunkerPlattesFileUploadBean> headerDataList,String fulltext,String ref) {
		// TODO Auto-generated method stub
		BunkerPlattsResultBean rbean = new BunkerPlattsResultBean();
		String userid = "";
		if(ref.equalsIgnoreCase("uploadScreen")) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		userid = userDetails.getUserId();
		}
		try {
			
			int row = 0;
			
			for (BunkerPlattesFileUploadBean bean : headerDataList) {
				
					jdbcTemplate.update(BunkerPlattsQueryUtil.ADD_pdf_data,
								new Object[] {bean.getPortabb(),bean.getDate(), bean.getRates()});
					
					if(row == 0) {
					row = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.max_row,Integer.class);
					}

				}
			
			jdbcTemplate.update(BunkerPlattsQueryUtil.update_pdf_data, fulltext, row);
			
			List<Map<String,Object>> mappedlist = jdbcTemplate.queryForList(BunkerPlattsQueryUtil.mapped_list,headerDataList.get(0).getDate());
			
			int checkBPCount = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.get_bp_count, Integer.class, headerDataList.get(0).getDate());

			if (checkBPCount == 0) {
				for (Map rowss : mappedlist) {

					BunkerPlatts bunkerbean = new BunkerPlatts();
					int checkCount = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.get_count, Integer.class, rowss.get("port").toString(), rowss.get("bunker_date").toString());

					bunkerbean.setPort(rowss.get("port").toString());
					bunkerbean.setDate(rowss.get("bunker_date").toString());

					String[] fueltype = rowss.get("fueltype").toString().split("-");
					String[] fuelrates = rowss.get("fuelrates").toString().split("-");

					for (int i = 0; i < fueltype.length; i++) {
						if (fueltype[i].equalsIgnoreCase("BT001")) {
							bunkerbean.setHighsulphur(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT002")) {
							bunkerbean.setMgohighsulphur(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT010")) {
							bunkerbean.setMgsulphur(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT012")) {
							bunkerbean.setLowsulphur(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT014")) {
							bunkerbean.setMopssulphur(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT016")) {
							bunkerbean.setBiofuel(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT017")) {
							bunkerbean.setBiofuelUcome(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT018")) {
							bunkerbean.setBiofuelFame(fuelrates[i]);
						}
					}

					if (checkCount == 0) {
						String DBcode = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.GENERATE_CODE, String.class);

						if (ref.equalsIgnoreCase("uploadScreen")) {
							jdbcTemplate.update(BunkerPlattsQueryUtil.ADD_TENDER_CALENDAR,
									new Object[] { DBcode, bunkerbean.getPort(), bunkerbean.getDate(), bunkerbean.getHighsulphur(), bunkerbean.getLowsulphur(),
											bunkerbean.getMgsulphur(), bunkerbean.getMgohighsulphur(), 0, bunkerbean.getMopssulphur(), 0, bunkerbean.getBiofuel(),
											bunkerbean.getBiofuelUcome(), bunkerbean.getBiofuelFame(), userid });
							UserLog userLog = userlogDao.userLogForInsert(bunkerbean, DBcode, userid);
							try {
//								insertBunkerDetailSafeen(bunkerbean);
//								insertBunkerDetailPaphos(bunkerbean);
							}catch(Exception e) {
								e.printStackTrace();
							}
							

						} else {

							jdbcTemplate.update(BunkerPlattsQueryUtil.ADD_TENDER_CALENDAR,
									new Object[] { DBcode, bunkerbean.getPort(), bunkerbean.getDate(), bunkerbean.getHighsulphur(), bunkerbean.getLowsulphur(),
											bunkerbean.getMgsulphur(), bunkerbean.getMgohighsulphur(), 0, bunkerbean.getMopssulphur(), 0, bunkerbean.getBiofuel(),
											bunkerbean.getBiofuelUcome(), bunkerbean.getBiofuelFame(), "M001" });
							try {
//								insertBunkerDetailSafeen(bunkerbean);
//								insertBunkerDetailPaphos(bunkerbean);
							}catch(Exception e) {
								e.printStackTrace();
							}
							
						}

						rbean.setSuccess(true);
					} else {
						rbean.setSuccess(false);
						rbean.setMessage("Rates are already available for this date " + bunkerbean.getDate());
						break;
					}
				}
			} else {
				rbean.setSuccess(false);
				rbean.setMessage("Rates are already available for this date "+ headerDataList.get(0).getDate());
			}
		} catch (Exception e) {
			e.printStackTrace();
			rbean.setSuccess(false);
		}

		return rbean;
	}
	

	private void insertBunkerDetailPaphos(BunkerPlatts bunkerbean) {
		
		try {

			String bunkerCode = bunkerbean.getBunkerCode() != null ? bunkerbean.getBunkerCode() : "0";
            String port = bunkerbean.getPort() != null ? bunkerbean.getPort() : "0";
            String fromDate = bunkerbean.getDate() != null ? bunkerbean.getDate() : "0";
            String lowsulphur = bunkerbean.getLowsulphur() != null ? bunkerbean.getLowsulphur() : "0";
            String highsulphur = bunkerbean.getHighsulphur() != null ? bunkerbean.getHighsulphur() : "0";
            String mgsulphur = bunkerbean.getMgsulphur() != null ? bunkerbean.getMgsulphur() : "0";
            String mgohighsulphur = bunkerbean.getMgohighsulphur() != null ? bunkerbean.getMgohighsulphur() : "0";
            String sulphurmgo = bunkerbean.getSulphurmgo() != null ? bunkerbean.getSulphurmgo() : "0";
            String mopssulphur = bunkerbean.getMopssulphur() != null ? bunkerbean.getMopssulphur() : "0";
            String goppmsulphur = bunkerbean.getGoppmsulphur() != null ? bunkerbean.getGoppmsulphur() : "0";

           // URL url = new URL("http://localhost:8075/app/bunkerplats/getbunkerReport?bunkerCode=" + bunkerCode	
		
            //URL url = new URL("https://sfms.adports.ae/SAFEEN/app/bunkerplats/getbunkerReport?bunkerCode=" + bunkerCode
//			  URL url = new URL("http://91.75.72.212:8080/PAPHOS/app/bunkerplats/getbunkerReport?bunkerCode=" + bunkerCode	
//					
//                    + "&port=" + port
//                    + "&fromDate=" + URLEncoder.encode(fromDate, "UTF-8")
//                    + "&lowsulphur=" + lowsulphur
//                    + "&highsulphur=" + highsulphur
//                    + "&mgsulphur=" + mgsulphur
//                    + "&mgohighsulphur=" + mgohighsulphur
//                    + "&sulphurmgo=" + sulphurmgo
//                    + "&mopssulphur=" + mopssulphur
//                    + "&goppmsulphur=" + goppmsulphur);
//
//          
//			
//			System.out.print(url);
//			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//			connection.setRequestMethod("GET");
//
//			BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
//			String inputLine;
//			StringBuilder content = new StringBuilder();
//			while ((inputLine = in.readLine()) != null) {
//				content.append(inputLine);
//			}
//			in.close();
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void insertBunkerDetailSafeen(BunkerPlatts bunkerbean) {
		
		try {

			String bunkerCode = bunkerbean.getBunkerCode() != null ? bunkerbean.getBunkerCode() : "0";
            String port = bunkerbean.getPort() != null ? bunkerbean.getPort() : "0";
            String fromDate = bunkerbean.getDate() != null ? bunkerbean.getDate() : "0";
            String lowsulphur = bunkerbean.getLowsulphur() != null ? bunkerbean.getLowsulphur() : "0";
            String highsulphur = bunkerbean.getHighsulphur() != null ? bunkerbean.getHighsulphur() : "0";
            String mgsulphur = bunkerbean.getMgsulphur() != null ? bunkerbean.getMgsulphur() : "0";
            String mgohighsulphur = bunkerbean.getMgohighsulphur() != null ? bunkerbean.getMgohighsulphur() : "0";
            String sulphurmgo = bunkerbean.getSulphurmgo() != null ? bunkerbean.getSulphurmgo() : "0";
            String mopssulphur = bunkerbean.getMopssulphur() != null ? bunkerbean.getMopssulphur() : "0";
            String goppmsulphur = bunkerbean.getGoppmsulphur() != null ? bunkerbean.getGoppmsulphur() : "0";


			//URL url = new URL("http://192.168.5.77:8060/SAFEEN/app/bunkerplats/getbunkerReport?bunkerCode=" + bunkerCode
					
//			URL url = new URL("https://sfms.adports.ae/SAFEEN/app/bunkerplats/getbunkerReport?bunkerCode=" + bunkerCode		
//                    + "&port=" + port
//                    + "&fromDate=" + URLEncoder.encode(fromDate, "UTF-8")
//                    + "&lowsulphur=" + lowsulphur
//                    + "&highsulphur=" + highsulphur
//                    + "&mgsulphur=" + mgsulphur
//                    + "&mgohighsulphur=" + mgohighsulphur
//                    + "&sulphurmgo=" + sulphurmgo
//                    + "&mopssulphur=" + mopssulphur
//                    + "&goppmsulphur=" + goppmsulphur);
//
//          
//			
//			System.out.print(url);
//			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//			connection.setRequestMethod("GET");
//
//			BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
//			String inputLine;
//			StringBuilder content = new StringBuilder();
//			while ((inputLine = in.readLine()) != null) {
//				content.append(inputLine);
//			}
//			in.close();
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public BunkerPlattsResultBean reInsertPdfRate(List<BunkerPlattesFileUploadBean> headerDataList,String fulltext,String ref) {
		// TODO Auto-generated method stub
		BunkerPlattsResultBean rbean = new BunkerPlattsResultBean();
		String userid = "";
		if(ref.equalsIgnoreCase("uploadScreen")) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		userid = userDetails.getUserId();
		}
		try {
			
			int row = 0;
			
			for (BunkerPlattesFileUploadBean bean : headerDataList) {
				
					jdbcTemplate.update(BunkerPlattsQueryUtil.ADD_pdf_data,
								new Object[] {bean.getPortabb(),bean.getDate(), bean.getRates()});
					
					if(row == 0) {
					row = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.max_row,Integer.class);
					}

				}
			
			jdbcTemplate.update(BunkerPlattsQueryUtil.update_pdf_data, fulltext, row);
			
			List<Map<String,Object>> mappedlist = jdbcTemplate.queryForList(BunkerPlattsQueryUtil.mapped_list,headerDataList.get(0).getDate());
			
			int checkBPCount = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.get_bp_count, Integer.class, headerDataList.get(0).getDate());

			if (checkBPCount > 0) {
				jdbcTemplate.update(BunkerPlattsQueryUtil.delete_old_data, headerDataList.get(0).getDate());
			}
				for (Map rowss : mappedlist) {

					BunkerPlatts bunkerbean = new BunkerPlatts();

					bunkerbean.setPort(rowss.get("port").toString());
					bunkerbean.setDate(rowss.get("bunker_date").toString());

					String[] fueltype = rowss.get("fueltype").toString().split("-");
					String[] fuelrates = rowss.get("fuelrates").toString().split("-");

					for (int i = 0; i < fueltype.length; i++) {
						if (fueltype[i].equalsIgnoreCase("BT001")) {
							bunkerbean.setHighsulphur(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT002")) {
							bunkerbean.setMgohighsulphur(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT010")) {
							bunkerbean.setMgsulphur(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT012")) {
							bunkerbean.setLowsulphur(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT014")) {
							bunkerbean.setMopssulphur(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT016")) {
							bunkerbean.setBiofuel(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT017")) {
							bunkerbean.setBiofuelUcome(fuelrates[i]);
						} else if (fueltype[i].equalsIgnoreCase("BT018")) {
							bunkerbean.setBiofuelFame(fuelrates[i]);
						}
					}

						String DBcode = jdbcTemplate.queryForObject(BunkerPlattsQueryUtil.GENERATE_CODE, String.class);

						if (ref.equalsIgnoreCase("uploadScreen")) {
							jdbcTemplate.update(BunkerPlattsQueryUtil.ADD_TENDER_CALENDAR,
									new Object[] { DBcode, bunkerbean.getPort(), bunkerbean.getDate(), bunkerbean.getHighsulphur(), bunkerbean.getLowsulphur(),
											bunkerbean.getMgsulphur(), bunkerbean.getMgohighsulphur(), 0, bunkerbean.getMopssulphur(), 0, bunkerbean.getBiofuel(),
											bunkerbean.getBiofuelUcome(), bunkerbean.getBiofuelFame(),  userid });

							UserLog userLog = userlogDao.userLogForInsert(bunkerbean, DBcode, userid);

						} else {

							jdbcTemplate.update(BunkerPlattsQueryUtil.ADD_TENDER_CALENDAR,
									new Object[] { DBcode, bunkerbean.getPort(), bunkerbean.getDate(), bunkerbean.getHighsulphur(), bunkerbean.getLowsulphur(),
											bunkerbean.getMgsulphur(), bunkerbean.getMgohighsulphur(), 0, bunkerbean.getMopssulphur(), 0, bunkerbean.getBiofuel(),
											bunkerbean.getBiofuelUcome(), bunkerbean.getBiofuelFame(),  "M001" });

						}

						rbean.setSuccess(true);
				}
		} catch (Exception e) {
			e.printStackTrace();
			rbean.setSuccess(false);
		}

		return rbean;
	}
	
	@Override
	public String generateExcelReportNew(BunkerPlatts objRequestBean, String path, String number) throws IOException {
		
		
		String Formcode = "F3815";
		String Exporttype=".xlsx";
		String ExportName="BunkerPlattsReport";
		
		String fileName = "";
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet1 = wb.createSheet("Bunker Platts Report");
			sheet1.setZoom(10, 11);
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);
			

			XSSFCellStyle my_style2 = wb.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2.setLocked(true);
			my_style2.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.index);
			my_style2.setFillPattern(my_style2.SOLID_FOREGROUND);
			Font innerFont = wb.createFont();
			innerFont.setFontHeight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontName("Gill Sans MT");
			innerFont.setColor(IndexedColors.BLACK.index);
			innerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontHeightInPoints((short) 10);
			my_style2.setFont(innerFont);
			
			XSSFCellStyle styleHead = wb.createCellStyle();
			styleHead.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderRight(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderTop(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			styleHead.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			styleHead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			styleHead.setAlignment(styleHead.ALIGN_CENTER);
			styleHead.setLocked(true);
			styleHead.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.index);
			styleHead.setFillPattern(styleHead.SOLID_FOREGROUND);
			Font fontHead = wb.createFont();
			fontHead.setFontHeight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontName("Gill Sans MT");
			fontHead.setColor(IndexedColors.BLACK.index);
			fontHead.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontHeightInPoints((short) 10);
			styleHead.setFont(fontHead);

			Font font1 = wb.createFont();
			CellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			style1.setFont(font1);
			style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			style1.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			style1.setAlignment(styleHead.ALIGN_CENTER);

			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			PrintSetup ps = sheet1.getPrintSetup();
			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			int rowNumber = 3;
			// heading row

			Row row0 = sheet1.createRow((short) 0);
			Row row1 = sheet1.createRow(1);
			Row row2 = sheet1.createRow(2);
			Row row3 = sheet1.createRow(3);
			org.apache.poi.ss.usermodel.Cell cell;
			//setHeading(wb, my_style2);

			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 17));
			cell = row0.createCell((short) 0);
			cell.setCellStyle(my_style2);
			cell.setCellValue("Bunker Platts Report");
			
			cell = row1.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Date");

			cell = row1.createCell((short) 1);
			cell.setCellStyle(styleHead);
			cell.setCellValue("FUJAIRAH");

			cell = row1.createCell((short) 2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("FUJAIRAH");

			cell = row1.createCell((short) 3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("FUJAIRAH");


			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 1, (short) 4));
			cell = row1.createCell((short) 4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("FUJAIRAH");
			
			cell = row1.createCell((short) 5);
			cell.setCellStyle(styleHead);
			cell.setCellValue("SINGAPORE");

			cell = row1.createCell((short) 6);
			cell.setCellStyle(styleHead);
			cell.setCellValue("SINGAPORE");

			cell = row1.createCell((short) 7);
			cell.setCellStyle(styleHead);
			cell.setCellValue("SINGAPORE");

			cell = row1.createCell((short) 8);
			cell.setCellStyle(styleHead);
			cell.setCellValue("SINGAPORE");

			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 5, (short) 9));
			cell = row1.createCell((short) 9);
			cell.setCellStyle(styleHead);
			cell.setCellValue("SINGAPORE");

			cell = row1.createCell((short) 10);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MUMBAI");

			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 10, (short) 11));
			cell = row1.createCell((short) 11);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MUMBAI");

			cell = row1.createCell((short) 12);
			cell.setCellStyle(styleHead);
			cell.setCellValue("COLOMBO");

			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 12, (short) 13));
			cell = row1.createCell((short) 13);
			cell.setCellStyle(styleHead);
			cell.setCellValue("COLOMBO");

			cell = row1.createCell((short) 14);
			cell.setCellStyle(styleHead);
			cell.setCellValue("ALGECIRAS");

			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 14, (short) 15));
			cell = row1.createCell((short) 15);
			cell.setCellStyle(styleHead);
			cell.setCellValue("ALGECIRAS");

			cell = row1.createCell((short) 16);
			cell.setCellStyle(styleHead);
			cell.setCellValue("GIBRALTAR");

			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 16, (short) 17));
			cell = row1.createCell((short) 17);
			cell.setCellStyle(styleHead);
			cell.setCellValue("GIBRALTAR");
			
			cell = row2.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Date");

			cell = row2.createCell((short) 1);
			cell.setCellStyle(styleHead);
			cell.setCellValue("PUAXP00");

			cell = row2.createCell((short) 2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AARKH00");

			cell = row2.createCell((short) 3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MFFJD00");

			cell = row2.createCell((short) 4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AAXYP00");
			
			cell = row2.createCell((short) 5);
			cell.setCellStyle(styleHead);
			cell.setCellValue("PUAFT00");

			cell = row2.createCell((short) 6);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AALMZ00");

			cell = row2.createCell((short) 7);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AMFSA00");

			cell = row2.createCell((short) 8);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MFSPD00");

			cell = row2.createCell((short) 9);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AAXYO00");

			cell = row2.createCell((short) 10);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MFDMM00");

			cell = row2.createCell((short) 11);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MGDMM00");

			cell = row2.createCell((short) 12);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MFDCL00");

			cell = row2.createCell((short) 13);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MGDCL00");

			cell = row2.createCell((short) 14);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MFAGD00");

			cell = row2.createCell((short) 15);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AARSH00");

			cell = row2.createCell((short) 16);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MFGBD00");

			cell = row2.createCell((short) 17);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AARSU00");

			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 3, 0, (short) 0));
			cell = row3.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Date");

			cell = row3.createCell((short) 1);
			cell.setCellStyle(styleHead);
			cell.setCellValue("HSFO");

			cell = row3.createCell((short) 2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MGO");

			cell = row3.createCell((short) 3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO");

			cell = row3.createCell((short) 4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("LSMGO");
			
			cell = row3.createCell((short) 5);
			cell.setCellStyle(styleHead);
			cell.setCellValue("HSFO");

			cell = row3.createCell((short) 6);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MGO");

			cell = row3.createCell((short) 7);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MOPS 0.5");

			cell = row3.createCell((short) 8);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO");

			cell = row3.createCell((short) 9);
			cell.setCellStyle(styleHead);
			cell.setCellValue("LSMGO");

			cell = row3.createCell((short) 10);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO");

			cell = row3.createCell((short) 11);
			cell.setCellStyle(styleHead);
			cell.setCellValue("LSMGO");

			cell = row3.createCell((short) 12);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO");

			cell = row3.createCell((short) 13);
			cell.setCellStyle(styleHead);
			cell.setCellValue("LSMGO");

			cell = row3.createCell((short) 14);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO");

			cell = row3.createCell((short) 15);
			cell.setCellStyle(styleHead);
			cell.setCellValue("LSMGO");

			cell = row3.createCell((short) 16);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO");

			cell = row3.createCell((short) 17);
			cell.setCellStyle(styleHead);
			cell.setCellValue("LSMGO");

			String condition = " and 1=1";
			if (objRequestBean.getFromDateFilter() != null && !objRequestBean.getFromDateFilter().isEmpty()) {
				condition += " and from_date::date>=to_date('"+objRequestBean.getFromDateFilter()+"','DD/MM/YYYY')";
			}
			if (objRequestBean.getToDateFilter() != null && !objRequestBean.getToDateFilter().isEmpty()) {
				condition += " and from_date::date<=to_date('"+objRequestBean.getToDateFilter()+"','DD/MM/YYYY')";
			}
			condition += " group by from_date  order by from_date desc ";

			XSSFCellStyle dateCellStyle = wb.createCellStyle();

			XSSFDataFormat dataFormat = wb.createDataFormat();
			short format = dataFormat.getFormat("dd/MM/yyyy");
			dateCellStyle.setDataFormat(format);
			SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");
			
			List<Map<String, Object>> lbunkerVal = jdbcTemplate.queryForList(BunkerPlattsQueryUtil.GET_TENDER_LIST_NEW + condition);

				for (Map<String, Object> valuesNew : lbunkerVal) {
					rowNumber += 1;
					Row row = sheet1.createRow((short) rowNumber);


					cell = row.createCell((short) 0);
					Date dateValue = dt1.parse(valuesNew.get("date").toString());
					cell.setCellValue(dateValue);
					cell.setCellStyle(dateCellStyle);
					
					if (valuesNew.get("port").toString().contains("-")) {
						String[] portValues = valuesNew.get("port").toString().split("-");
						String[] lowSulphur = valuesNew.get("lowsulphur").toString().split("-");
						String[] mgSulphur = valuesNew.get("mgsulphur").toString().split("-");
						String[] mgoHighSulphur = valuesNew.get("mgohighsulphur").toString().split("-");
						String[] highSulphur = valuesNew.get("highsulphur").toString().split("-");
						String[] mopsSulphur = valuesNew.get("mopssulphur").toString().split("-");
						for (int i=0; i<portValues.length; i++) {
							
							if (portValues[i].equalsIgnoreCase("AEFUJ")) {
								cell = row.createCell((short) 1);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cell = row.createCell((short) 2);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cell = row.createCell((short) 3);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cell = row.createCell((short) 4);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));								
							} else if (portValues[i].equalsIgnoreCase("SGSIN")) {
								cell = row.createCell((short) 5);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cell = row.createCell((short) 6);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cell = row.createCell((short) 7);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

								cell = row.createCell((short) 8);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cell = row.createCell((short) 9);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("INNSA")) {

								cell = row.createCell((short) 10);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cell = row.createCell((short) 11);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("LKCMB")) {

								cell = row.createCell((short) 12);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cell = row.createCell((short) 13);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("ESALG")) {

								cell = row.createCell((short) 14);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cell = row.createCell((short) 15);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("GIGIB")) {

								cell = row.createCell((short) 16);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cell = row.createCell((short) 17);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							} /*
								 * else if
								 * (portValues[i].equalsIgnoreCase("INCOK")) {
								 * 
								 * cell = row.createCell((short) 18);
								 * cell.setCellValue(Double.valueOf(CommonUtil.
								 * returnZeroForNull(lowSulphur[i].toString())))
								 * ;
								 * 
								 * cell = row.createCell((short) 19);
								 * cell.setCellValue(Double.valueOf(CommonUtil.
								 * returnZeroForNull(mgSulphur[i].toString())));
								 * }
								 */
						}					
					} else {
						
						if (valuesNew.get("port").toString().equalsIgnoreCase("AEFUJ")) {
							cell = row.createCell((short) 1);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cell = row.createCell((short) 2);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgohighsulphur").toString())));

							cell = row.createCell((short) 3);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowsulphur").toString())));

							cell = row.createCell((short) 4);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgsulphur").toString())));		
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("SGSIN")) {
							cell = row.createCell((short) 5);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cell = row.createCell((short) 6);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgohighsulphur").toString())));

							cell = row.createCell((short) 7);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mopssulphur").toString())));

							cell = row.createCell((short) 8);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowsulphur").toString())));

							cell = row.createCell((short) 9);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgsulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("INNSA")) {

							cell = row.createCell((short) 10);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowsulphur").toString())));

							cell = row.createCell((short) 11);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgsulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("LKCMB")) {

							cell = row.createCell((short) 12);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowsulphur").toString())));

							cell = row.createCell((short) 13);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgsulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("ESALG")) {

							cell = row.createCell((short) 14);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowsulphur").toString())));

							cell = row.createCell((short) 15);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgsulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("GIGIB")) {

							cell = row.createCell((short) 16);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowsulphur").toString())));

							cell = row.createCell((short) 17);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgsulphur").toString())));
						} /*
							 * else if (valuesNew.get("port").toString().
							 * equalsIgnoreCase("INCOK")) {
							 * 
							 * cell = row.createCell((short) 18);
							 * cell.setCellValue(Double.valueOf(CommonUtil.
							 * returnZeroForNull(valuesNew.get("lowsulphur").
							 * toString())));
							 * 
							 * cell = row.createCell((short) 19);
							 * cell.setCellValue(Double.valueOf(CommonUtil.
							 * returnZeroForNull(valuesNew.get("mgsulphur").
							 * toString()))); }
							 */
					}
				}
			for (int i = 0; i < 27; i++) {
					sheet1.autoSizeColumn(i);
			}
			sheet1.setColumnWidth(0, 20*400);
			sheet1.setZoom(10, 11);

			writeExcel(wb, path, number);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;
	}
	

	@Override
	public String generateExcelReportRegional(BunkerPlatts objRequestBean, String path, String number) throws IOException {
		String fileName = "";
		
		String Formcode = "F3815";
		String Exporttype=".xlsx";
		String ExportName="BunkerPlattsReport";
		
		try {

			String condition = " and 1=1";
			boolean validtn = false;
			if (objRequestBean.getFromDateFilter() != null && !objRequestBean.getFromDateFilter().isEmpty()) {
				condition += " and from_date::date>=to_date('"+objRequestBean.getFromDateFilter()+"','DD/MM/YYYY')";
				validtn = true;
			}
			if (objRequestBean.getToDateFilter() != null && !objRequestBean.getToDateFilter().isEmpty()) {
				condition += " and from_date::date<=to_date('"+objRequestBean.getToDateFilter()+"','DD/MM/YYYY')";
				validtn = true;
			}
			if (!validtn) {
				condition = " group by from_date  order by from_date desc limit 10 ";
			} else {
				condition += " group by from_date  order by from_date desc ";
			}
			
			XSSFWorkbook wb = new XSSFWorkbook();
			
			XSSFSheet sheet1 = wb.createSheet("MIDDLE EAST");
			sheet1.setZoom(10, 11);

			XSSFSheet sheet2 = wb.createSheet("ASIA PACIFIC");
			sheet2.setZoom(10, 11);

			XSSFSheet sheet3 = wb.createSheet("EUROPE");
			sheet3.setZoom(10, 11);

			XSSFSheet sheet4 = wb.createSheet("AMERICA");
			sheet4.setZoom(10, 11);
			
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);
			

			XSSFCellStyle my_style2 = wb.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2.setLocked(true);
			my_style2.setFillForegroundColor(IndexedColors.GOLD.index);
			my_style2.setFillPattern(my_style2.SOLID_FOREGROUND);
			Font innerFont = wb.createFont();
			innerFont.setFontHeight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontName("Gill Sans MT");
			innerFont.setColor(IndexedColors.BLACK.index);
			innerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontHeightInPoints((short) 10);
			my_style2.setFont(innerFont);
			
			XSSFCellStyle styleHead = wb.createCellStyle();
			styleHead.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderRight(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderTop(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			styleHead.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			styleHead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			styleHead.setAlignment(styleHead.ALIGN_CENTER);
			styleHead.setLocked(true);
			styleHead.setFillForegroundColor(IndexedColors.GOLD.index);
			styleHead.setFillPattern(styleHead.SOLID_FOREGROUND);
			Font fontHead = wb.createFont();
			fontHead.setFontHeight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontName("Gill Sans MT");
			fontHead.setColor(IndexedColors.BLACK.index);
			fontHead.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontHeightInPoints((short) 10);
			styleHead.setFont(fontHead);

			Font font1 = wb.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");

			XSSFCellStyle dateCellStyle = wb.createCellStyle();

			XSSFDataFormat dataFormat = wb.createDataFormat();
			short format = dataFormat.getFormat("dd/MM/yyyy");
			dateCellStyle.setDataFormat(format);
			SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");

			CellStyle style1 = wb.createCellStyle();
			style1.setFont(font1);
			style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			style1.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			style1.setAlignment(styleHead.ALIGN_CENTER);

			//Sheet 1 - MIDDLE EAST
			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			PrintSetup ps = sheet1.getPrintSetup();
			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			int rowNumber = 3;
			// heading row

			Row row0 = sheet1.createRow((short) 0);
			Row row1 = sheet1.createRow(1);
			Row row2 = sheet1.createRow(2);
			Row row3 = sheet1.createRow(3);
			org.apache.poi.ss.usermodel.Cell cell;
			//setHeading(wb, my_style2);

			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 16));
			cell = row0.createCell((short) 0);
			cell.setCellStyle(my_style2);
			cell.setCellValue("Bunker Platts Report");
			
			cell = row1.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Date");

			cell = row1.createCell((short) 1);
			cell.setCellStyle(styleHead);
			cell.setCellValue("FUJAIRAH");

			cell = row1.createCell((short) 2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("FUJAIRAH");

			cell = row1.createCell((short) 3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("FUJAIRAH");

			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 1, (short) 4));
			cell = row1.createCell((short) 4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("FUJAIRAH");
			
			cell = row1.createCell((short) 5);
			cell.setCellStyle(styleHead);
			cell.setCellValue("KHOR FAKKAN");

			cell = row1.createCell((short) 6);
			cell.setCellStyle(styleHead);
			cell.setCellValue("KHOR FAKKAN");

			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 5, (short) 7));
			cell = row1.createCell((short) 7);
			cell.setCellStyle(styleHead);
			cell.setCellValue("KHOR FAKKAN");

			cell = row1.createCell((short) 8);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MUMBAI");

			cell = row1.createCell((short) 9);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MUMBAI");

			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 8, (short) 10));
			cell = row1.createCell((short) 10);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MUMBAI");

			cell = row1.createCell((short) 11);
			cell.setCellStyle(styleHead);
			cell.setCellValue("COLOMBO");

			cell = row1.createCell((short) 12);
			cell.setCellStyle(styleHead);
			cell.setCellValue("COLOMBO");

			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 11, (short) 13));
			cell = row1.createCell((short) 13);
			cell.setCellStyle(styleHead);
			cell.setCellValue("COLOMBO");

			cell = row1.createCell((short) 14);
			cell.setCellStyle(styleHead);
			cell.setCellValue("KUWAIT");

			cell = row1.createCell((short) 15);
			cell.setCellStyle(styleHead);
			cell.setCellValue("KUWAIT");

			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 14, (short) 16));
			cell = row1.createCell((short) 16);
			cell.setCellStyle(styleHead);
			cell.setCellValue("KUWAIT");
			
			cell = row2.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Date");

			cell = row2.createCell((short) 1);
			cell.setCellStyle(styleHead);
			cell.setCellValue("PUAXP00");

			cell = row2.createCell((short) 2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AARKH00");

			cell = row2.createCell((short) 3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MFFJD00");

			cell = row2.createCell((short) 4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AAXYP00");
			
			cell = row2.createCell((short) 5);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AARKI00");

			cell = row2.createCell((short) 6);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MFDKF00");

			cell = row2.createCell((short) 7);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MGDKF00");

			cell = row2.createCell((short) 8);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AASSI00");

			cell = row2.createCell((short) 9);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MFDMM00");

			cell = row2.createCell((short) 10);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MGDMM00");

			cell = row2.createCell((short) 11);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AARKK00");

			cell = row2.createCell((short) 12);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MFDCL00");

			cell = row2.createCell((short) 13);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MGDCL00");

			cell = row2.createCell((short) 14);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AAXCV00");

			cell = row2.createCell((short) 15);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MFDKW00");

			cell = row2.createCell((short) 16);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MGDKW00");

			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 3, 0, (short) 0));
			cell = row3.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Date");

			cell = row3.createCell((short) 1);
			cell.setCellStyle(styleHead);
			cell.setCellValue("HSFO");

			cell = row3.createCell((short) 2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MGO");

			cell = row3.createCell((short) 3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO");

			cell = row3.createCell((short) 4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("LSMGO");
			
			cell = row3.createCell((short) 5);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MGO");

			cell = row3.createCell((short) 6);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO");

			cell = row3.createCell((short) 7);
			cell.setCellStyle(styleHead);
			cell.setCellValue("LSMGO");

			cell = row3.createCell((short) 8);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MGO");

			cell = row3.createCell((short) 9);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO");

			cell = row3.createCell((short) 10);
			cell.setCellStyle(styleHead);
			cell.setCellValue("LSMGO");

			cell = row3.createCell((short) 11);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MGO");

			cell = row3.createCell((short) 12);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO");

			cell = row3.createCell((short) 13);
			cell.setCellStyle(styleHead);
			cell.setCellValue("LSMGO");

			cell = row3.createCell((short) 14);
			cell.setCellStyle(styleHead);
			cell.setCellValue("MGO");

			cell = row3.createCell((short) 15);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO");

			cell = row3.createCell((short) 16);
			cell.setCellStyle(styleHead);
			cell.setCellValue("LSMGO");

			
			List<Map<String, Object>> lbunkerVal = jdbcTemplate.queryForList(BunkerPlattsQueryUtil.GET_EXCEL_LIST_NEW_MiddleEast + condition);

				for (Map<String, Object> valuesNew : lbunkerVal) {
					rowNumber += 1;
					Row row = sheet1.createRow((short) rowNumber);


					cell = row.createCell((short) 0);
					Date dateValue = dt1.parse(valuesNew.get("date").toString());
					cell.setCellValue(dateValue);
					cell.setCellStyle(dateCellStyle);
					
					if (valuesNew.get("port").toString().contains("-")) {
						String[] portValues = valuesNew.get("port").toString().split("-");
						String[] lowSulphur = valuesNew.get("lowsulphur").toString().split("-");
						String[] mgSulphur = valuesNew.get("mgsulphur").toString().split("-");
						String[] mgoHighSulphur = valuesNew.get("mgohighsulphur").toString().split("-");
						String[] highSulphur = valuesNew.get("highsulphur").toString().split("-");
						String[] mopsSulphur = valuesNew.get("mopssulphur").toString().split("-");
						String[] bioFuel = valuesNew.get("biofuel").toString().split("-");
						String[] bioFuelUcome = valuesNew.get("biofuelUcome").toString().split("-");
						String[] bioFuelFame = valuesNew.get("biofuelFame").toString().split("-");
						
						for (int i=0; i<portValues.length; i++) {
							
							if (portValues[i].equalsIgnoreCase("AEFUJ")) {
								cell = row.createCell((short) 1);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cell = row.createCell((short) 2);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cell = row.createCell((short) 3);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cell = row.createCell((short) 4);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));								
							} else if (portValues[i].equalsIgnoreCase("AEKLF")) {
								cell = row.createCell((short) 5);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cell = row.createCell((short) 6);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cell = row.createCell((short) 7);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("INNSA")) {
								cell = row.createCell((short) 8);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cell = row.createCell((short) 9);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cell = row.createCell((short) 10);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("LKCMB")) {
								cell = row.createCell((short) 11);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cell = row.createCell((short) 12);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cell = row.createCell((short) 13);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("KWSAA")) {
								cell = row.createCell((short) 14);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cell = row.createCell((short) 15);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cell = row.createCell((short) 16);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							}
						}					
					} else {
						
						if (valuesNew.get("port").toString().equalsIgnoreCase("AEFUJ")) {
							cell = row.createCell((short) 1);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cell = row.createCell((short) 2);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgohighsulphur").toString())));

							cell = row.createCell((short) 3);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowsulphur").toString())));

							cell = row.createCell((short) 4);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));	
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("AEKLF")) {
							cell = row.createCell((short) 5);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgohighsulphur").toString())));

							cell = row.createCell((short) 6);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowsulphur").toString())));

							cell = row.createCell((short) 7);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("INNSA")) {
							cell = row.createCell((short) 8);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgohighsulphur").toString())));

							cell = row.createCell((short) 9);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowsulphur").toString())));

							cell = row.createCell((short) 10);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("LKCMB")) {
							cell = row.createCell((short) 11);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgohighsulphur").toString())));

							cell = row.createCell((short) 12);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowsulphur").toString())));

							cell = row.createCell((short) 13);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("KWSAA")) {
							cell = row.createCell((short) 14);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgohighsulphur").toString())));

							cell = row.createCell((short) 15);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowsulphur").toString())));

							cell = row.createCell((short) 16);
							cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						}
					}
				}
			for (int i = 0; i < 16; i++) {
					sheet1.autoSizeColumn(i);
			}
			sheet1.setColumnWidth(0, 20*400);
			sheet1.setZoom(10, 11);
			

			//Sheet 2 - ASIA PACIFIC	
			sheet2.setFitToPage(true);
			sheet2.setMargin((short) 0, 0.20);
			sheet2.setMargin((short) 1, 0.20);
			sheet2.setMargin((short) 2, 0.20);
			sheet2.setMargin((short) 3, 0.20);
			PrintSetup ps2 = sheet2.getPrintSetup();
			ps2.setFitHeight((short) 1);
			ps2.setFitWidth((short) 1);
			ps2.setFooterMargin(0);
			ps2.setLandscape(true);
			ps2.setLeftToRight(true);
			ps2.setScale((short) 100);
			ps2.setPaperSize((short) 9);
			ps2.setHeaderMargin(0);
			int rowNumberS2 = 3;
			// heading row

			Row rowS2_0 = sheet2.createRow((short) 0);
			Row rowS2_1 = sheet2.createRow(1);
			Row rowS2_2 = sheet2.createRow(2);
			Row rowS2_3 = sheet2.createRow(3);
			org.apache.poi.ss.usermodel.Cell cellS2;
			//setHeading(wb, my_style2);

			sheet2.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 35));
			cellS2 = rowS2_0.createCell((short) 0);
			cellS2.setCellStyle(my_style2);
			cellS2.setCellValue("Bunker Platts Report");
			
			cellS2 = rowS2_1.createCell((short) 0);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("Date");

			cellS2 = rowS2_1.createCell((short) 1);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SINGAPORE");

			cellS2 = rowS2_1.createCell((short) 2);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SINGAPORE");

			cellS2 = rowS2_1.createCell((short) 3);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SINGAPORE");

			cellS2 = rowS2_1.createCell((short) 4);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SINGAPORE");
		
			cellS2 = rowS2_1.createCell((short) 5);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SINGAPORE");

			sheet2.addMergedRegion(new CellRangeAddress(1, (short) 1, 1, (short) 6));			
			cellS2 = rowS2_1.createCell((short) 6);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SINGAPORE");

			cellS2 = rowS2_1.createCell((short) 7);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SOUTH KOREA");

			cellS2 = rowS2_1.createCell((short) 8);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SOUTH KOREA");

			cellS2 = rowS2_1.createCell((short) 9);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SOUTH KOREA");

			sheet2.addMergedRegion(new CellRangeAddress(1, (short) 1, 7, (short) 10));
			cellS2 = rowS2_1.createCell((short) 10);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SOUTH KOREA");

			cellS2 = rowS2_1.createCell((short) 11);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SOUTH KOREA (WEST)");

			cellS2 = rowS2_1.createCell((short) 12);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SHANGHAI");

			cellS2 = rowS2_1.createCell((short) 13);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SHANGHAI");

			cellS2 = rowS2_1.createCell((short) 14);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SHANGHAI");

			sheet2.addMergedRegion(new CellRangeAddress(1, (short) 1, 12, (short) 15));
			cellS2 = rowS2_1.createCell((short) 15);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SHANGHAI");

			cellS2 = rowS2_1.createCell((short) 16);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("HONG KONG");

			cellS2 = rowS2_1.createCell((short) 17);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("HONG KONG");

			sheet2.addMergedRegion(new CellRangeAddress(1, (short) 1, 16, (short) 18));
			cellS2 = rowS2_1.createCell((short) 18);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("HONG KONG");

			cellS2 = rowS2_1.createCell((short) 19);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("JAPAN");

			cellS2 = rowS2_1.createCell((short) 20);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("JAPAN");

			sheet2.addMergedRegion(new CellRangeAddress(1, (short) 1, 19, (short) 21));
			cellS2 = rowS2_1.createCell((short) 21);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("JAPAN");

			cellS2 = rowS2_1.createCell((short) 22);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("WEST JAPAN");

			cellS2 = rowS2_1.createCell((short) 23);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("WEST JAPAN");

			sheet2.addMergedRegion(new CellRangeAddress(1, (short) 1, 22, (short) 24));
			cellS2 = rowS2_1.createCell((short) 24);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("WEST JAPAN");

			cellS2 = rowS2_1.createCell((short) 25);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("BUSAN");

			sheet2.addMergedRegion(new CellRangeAddress(1, (short) 1, 25, (short) 26));
			cellS2 = rowS2_1.createCell((short) 26);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("BUSAN");

			cellS2 = rowS2_1.createCell((short) 27);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("ZHOUSHAN");

			cellS2 = rowS2_1.createCell((short) 28);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("ZHOUSHAN");

			sheet2.addMergedRegion(new CellRangeAddress(1, (short) 1, 27, (short) 29));
			cellS2 = rowS2_1.createCell((short) 29);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("ZHOUSHAN");

			cellS2 = rowS2_1.createCell((short) 30);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MELBOURNE");

			cellS2 = rowS2_1.createCell((short) 31);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MELBOURNE");

			sheet2.addMergedRegion(new CellRangeAddress(1, (short) 1, 30, (short) 32));
			cellS2 = rowS2_1.createCell((short) 32);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MELBOURNE");

			cellS2 = rowS2_1.createCell((short) 33);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SYDNEY");

			cellS2 = rowS2_1.createCell((short) 34);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SYDNEY");

			sheet2.addMergedRegion(new CellRangeAddress(1, (short) 1, 33, (short) 35));
			cellS2 = rowS2_1.createCell((short) 35);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("SYDNEY");
			
			cellS2 = rowS2_2.createCell((short) 0);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("Date");

			cellS2 = rowS2_2.createCell((short) 1);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("PUAFT00");

			cellS2 = rowS2_2.createCell((short) 2);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AALMZ00");

			cellS2 = rowS2_2.createCell((short) 3);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AMFSA00");

			cellS2 = rowS2_2.createCell((short) 4);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("ABUNA00");
			
			cellS2 = rowS2_2.createCell((short) 5);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MFSPD00");

			cellS2 = rowS2_2.createCell((short) 6);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AAXYO00");

			cellS2 = rowS2_2.createCell((short) 7);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("PUAFR00");

			cellS2 = rowS2_2.createCell((short) 8);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AAVBN00");

			cellS2 = rowS2_2.createCell((short) 9);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MFSKD00");

			cellS2 = rowS2_2.createCell((short) 10);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AAXYS00");

			cellS2 = rowS2_2.createCell((short) 11);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("WKMFA00");

			cellS2 = rowS2_2.createCell((short) 12);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AARKD00");

			cellS2 = rowS2_2.createCell((short) 13);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AARKE00");

			cellS2 = rowS2_2.createCell((short) 14);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MFSHD00");

			cellS2 = rowS2_2.createCell((short) 15);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AAXYR00");

			cellS2 = rowS2_2.createCell((short) 16);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("PUAER00");

			cellS2 = rowS2_2.createCell((short) 17);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MFHKD00");

			cellS2 = rowS2_2.createCell((short) 18);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AAXYQ00");

			cellS2 = rowS2_2.createCell((short) 19);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("PUAEV00");

			cellS2 = rowS2_2.createCell((short) 20);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("POACI00");

			cellS2 = rowS2_2.createCell((short) 21);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MFJPD00");

			cellS2 = rowS2_2.createCell((short) 22);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AARJZ00");

			cellS2 = rowS2_2.createCell((short) 23);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AARKA00");

			cellS2 = rowS2_2.createCell((short) 24);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("BAMFB00");

			cellS2 = rowS2_2.createCell((short) 25);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("PUAGQ00");

			cellS2 = rowS2_2.createCell((short) 26);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AARKJ00");

			cellS2 = rowS2_2.createCell((short) 27);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("BFDZA00");

			cellS2 = rowS2_2.createCell((short) 28);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MFZSD00");

			cellS2 = rowS2_2.createCell((short) 29);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MGZSD00");

			cellS2 = rowS2_2.createCell((short) 30);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AARKG00");

			cellS2 = rowS2_2.createCell((short) 31);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MFDMB00");

			cellS2 = rowS2_2.createCell((short) 32);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MGDMB00");

			cellS2 = rowS2_2.createCell((short) 33);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("AARKF00");

			cellS2 = rowS2_2.createCell((short) 34);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MFDSY00");

			cellS2 = rowS2_2.createCell((short) 35);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MGDSY00");

			sheet2.addMergedRegion(new CellRangeAddress(1, (short) 3, 0, (short) 0));
			cellS2 = rowS2_3.createCell((short) 0);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("Date");

			cellS2 = rowS2_3.createCell((short) 1);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("HSFO");

			cellS2 = rowS2_3.createCell((short) 2);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MGO");

			cellS2 = rowS2_3.createCell((short) 3);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MOPS 0.5");

			cellS2 = rowS2_3.createCell((short) 4);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("BIO FUEL");
			
			cellS2 = rowS2_3.createCell((short) 5);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("VLSFO");

			cellS2 = rowS2_3.createCell((short) 6);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("LSMGO");

			cellS2 = rowS2_3.createCell((short) 7);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("HSFO");

			cellS2 = rowS2_3.createCell((short) 8);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MGO");

			cellS2 = rowS2_3.createCell((short) 9);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("VLSFO");

			cellS2 = rowS2_3.createCell((short) 10);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("LSMGO");

			cellS2 = rowS2_3.createCell((short) 11);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("VLSFO");

			cellS2 = rowS2_3.createCell((short) 12);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("HSFO");

			cellS2 = rowS2_3.createCell((short) 13);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MGO");

			cellS2 = rowS2_3.createCell((short) 14);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("VLSFO");

			cellS2 = rowS2_3.createCell((short) 15);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("LSMGO");

			cellS2 = rowS2_3.createCell((short) 16);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("HSFO");

			cellS2 = rowS2_3.createCell((short) 17);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("VLSFO");

			cellS2 = rowS2_3.createCell((short) 18);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("LSMGO");

			cellS2 = rowS2_3.createCell((short) 19);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("HSFO");

			cellS2 = rowS2_3.createCell((short) 20);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MGO");

			cellS2 = rowS2_3.createCell((short) 21);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("VLSFO");

			cellS2 = rowS2_3.createCell((short) 22);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("HSFO");

			cellS2 = rowS2_3.createCell((short) 23);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MGO");

			cellS2 = rowS2_3.createCell((short) 24);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("VLSFO");

			cellS2 = rowS2_3.createCell((short) 25);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("HSFO");

			cellS2 = rowS2_3.createCell((short) 26);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MGO");

			cellS2 = rowS2_3.createCell((short) 27);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("HSFO");

			cellS2 = rowS2_3.createCell((short) 28);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("VLSFO");

			cellS2 = rowS2_3.createCell((short) 29);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("LSMGO");

			cellS2 = rowS2_3.createCell((short) 30);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MGO");

			cellS2 = rowS2_3.createCell((short) 31);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("VLSFO");

			cellS2 = rowS2_3.createCell((short) 32);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("LSMGO");

			cellS2 = rowS2_3.createCell((short) 33);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("MGO");

			cellS2 = rowS2_3.createCell((short) 34);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("VLSFO");

			cellS2 = rowS2_3.createCell((short) 35);
			cellS2.setCellStyle(styleHead);
			cellS2.setCellValue("LSMGO");

			
			List<Map<String, Object>> asiaPacificDate = jdbcTemplate.queryForList(BunkerPlattsQueryUtil.GET_EXCEL_LIST_NEW_AsiaPacific + condition);

				for (Map<String, Object> valuesNew : asiaPacificDate) {
					rowNumberS2 += 1;
					Row rowS2 = sheet2.createRow((short) rowNumberS2);


					cellS2 = rowS2.createCell((short) 0);
					Date dateValue = dt1.parse(valuesNew.get("date").toString());
					cellS2.setCellValue(dateValue);
					cellS2.setCellStyle(dateCellStyle);
					
					if (valuesNew.get("port").toString().contains("-")) {
						String[] portValues = valuesNew.get("port").toString().split("-");
						String[] lowSulphur = valuesNew.get("lowsulphur").toString().split("-");
						String[] mgSulphur = valuesNew.get("mgsulphur").toString().split("-");
						String[] mgoHighSulphur = valuesNew.get("mgohighsulphur").toString().split("-");
						String[] highSulphur = valuesNew.get("highsulphur").toString().split("-");
						String[] mopsSulphur = valuesNew.get("mopssulphur").toString().split("-");
						String[] bioFuel = valuesNew.get("biofuel").toString().split("-");
						String[] bioFuelUcome = valuesNew.get("biofuelUcome").toString().split("-");
						String[] bioFuelFame = valuesNew.get("biofuelFame").toString().split("-");
						
						for (int i=0; i<portValues.length; i++) {
							
							if (portValues[i].equalsIgnoreCase("SGSIN")) {
								cellS2 = rowS2.createCell((short) 1);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 2);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 3);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 4);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(bioFuel[i].toString())));		

								cellS2 = rowS2.createCell((short) 5);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));		

								cellS2 = rowS2.createCell((short) 6);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));								
							} else if (portValues[i].equalsIgnoreCase("KRKAN")) {
								cellS2 = rowS2.createCell((short) 7);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 8);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 9);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));	

								cellS2 = rowS2.createCell((short) 10);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("KRINC")) {
								cellS2 = rowS2.createCell((short) 11);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("CNSHA")) {
								cellS2 = rowS2.createCell((short) 12);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 13);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 14);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));	

								cellS2 = rowS2.createCell((short) 15);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("HKHKG")) {
								cellS2 = rowS2.createCell((short) 16);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 17);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 18);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("OSAKA")) {
								cellS2 = rowS2.createCell((short) 19);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 20);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 21);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("JPFKY")) {
								cellS2 = rowS2.createCell((short) 22);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 23);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 24);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("KRPUS")) {
								cellS2 = rowS2.createCell((short) 25);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 26);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("CNZOS")) {
								cellS2 = rowS2.createCell((short) 27);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 28);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 29);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("AUMEL")) {
								cellS2 = rowS2.createCell((short) 30);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 31);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 32);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("AUSYD")) {
								cellS2 = rowS2.createCell((short) 33);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 34);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS2 = rowS2.createCell((short) 35);
								cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							}
						}					
					} else {						
						if (valuesNew.get("port").toString().equalsIgnoreCase("SGSIN")) {
							cellS2 = rowS2.createCell((short) 1);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS2 = rowS2.createCell((short) 2);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgohighsulphur").toString())));

							cellS2 = rowS2.createCell((short) 3);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mopsSulphur").toString())));

							cellS2 = rowS2.createCell((short) 4);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("bioFuel").toString())));	

							cellS2 = rowS2.createCell((short) 5);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS2 = rowS2.createCell((short) 6);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));	
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("KRKAN")) {
							cellS2 = rowS2.createCell((short) 7);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highSulphur").toString())));

							cellS2 = rowS2.createCell((short) 8);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgoHighSulphur").toString())));

							cellS2 = rowS2.createCell((short) 9);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));

							cellS2 = rowS2.createCell((short) 10);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("KRINC")) {
							cellS2 = rowS2.createCell((short) 11);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowsulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("CNSHA")) {
							cellS2 = rowS2.createCell((short) 12);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highSulphur").toString())));

							cellS2 = rowS2.createCell((short) 13);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgoHighSulphur").toString())));

							cellS2 = rowS2.createCell((short) 14);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));

							cellS2 = rowS2.createCell((short) 15);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("HKHKG")) {
							cellS2 = rowS2.createCell((short) 16);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highSulphur").toString())));

							cellS2 = rowS2.createCell((short) 17);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgoHighSulphur").toString())));

							cellS2 = rowS2.createCell((short) 18);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("OSAKA")) {
							cellS2 = rowS2.createCell((short) 19);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highSulphur").toString())));

							cellS2 = rowS2.createCell((short) 20);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgoHighSulphur").toString())));

							cellS2 = rowS2.createCell((short) 21);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("JPFKY")) {
							cellS2 = rowS2.createCell((short) 22);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highSulphur").toString())));

							cellS2 = rowS2.createCell((short) 23);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgoHighSulphur").toString())));

							cellS2 = rowS2.createCell((short) 24);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("KRPUS")) {
							cellS2 = rowS2.createCell((short) 25);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highSulphur").toString())));

							cellS2 = rowS2.createCell((short) 26);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgoHighSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("CNZOS")) {
							cellS2 = rowS2.createCell((short) 27);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highSulphur").toString())));

							cellS2 = rowS2.createCell((short) 28);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));

							cellS2 = rowS2.createCell((short) 29);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("AUMEL")) {
							cellS2 = rowS2.createCell((short) 30);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgoHighSulphur").toString())));

							cellS2 = rowS2.createCell((short) 31);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));

							cellS2 = rowS2.createCell((short) 32);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("AUSYD")) {
							cellS2 = rowS2.createCell((short) 33);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgoHighSulphur").toString())));

							cellS2 = rowS2.createCell((short) 34);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));

							cellS2 = rowS2.createCell((short) 35);
							cellS2.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						}
					}
				}
			for (int i = 0; i < 35; i++) {
				sheet2.autoSizeColumn(i);
			}
			sheet2.setColumnWidth(0, 20*400);
			sheet2.setZoom(10, 11);

			//Sheet 3 - Europe	
			sheet3.setFitToPage(true);
			sheet3.setMargin((short) 0, 0.20);
			sheet3.setMargin((short) 1, 0.20);
			sheet3.setMargin((short) 2, 0.20);
			sheet3.setMargin((short) 3, 0.20);
			PrintSetup ps3 = sheet3.getPrintSetup();
			ps3.setFitHeight((short) 1);
			ps3.setFitWidth((short) 1);
			ps3.setFooterMargin(0);
			ps3.setLandscape(true);
			ps3.setLeftToRight(true);
			ps3.setScale((short) 100);
			ps3.setPaperSize((short) 9);
			ps3.setHeaderMargin(0);
			int rowNumberS3 = 3;
			// heading row

			Row rowS3_0 = sheet3.createRow((short) 0);
			Row rowS3_1 = sheet3.createRow(1);
			Row rowS3_2 = sheet3.createRow(2);
			Row rowS3_3 = sheet3.createRow(3);
			org.apache.poi.ss.usermodel.Cell cellS3;
			//setHeading(wb, my_style2);

			sheet3.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 42));
			cellS3 = rowS3_0.createCell((short) 0);
			cellS3.setCellStyle(my_style2);
			cellS3.setCellValue("Bunker Platts Report");
			
			cellS3 = rowS3_1.createCell((short) 0);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("Date");

			cellS3 = rowS3_1.createCell((short) 1);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ALGECIRAS");
	
			cellS3 = rowS3_1.createCell((short) 2);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ALGECIRAS");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 1, (short) 3));
			cellS3 = rowS3_1.createCell((short) 3);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ALGECIRAS");

			cellS3 = rowS3_1.createCell((short) 4);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("GIBRALTAR");
		
			cellS3 = rowS3_1.createCell((short) 5);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("GIBRALTAR");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 4, (short) 6));			
			cellS3 = rowS3_1.createCell((short) 6);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("GIBRALTAR");

			cellS3 = rowS3_1.createCell((short) 7);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ANTWERP");

			cellS3 = rowS3_1.createCell((short) 8);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ANTWERP");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 7, (short) 9));
			cellS3 = rowS3_1.createCell((short) 9);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ANTWERP");

			cellS3 = rowS3_1.createCell((short) 10);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("DUNKIRK");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 10, (short) 11));
			cellS3 = rowS3_1.createCell((short) 11);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("DUNKIRK");

			cellS3 = rowS3_1.createCell((short) 12);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("DURBAN");

			cellS3 = rowS3_1.createCell((short) 13);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("DURBAN");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 12, (short) 14));
			cellS3 = rowS3_1.createCell((short) 14);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("DURBAN");

			cellS3 = rowS3_1.createCell((short) 15);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("GOTHENBURG");

			cellS3 = rowS3_1.createCell((short) 16);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("GOTHENBURG");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 15, (short) 17));
			cellS3 = rowS3_1.createCell((short) 17);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("GOTHENBURG");

			cellS3 = rowS3_1.createCell((short) 18);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("GDANSK");

			cellS3 = rowS3_1.createCell((short) 19);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HAMBURG");

			cellS3 = rowS3_1.createCell((short) 20);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HAMBURG");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 19, (short) 21));
			cellS3 = rowS3_1.createCell((short) 21);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HAMBURG");

			cellS3 = rowS3_1.createCell((short) 22);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ISTANBUL");

			cellS3 = rowS3_1.createCell((short) 23);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ISTANBUL");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 22, (short) 24));
			cellS3 = rowS3_1.createCell((short) 24);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ISTANBUL");

			cellS3 = rowS3_1.createCell((short) 25);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LAS PALMAS");

			cellS3 = rowS3_1.createCell((short) 26);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LISBON");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 26, (short) 27));
			cellS3 = rowS3_1.createCell((short) 27);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LISBON");

			cellS3 = rowS3_1.createCell((short) 28);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LOME");

			cellS3 = rowS3_1.createCell((short) 29);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LOME");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 28, (short) 30));
			cellS3 = rowS3_1.createCell((short) 30);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LOME");

			cellS3 = rowS3_1.createCell((short) 31);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MALTA");

			cellS3 = rowS3_1.createCell((short) 32);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MALTA");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 31, (short) 33));
			cellS3 = rowS3_1.createCell((short) 33);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MALTA");

			cellS3 = rowS3_1.createCell((short) 34);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PIRAEUS");

			cellS3 = rowS3_1.createCell((short) 35);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PIRAEUS");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 34, (short) 36));		
			cellS3 = rowS3_1.createCell((short) 36);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PIRAEUS");
			
			cellS3 = rowS3_1.createCell((short) 37);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ROTTERDAM");

			cellS3 = rowS3_1.createCell((short) 38);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ROTTERDAM");

			cellS3 = rowS3_1.createCell((short) 39);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ROTTERDAM");
		
			cellS3 = rowS3_1.createCell((short) 40);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ROTTERDAM");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 37, (short) 41));		
			cellS3 = rowS3_1.createCell((short) 41);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ROTTERDAM");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 1, 42, (short) 42));		
			cellS3 = rowS3_1.createCell((short) 42);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("FOB MED CARGO");
			
			cellS3 = rowS3_2.createCell((short) 0);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("Date");

			cellS3 = rowS3_2.createCell((short) 1);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PUAFA00");

			cellS3 = rowS3_2.createCell((short) 2);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MFAGD00");

			cellS3 = rowS3_2.createCell((short) 3);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("AARSH00");

			cellS3 = rowS3_2.createCell((short) 4);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("AAKAB00");
			
			cellS3 = rowS3_2.createCell((short) 5);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MFGBD00");

			cellS3 = rowS3_2.createCell((short) 6);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("AARSU00");

			cellS3 = rowS3_2.createCell((short) 7);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PUAFR00");

			cellS3 = rowS3_2.createCell((short) 8);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MFDAN00");

			cellS3 = rowS3_2.createCell((short) 9);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("AARSI00");

			cellS3 = rowS3_2.createCell((short) 10);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PUAEL00");

			cellS3 = rowS3_2.createCell((short) 11);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("POABT00");

			cellS3 = rowS3_2.createCell((short) 12);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PUAGX00");

			cellS3 = rowS3_2.createCell((short) 13);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MFDBD00");

			cellS3 = rowS3_2.createCell((short) 14);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PUAGY00");

			cellS3 = rowS3_2.createCell((short) 15);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("AAVVX00");

			cellS3 = rowS3_2.createCell((short) 16);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MFDGT00");

			cellS3 = rowS3_2.createCell((short) 17);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("AAVWC00");

			cellS3 = rowS3_2.createCell((short) 18);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("AARSP00");

			cellS3 = rowS3_2.createCell((short) 19);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PUAEQ00");

			cellS3 = rowS3_2.createCell((short) 20);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MFDHB00");

			cellS3 = rowS3_2.createCell((short) 21);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("AARSZ00");

			cellS3 = rowS3_2.createCell((short) 22);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PUAET00");

			cellS3 = rowS3_2.createCell((short) 23);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MFDIS00");

			cellS3 = rowS3_2.createCell((short) 24);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("POACF00");

			cellS3 = rowS3_2.createCell((short) 25);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MFDLP00");

			cellS3 = rowS3_2.createCell((short) 26);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MFLIS00");

			cellS3 = rowS3_2.createCell((short) 27);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MGLBO00");

			cellS3 = rowS3_2.createCell((short) 28);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("AAYJJ00");

			cellS3 = rowS3_2.createCell((short) 29);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MFLOM00");

			cellS3 = rowS3_2.createCell((short) 30);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("AAYJL00");

			cellS3 = rowS3_2.createCell((short) 31);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PUBFH00");

			cellS3 = rowS3_2.createCell((short) 32);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MFMLD00");

			cellS3 = rowS3_2.createCell((short) 33);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PBADH00");

			cellS3 = rowS3_2.createCell((short) 34);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PUAFL00");

			cellS3 = rowS3_2.createCell((short) 35);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MFPRD00");

			cellS3 = rowS3_2.createCell((short) 36);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("POADG00");

			cellS3 = rowS3_2.createCell((short) 37);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("PUAFN00");

			cellS3 = rowS3_2.createCell((short) 38);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("MFRDD00");

			cellS3 = rowS3_2.createCell((short) 39);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("AARTG00");

			cellS3 = rowS3_2.createCell((short) 40);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ABKRA00");

			cellS3 = rowS3_2.createCell((short) 41);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("ABKRB00");

			cellS3 = rowS3_2.createCell((short) 42);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("AAVJI00");

			sheet3.addMergedRegion(new CellRangeAddress(1, (short) 3, 0, (short) 0));
			cellS3 = rowS3_3.createCell((short) 0);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("Date");

			cellS3 = rowS3_3.createCell((short) 1);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HSFO");

			cellS3 = rowS3_3.createCell((short) 2);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("VLSFO");

			cellS3 = rowS3_3.createCell((short) 3);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 4);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HSFO");
			
			cellS3 = rowS3_3.createCell((short) 5);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("VLSFO");

			cellS3 = rowS3_3.createCell((short) 6);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 7);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HSFO");

			cellS3 = rowS3_3.createCell((short) 8);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("VLSFO");

			cellS3 = rowS3_3.createCell((short) 9);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 10);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HSFO");

			cellS3 = rowS3_3.createCell((short) 11);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 12);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HSFO");

			cellS3 = rowS3_3.createCell((short) 13);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("VLSFO");

			cellS3 = rowS3_3.createCell((short) 14);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 15);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HSFO");

			cellS3 = rowS3_3.createCell((short) 16);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("VLSFO");

			cellS3 = rowS3_3.createCell((short) 17);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 18);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 19);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HSFO");

			cellS3 = rowS3_3.createCell((short) 20);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("VLSFO");

			cellS3 = rowS3_3.createCell((short) 21);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 22);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HSFO");

			cellS3 = rowS3_3.createCell((short) 23);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("VLSFO");

			cellS3 = rowS3_3.createCell((short) 24);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 25);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("VLSFO");

			cellS3 = rowS3_3.createCell((short) 26);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("VLSFO");

			cellS3 = rowS3_3.createCell((short) 27);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 28);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HSFO");

			cellS3 = rowS3_3.createCell((short) 29);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("VLSFO");

			cellS3 = rowS3_3.createCell((short) 30);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 31);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HSFO");

			cellS3 = rowS3_3.createCell((short) 32);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("VLSFO");

			cellS3 = rowS3_3.createCell((short) 33);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 34);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HSFO");

			cellS3 = rowS3_3.createCell((short) 35);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("VLSFO");

			cellS3 = rowS3_3.createCell((short) 36);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 37);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("HSFO");

			cellS3 = rowS3_3.createCell((short) 38);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("VLSFO");

			cellS3 = rowS3_3.createCell((short) 39);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			cellS3 = rowS3_3.createCell((short) 40);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("BIO FUEL UCOME");

			cellS3 = rowS3_3.createCell((short) 41);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("BIO FUEL FAME");

			cellS3 = rowS3_3.createCell((short) 42);
			cellS3.setCellStyle(styleHead);
			cellS3.setCellValue("LSMGO");

			
			List<Map<String, Object>> europeDate = jdbcTemplate.queryForList(BunkerPlattsQueryUtil.GET_EXCEL_LIST_NEW_Europe + condition);

				for (Map<String, Object> valuesNew : europeDate) {
					rowNumberS3 += 1;
					Row rowS3 = sheet3.createRow((short) rowNumberS3);


					cellS3 = rowS3.createCell((short) 0);
					Date dateValue = dt1.parse(valuesNew.get("date").toString());
					cellS3.setCellValue(dateValue);
					cellS3.setCellStyle(dateCellStyle);
					
					if (valuesNew.get("port").toString().contains("-")) {
						String[] portValues = valuesNew.get("port").toString().split("-");
						String[] lowSulphur = valuesNew.get("lowsulphur").toString().split("-");
						String[] mgSulphur = valuesNew.get("mgsulphur").toString().split("-");
						String[] mgoHighSulphur = valuesNew.get("mgohighsulphur").toString().split("-");
						String[] highSulphur = valuesNew.get("highsulphur").toString().split("-");
						String[] mopsSulphur = valuesNew.get("mopssulphur").toString().split("-");
						String[] bioFuel = valuesNew.get("biofuel").toString().split("-");
						String[] bioFuelUcome = valuesNew.get("biofuelUcome").toString().split("-");
						String[] bioFuelFame = valuesNew.get("biofuelFame").toString().split("-");
						
						for (int i=0; i<portValues.length; i++) {
							
							if (portValues[i].equalsIgnoreCase("ESALG")) {
								cellS3 = rowS3.createCell((short) 1);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));	

								cellS3 = rowS3.createCell((short) 2);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 3);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));								
							} else if (portValues[i].equalsIgnoreCase("GIGIB")) {
								cellS3 = rowS3.createCell((short) 4);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));	

								cellS3 = rowS3.createCell((short) 5);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 6);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("BEANR")) {
								cellS3 = rowS3.createCell((short) 7);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));	

								cellS3 = rowS3.createCell((short) 8);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 9);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("FRIRK")) {
								cellS3 = rowS3.createCell((short) 10);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));	

								cellS3 = rowS3.createCell((short) 11);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("ZADUR")) {
								cellS3 = rowS3.createCell((short) 12);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));	

								cellS3 = rowS3.createCell((short) 13);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 14);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));		
							} else if (portValues[i].equalsIgnoreCase("SEGOT")) {
								cellS3 = rowS3.createCell((short) 15);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));	

								cellS3 = rowS3.createCell((short) 16);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 17);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));		
							} else if (portValues[i].equalsIgnoreCase("PLGDN")) {
								cellS3 = rowS3.createCell((short) 18);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));		
							} else if (portValues[i].equalsIgnoreCase("DEHAM")) {
								cellS3 = rowS3.createCell((short) 19);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));	

								cellS3 = rowS3.createCell((short) 20);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 21);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("TRIST")) {
								cellS3 = rowS3.createCell((short) 22);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));	

								cellS3 = rowS3.createCell((short) 23);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 24);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("ESLPA")) {
								cellS3 = rowS3.createCell((short) 25);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("PTLIS")) {
								cellS3 = rowS3.createCell((short) 26);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 27);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("TGLFW")) {
								cellS3 = rowS3.createCell((short) 28);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 29);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 30);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("MTMAR")) {
								cellS3 = rowS3.createCell((short) 31);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 32);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 33);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("GRPIR")) {
								cellS3 = rowS3.createCell((short) 34);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 35);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 36);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("NLRTM")) {
								cellS3 = rowS3.createCell((short) 37);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 38);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 39);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));

								cellS3 = rowS3.createCell((short) 40);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelUcome[i].toString())));

								cellS3 = rowS3.createCell((short) 41);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(bioFuelFame[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("FOBMED")) {
								cellS3 = rowS3.createCell((short) 42);
								cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							}
						}					
					} else {						
						if (valuesNew.get("port").toString().equalsIgnoreCase("ESALG")) {
							cellS3 = rowS3.createCell((short) 1);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS3 = rowS3.createCell((short) 2);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS3 = rowS3.createCell((short) 3);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));	
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("GIGIB")) {
							cellS3 = rowS3.createCell((short) 4);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS3 = rowS3.createCell((short) 5);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS3 = rowS3.createCell((short) 6);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("BEANR")) {
							cellS3 = rowS3.createCell((short) 7);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS3 = rowS3.createCell((short) 8);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS3 = rowS3.createCell((short) 9);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("FRIRK")) {
							cellS3 = rowS3.createCell((short) 10);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS3 = rowS3.createCell((short) 11);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("ZADUR")) {
							cellS3 = rowS3.createCell((short) 12);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS3 = rowS3.createCell((short) 13);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS3 = rowS3.createCell((short) 14);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("SEGOT")) {
							cellS3 = rowS3.createCell((short) 15);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS3 = rowS3.createCell((short) 16);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS3 = rowS3.createCell((short) 17);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("PLGDN")) {
							cellS3 = rowS3.createCell((short) 18);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("DEHAM")) {
							cellS3 = rowS3.createCell((short) 19);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS3 = rowS3.createCell((short) 20);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS3 = rowS3.createCell((short) 21);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("TRIST")) {
							cellS3 = rowS3.createCell((short) 22);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS3 = rowS3.createCell((short) 23);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS3 = rowS3.createCell((short) 24);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("ESLPA")) {
							cellS3 = rowS3.createCell((short) 25);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("PTLIS")) {
							cellS3 = rowS3.createCell((short) 26);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS3 = rowS3.createCell((short) 27);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("TGLFW")) {
							cellS3 = rowS3.createCell((short) 28);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS3 = rowS3.createCell((short) 29);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));

							cellS3 = rowS3.createCell((short) 30);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("MTMAR")) {
							cellS3 = rowS3.createCell((short) 31);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS3 = rowS3.createCell((short) 32);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS3 = rowS3.createCell((short) 33);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("GRPIR")) {
							cellS3 = rowS3.createCell((short) 34);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS3 = rowS3.createCell((short) 35);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS3 = rowS3.createCell((short) 36);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("NLRTM")) {
							cellS3 = rowS3.createCell((short) 37);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS3 = rowS3.createCell((short) 38);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS3 = rowS3.createCell((short) 39);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));	

							cellS3 = rowS3.createCell((short) 40);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("biofuelUcome").toString())));	

							cellS3 = rowS3.createCell((short) 41);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("biofuelFame").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("FOBMED")) {
							cellS3 = rowS3.createCell((short) 42);
							cellS3.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						}
					}
				}
			for (int i = 0; i < 42; i++) {
				sheet3.autoSizeColumn(i);
			}
			sheet3.setColumnWidth(0, 20*400);
			sheet3.setZoom(10, 11);

			//Sheet 4 - America	
			sheet4.setFitToPage(true);
			sheet4.setMargin((short) 0, 0.20);
			sheet4.setMargin((short) 1, 0.20);
			sheet4.setMargin((short) 2, 0.20);
			sheet4.setMargin((short) 3, 0.20);
			PrintSetup ps4 = sheet4.getPrintSetup();
			ps4.setFitHeight((short) 1);
			ps4.setFitWidth((short) 1);
			ps4.setFooterMargin(0);
			ps4.setLandscape(true);
			ps4.setLeftToRight(true);
			ps4.setScale((short) 100);
			ps4.setPaperSize((short) 9);
			ps4.setHeaderMargin(0);
			int rowNumberS4 = 3;
			// heading row

			Row rowS4_0 = sheet4.createRow((short) 0);
			Row rowS4_1 = sheet4.createRow(1);
			Row rowS4_2 = sheet4.createRow(2);
			Row rowS4_3 = sheet4.createRow(3);
			org.apache.poi.ss.usermodel.Cell cellS4;
			//setHeading(wb, my_style2);

			sheet4.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 45));
			cellS4 = rowS4_0.createCell((short) 0);
			cellS4.setCellStyle(my_style2);
			cellS4.setCellValue("Bunker Platts Report");
			
			cellS4 = rowS4_1.createCell((short) 0);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("Date");

			cellS4 = rowS4_1.createCell((short) 1);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LOS ANGELES");
	
			cellS4 = rowS4_1.createCell((short) 2);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LOS ANGELES");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 1, (short) 3));
			cellS4 = rowS4_1.createCell((short) 3);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LOS ANGELES");

			cellS4 = rowS4_1.createCell((short) 4);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("SAN FRANCISCO");
		
			cellS4 = rowS4_1.createCell((short) 5);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("SAN FRANCISCO");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 4, (short) 6));			
			cellS4 = rowS4_1.createCell((short) 6);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("SAN FRANCISCO");

			cellS4 = rowS4_1.createCell((short) 7);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("NEW YORK");

			cellS4 = rowS4_1.createCell((short) 8);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("NEW YORK");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 7, (short) 9));
			cellS4 = rowS4_1.createCell((short) 9);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("NEW YORK");

			cellS4 = rowS4_1.createCell((short) 10);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("BUENOS AIRES");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 10, (short) 11));
			cellS4 = rowS4_1.createCell((short) 11);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("BUENOS AIRES");

			cellS4 = rowS4_1.createCell((short) 12);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("CALLAO");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 12, (short) 13));
			cellS4 = rowS4_1.createCell((short) 13);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("CALLAO");

			cellS4 = rowS4_1.createCell((short) 14);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("CARTAGENA");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 14, (short) 15));
			cellS4 = rowS4_1.createCell((short) 15);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("CARTAGENA");

			cellS4 = rowS4_1.createCell((short) 16);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("CHARLESTON");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 16, (short) 17));
			cellS4 = rowS4_1.createCell((short) 17);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("CHARLESTON");

			cellS4 = rowS4_1.createCell((short) 18);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("GUAYAQUIL");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 18, (short) 19));
			cellS4 = rowS4_1.createCell((short) 19);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("GUAYAQUIL");

			cellS4 = rowS4_1.createCell((short) 20);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HOUSTON");

			cellS4 = rowS4_1.createCell((short) 21);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HOUSTON");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 20, (short) 22));
			cellS4 = rowS4_1.createCell((short) 22);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HOUSTON");

			cellS4 = rowS4_1.createCell((short) 23);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LIBERTAD");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 23, (short) 24));
			cellS4 = rowS4_1.createCell((short) 24);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LIBERTAD");

			cellS4 = rowS4_1.createCell((short) 25);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MONTEVIDEO");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 25, (short) 26));
			cellS4 = rowS4_1.createCell((short) 26);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MONTEVIDEO");

			cellS4 = rowS4_1.createCell((short) 27);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MONTREAL");

			cellS4 = rowS4_1.createCell((short) 28);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MONTREAL");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 27, (short) 29));
			cellS4 = rowS4_1.createCell((short) 29);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MONTREAL");

			cellS4 = rowS4_1.createCell((short) 30);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("NEW ORLEANS");

			cellS4 = rowS4_1.createCell((short) 31);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("NEW ORLEANS");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 30, (short) 32));
			cellS4 = rowS4_1.createCell((short) 32);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("NEW ORLEANS");

			cellS4 = rowS4_1.createCell((short) 33);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("NORFOLK");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 33, (short) 34));		
			cellS4 = rowS4_1.createCell((short) 34);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("NORFOLK");

			cellS4 = rowS4_1.createCell((short) 35);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("PHILADELPHIA");

			cellS4 = rowS4_1.createCell((short) 36);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("PHILADELPHIA");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 36, (short) 37));					
			cellS4 = rowS4_1.createCell((short) 37);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("PHILADELPHIA");

			cellS4 = rowS4_1.createCell((short) 38);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("SANTOS");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 38, (short) 39));	
			cellS4 = rowS4_1.createCell((short) 39);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("SANTOS");
		
			cellS4 = rowS4_1.createCell((short) 40);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("SEATTLE");
		
			cellS4 = rowS4_1.createCell((short) 41);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("SEATTLE");
			
			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 40, (short) 42));		
			cellS4 = rowS4_1.createCell((short) 42);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("SEATTLE");
		
			cellS4 = rowS4_1.createCell((short) 43);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VANCOUVER");
		
			cellS4 = rowS4_1.createCell((short) 44);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VANCOUVER");
			
			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 1, 43, (short) 45));		
			cellS4 = rowS4_1.createCell((short) 45);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VANCOUVER");
			
			cellS4 = rowS4_2.createCell((short) 0);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("Date");

			cellS4 = rowS4_2.createCell((short) 1);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAGPM00");

			cellS4 = rowS4_2.createCell((short) 2);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MFLAD00");

			cellS4 = rowS4_2.createCell((short) 3);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAWWY00");

			cellS4 = rowS4_2.createCell((short) 4);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAGRX00");
			
			cellS4 = rowS4_2.createCell((short) 5);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AMFSF00");

			cellS4 = rowS4_2.createCell((short) 6);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAWYF00");

			cellS4 = rowS4_2.createCell((short) 7);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAGQN00");

			cellS4 = rowS4_2.createCell((short) 8);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MFNYD00");

			cellS4 = rowS4_2.createCell((short) 9);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAWYB00");

			cellS4 = rowS4_2.createCell((short) 10);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MFBAD00");

			cellS4 = rowS4_2.createCell((short) 11);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("PBABR00");

			cellS4 = rowS4_2.createCell((short) 12);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AMFCA00");

			cellS4 = rowS4_2.createCell((short) 13);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("PBABW00");

			cellS4 = rowS4_2.createCell((short) 14);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MFCRD00");

			cellS4 = rowS4_2.createCell((short) 15);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("PBACW00");

			cellS4 = rowS4_2.createCell((short) 16);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAMNV00");

			cellS4 = rowS4_2.createCell((short) 17);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAWWV00");

			cellS4 = rowS4_2.createCell((short) 18);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AMFGY00");

			cellS4 = rowS4_2.createCell((short) 19);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAJOG00");

			cellS4 = rowS4_2.createCell((short) 20);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAGPD00");

			cellS4 = rowS4_2.createCell((short) 21);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MFHOD00");

			cellS4 = rowS4_2.createCell((short) 22);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAWWX00");

			cellS4 = rowS4_2.createCell((short) 23);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AMFLB00");

			cellS4 = rowS4_2.createCell((short) 24);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("PBABY00");

			cellS4 = rowS4_2.createCell((short) 25);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AMFMT00");

			cellS4 = rowS4_2.createCell((short) 26);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("PBADA00");

			cellS4 = rowS4_2.createCell((short) 27);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AARUP00");

			cellS4 = rowS4_2.createCell((short) 28);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AMFMO00");

			cellS4 = rowS4_2.createCell((short) 29);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAWWZ00");

			cellS4 = rowS4_2.createCell((short) 30);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAGQE00");

			cellS4 = rowS4_2.createCell((short) 31);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MFNOD00");

			cellS4 = rowS4_2.createCell((short) 32);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAWYA00");

			cellS4 = rowS4_2.createCell((short) 33);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAGQW00");

			cellS4 = rowS4_2.createCell((short) 34);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAWYC00");

			cellS4 = rowS4_2.createCell((short) 35);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAGRF00");

			cellS4 = rowS4_2.createCell((short) 36);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MFPAD00");

			cellS4 = rowS4_2.createCell((short) 37);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAWYD00");

			cellS4 = rowS4_2.createCell((short) 38);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MFSAD00");

			cellS4 = rowS4_2.createCell((short) 39);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAXWO00");

			cellS4 = rowS4_2.createCell((short) 40);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAGSG00");

			cellS4 = rowS4_2.createCell((short) 41);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MFSED00");

			cellS4 = rowS4_2.createCell((short) 42);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAWYL00");

			cellS4 = rowS4_2.createCell((short) 43);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAJKU00");

			cellS4 = rowS4_2.createCell((short) 44);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("MFVAD00");

			cellS4 = rowS4_2.createCell((short) 45);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("AAWYM00");

			sheet4.addMergedRegion(new CellRangeAddress(1, (short) 3, 0, (short) 0));
			cellS4 = rowS4_3.createCell((short) 0);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("Date");

			cellS4 = rowS4_3.createCell((short) 1);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HSFO");

			cellS4 = rowS4_3.createCell((short) 2);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 3);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 4);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HSFO");
			
			cellS4 = rowS4_3.createCell((short) 5);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 6);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 7);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HSFO");

			cellS4 = rowS4_3.createCell((short) 8);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 9);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 10);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 11);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 12);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 13);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 14);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 15);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 16);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HSFO");

			cellS4 = rowS4_3.createCell((short) 17);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 18);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 19);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 20);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HSFO");

			cellS4 = rowS4_3.createCell((short) 21);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 22);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 23);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 24);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 25);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 26);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 27);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HSFO");

			cellS4 = rowS4_3.createCell((short) 28);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 29);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HSFO");

			cellS4 = rowS4_3.createCell((short) 30);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 31);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 32);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 33);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HSFO");

			cellS4 = rowS4_3.createCell((short) 34);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 35);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HSFO");

			cellS4 = rowS4_3.createCell((short) 36);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 37);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 38);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HSFO");

			cellS4 = rowS4_3.createCell((short) 39);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 40);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HSFO");

			cellS4 = rowS4_3.createCell((short) 41);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 42);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			cellS4 = rowS4_3.createCell((short) 43);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("HSFO");

			cellS4 = rowS4_3.createCell((short) 44);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("VLSFO");

			cellS4 = rowS4_3.createCell((short) 45);
			cellS4.setCellStyle(styleHead);
			cellS4.setCellValue("LSMGO");

			
			List<Map<String, Object>> americaDate = jdbcTemplate.queryForList(BunkerPlattsQueryUtil.GET_EXCEL_LIST_NEW_America + condition);

				for (Map<String, Object> valuesNew : americaDate) {
					rowNumberS4 += 1;
					Row rowS4 = sheet4.createRow((short) rowNumberS4);


					cellS4 = rowS4.createCell((short) 0);
					Date dateValue = dt1.parse(valuesNew.get("date").toString());
					cellS4.setCellValue(dateValue);
					cellS4.setCellStyle(dateCellStyle);
					
					if (valuesNew.get("port").toString().contains("-")) {
						String[] portValues = valuesNew.get("port").toString().split("-");
						String[] lowSulphur = valuesNew.get("lowsulphur").toString().split("-");
						String[] mgSulphur = valuesNew.get("mgsulphur").toString().split("-");
						String[] mgoHighSulphur = valuesNew.get("mgohighsulphur").toString().split("-");
						String[] highSulphur = valuesNew.get("highsulphur").toString().split("-");
						String[] mopsSulphur = valuesNew.get("mopssulphur").toString().split("-");
						String[] bioFuel = valuesNew.get("biofuel").toString().split("-");
						String[] bioFuelUcome = valuesNew.get("biofuelUcome").toString().split("-");
						String[] bioFuelFame = valuesNew.get("biofuelFame").toString().split("-");
						
						for (int i=0; i<portValues.length; i++) {
							
							if (portValues[i].equalsIgnoreCase("USLAX")) {
								cellS4 = rowS4.createCell((short) 1);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));	

								cellS4 = rowS4.createCell((short) 2);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 3);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));								
							} else if (portValues[i].equalsIgnoreCase("USSFO")) {
								cellS4 = rowS4.createCell((short) 4);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));	

								cellS4 = rowS4.createCell((short) 5);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 6);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("USNYC")) {
								cellS4 = rowS4.createCell((short) 7);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));	

								cellS4 = rowS4.createCell((short) 8);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 9);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("ARBUE")) {
								cellS4 = rowS4.createCell((short) 10);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));	

								cellS4 = rowS4.createCell((short) 11);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("PECLL")) {
								cellS4 = rowS4.createCell((short) 12);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 13);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));		
							} else if (portValues[i].equalsIgnoreCase("COCTG")) {
								cellS4 = rowS4.createCell((short) 14);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 15);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));		
							} else if (portValues[i].equalsIgnoreCase("USCHS")) {
								cellS4 = rowS4.createCell((short) 16);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));	
								
								cellS4 = rowS4.createCell((short) 17);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));		
							} else if (portValues[i].equalsIgnoreCase("ECGYE")) {
								cellS4 = rowS4.createCell((short) 18);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 19);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("USHOU")) {
								cellS4 = rowS4.createCell((short) 20);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));	

								cellS4 = rowS4.createCell((short) 21);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 22);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("ECLLD")) {
								cellS4 = rowS4.createCell((short) 23);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 24);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("UYMVD")) {
								cellS4 = rowS4.createCell((short) 25);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 26);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("CAMTR")) {
								cellS4 = rowS4.createCell((short) 27);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 28);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 29);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("USMSY")) {
								cellS4 = rowS4.createCell((short) 30);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 31);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 32);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));	
							} else if (portValues[i].equalsIgnoreCase("USORF")) {
								cellS4 = rowS4.createCell((short) 33);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 34);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("USPHL")) {
								cellS4 = rowS4.createCell((short) 35);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 36);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 37);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("SANTOS")) {
								cellS4 = rowS4.createCell((short) 38);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 39);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("USSEA")) {
								cellS4 = rowS4.createCell((short) 40);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 41);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 42);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							} else if (portValues[i].equalsIgnoreCase("CAYVR")) {
								cellS4 = rowS4.createCell((short) 43);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 44);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));

								cellS4 = rowS4.createCell((short) 45);
								cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							}
						}					
					} else {						
						if (valuesNew.get("port").toString().equalsIgnoreCase("USLAX")) {
							cellS4 = rowS4.createCell((short) 1);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS4 = rowS4.createCell((short) 2);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS4 = rowS4.createCell((short) 3);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));	
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("USSFO")) {
							cellS4 = rowS4.createCell((short) 4);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS4 = rowS4.createCell((short) 5);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS4 = rowS4.createCell((short) 6);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("USNYC")) {
							cellS4 = rowS4.createCell((short) 7);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS4 = rowS4.createCell((short) 8);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS4 = rowS4.createCell((short) 9);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("ARBUE")) {
							cellS4 = rowS4.createCell((short) 10);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));

							cellS4 = rowS4.createCell((short) 11);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("PECLL")) {
							cellS4 = rowS4.createCell((short) 12);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS4 = rowS4.createCell((short) 13);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("COCTG")) {
							cellS4 = rowS4.createCell((short) 14);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS4 = rowS4.createCell((short) 15);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("USCHS")) {
							cellS4 = rowS4.createCell((short) 16);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));
							
							cellS4 = rowS4.createCell((short) 17);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("ECGYE")) {
							cellS4 = rowS4.createCell((short) 18);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS4 = rowS4.createCell((short) 19);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("USHOU")) {
							cellS4 = rowS4.createCell((short) 20);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS4 = rowS4.createCell((short) 21);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS4 = rowS4.createCell((short) 22);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("ECLLD")) {
							cellS4 = rowS4.createCell((short) 23);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));
							
							cellS4 = rowS4.createCell((short) 24);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("UYMVD")) {
							cellS4 = rowS4.createCell((short) 25);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS4 = rowS4.createCell((short) 26);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("CAMTR")) {
							cellS4 = rowS4.createCell((short) 27);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS4 = rowS4.createCell((short) 28);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));

							cellS4 = rowS4.createCell((short) 29);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("USMSY")) {
							cellS4 = rowS4.createCell((short) 30);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS4 = rowS4.createCell((short) 31);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS4 = rowS4.createCell((short) 32);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("USORF")) {
							cellS4 = rowS4.createCell((short) 33);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS4 = rowS4.createCell((short) 34);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("USPHL")) {
							cellS4 = rowS4.createCell((short) 35);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS4 = rowS4.createCell((short) 36);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS4 = rowS4.createCell((short) 37);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));	
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("SANTOS")) {
							cellS4 = rowS4.createCell((short) 38);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS4 = rowS4.createCell((short) 39);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));	
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("USSEA")) {
							cellS4 = rowS4.createCell((short) 40);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS4 = rowS4.createCell((short) 41);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS4 = rowS4.createCell((short) 42);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));	
						} else if (valuesNew.get("port").toString().equalsIgnoreCase("CAYVR")) {
							cellS4 = rowS4.createCell((short) 43);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("highsulphur").toString())));

							cellS4 = rowS4.createCell((short) 44);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("lowSulphur").toString())));	

							cellS4 = rowS4.createCell((short) 45);
							cellS4.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(valuesNew.get("mgSulphur").toString())));	
						}
					}
				}
			for (int i = 0; i < 45; i++) {
				sheet4.autoSizeColumn(i);
			}
			sheet4.setColumnWidth(0, 20*400);
			sheet4.setZoom(10, 11);
			
			
			writeExcel(wb, path, number);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String number) {
		//String l_str_file_out = "C:\\GeneratedExcelfiles\\MISreports" +File.separator +"BunkerReport" + number + ".xlsx";
		String l_str_file_out = filePath  +File.separator + "/BunkerPlattsReport" + number + ".xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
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
