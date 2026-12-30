package com.feedertech.commercial.platsPrice;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Repository
public class PlattsPriceDaoImpl implements PlattsPriceDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PlattsPriceDaoImpl.class);
	
	/* public static void main( String[ ] args ) throws Exception {
	      DefaultCategoryDataset line_chart_dataset = new DefaultCategoryDataset();
	      line_chart_dataset.addValue( 305 , "SIN" , "18/8/2017" );
	      line_chart_dataset.addValue( 30 , "SIN" , "19/08/2017" );
	      line_chart_dataset.addValue( 60 , "FUJ" , "18/8/2017" );
	      line_chart_dataset.addValue( 120 , "FUJ" , "19/08/2017" ); 
	      JFreeChart lineChartObject = ChartFactory.createLineChart("Platts","Platts Date","Platts Amount",
		line_chart_dataset,PlotOrientation.VERTICAL,true,true,false);
	      int width = 640;     Width of the image 
	      int height = 480;    Height of the image  
	      File lineChart = new File( "E:\\Excel export\\GeneratedFiles\\LineChart.jpeg" ); 
	      ChartUtilities.saveChartAsJPEG(lineChart ,lineChartObject, width ,height);
	   }*/

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public boolean addport(String port) {
		boolean isSuccess = false;
		try {
			int psCount = jdbcTemplate.queryForObject(PlattsPriceQueryUtil.GET_port, new Object[] { port }, Integer.class);
			if (psCount == 0) {
				System.out.println("port::::::::::::::" + port);
				int ps = jdbcTemplate.update(PlattsPriceQueryUtil.INSERT_port, new Object[] { port });
				if (ps > 0)
					isSuccess = true;
				else
					isSuccess = false;
			} else {
				isSuccess = false;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Add port", e);
		}
		return isSuccess;
	}
	
	@Override
	public List<SelectivityBean> getPlatsPortList() {
		List<SelectivityBean> lport = new ArrayList<>();
		try {
			lport = jdbcTemplate.query(PlattsPriceQueryUtil.GET_PORT_LIST, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPlatsPortList", e);
		}
		return lport;
	}
	
	@Override
	public boolean insertPlattsPrice(PlattsPriceBean plattsPriceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSaved = false;
		try {
		 String voucher= generatePlatsNo();
			String userId = userDetails.getUserId();

			int rAffected = jdbcTemplate.update(
					PlattsPriceQueryUtil.ADD_PLATTS_PRICE,
					new Object[] { voucher, plattsPriceBean.getFinYear(), plattsPriceBean.getPort(),
							plattsPriceBean.getPlatsDate(),
							Double.parseDouble(plattsPriceBean.getMeanIfo()), Double.parseDouble(plattsPriceBean.getMeanIf()), Double.parseDouble(plattsPriceBean.getMeanMgo()),
									Double.parseDouble(plattsPriceBean.getMeanMdo()), Double.parseDouble(plattsPriceBean.getLowIfo()), Double.parseDouble(plattsPriceBean.getLowIf()),
											Double.parseDouble(plattsPriceBean.getLowMgo()), Double.parseDouble(plattsPriceBean.getLowMdo()), Double.parseDouble(plattsPriceBean.getHighIfo()),
													Double.parseDouble(plattsPriceBean.getHighIf()),Double.parseDouble(plattsPriceBean.getHighMgo()),Double.parseDouble(plattsPriceBean.getHighMdo()),userId });
			if (rAffected > 0) {
				isSaved = true;
				UserLog userLog = userlogDao.userLogForInsert(plattsPriceBean, voucher, userDetails.getUserId());
				auditLogDao.auditLogForInsert(plattsPriceBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSaved;
	}
	
	
	private String generatePlatsNo() {
		String plattsCode = "";
		try {
			String ppDefaultCode = "PP00001", ppPrefixCode = "PP";
			plattsCode = jdbcTemplate.queryForObject(PlattsPriceQueryUtil.GET_PLATTS_CODE, new Object[] { ppDefaultCode, ppPrefixCode },
					String.class);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in generatePlatsNo No", e);
		}

		return plattsCode;
	}
	
	@Override
	public List<PlattsPriceBean> getPlattsPriceList(String finYear) {
		List<PlattsPriceBean> lPlattsPriceBean = new ArrayList<>();
		try {
			lPlattsPriceBean = jdbcTemplate.query(PlattsPriceQueryUtil.GET_PLATTS_PRICE_LIST, new Object[] { finYear }, new BeanPropertyRowMapper<>(PlattsPriceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}

		return lPlattsPriceBean;
	}
	
	@Override
	public PlattsPriceBean getPlattsPrice(String plattsPriceRefId) {
		PlattsPriceBean plattsPriceBean = new PlattsPriceBean();
		try {
			plattsPriceBean = jdbcTemplate.queryForObject(PlattsPriceQueryUtil.GET_PLATTS_PRICE, new Object[] { plattsPriceRefId },
					new BeanPropertyRowMapper<>(PlattsPriceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return plattsPriceBean;
	}
	
	
	@Override
	public boolean updateplattsPrice(PlattsPriceBean plattsPriceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSaved = false;
		try {
				String userId = userDetails.getUserId();
				PlattsPriceBean oldData = getPlattsPrice(plattsPriceBean.getPlattsPriceRefId());
			int rAffected = jdbcTemplate.update(
					PlattsPriceQueryUtil.update,
					new Object[] {  plattsPriceBean.getFinYear(), plattsPriceBean.getPort(),
							plattsPriceBean.getPlatsDate(),
							Double.parseDouble(plattsPriceBean.getMeanIfo()), Double.parseDouble(plattsPriceBean.getMeanIf()), Double.parseDouble(plattsPriceBean.getMeanMgo()),
						Double.parseDouble(plattsPriceBean.getMeanMdo()), Double.parseDouble(plattsPriceBean.getLowIfo()),Double.parseDouble( plattsPriceBean.getLowIf()),
								Double.parseDouble(plattsPriceBean.getLowMgo()), Double.parseDouble(plattsPriceBean.getLowMdo()), Double.parseDouble(plattsPriceBean.getHighIfo()),
										Double.parseDouble(plattsPriceBean.getHighIf()),Double.parseDouble(plattsPriceBean.getHighMgo()),Double.parseDouble(plattsPriceBean.getHighMdo()),userId ,plattsPriceBean.getPlattsPriceRefId()});
			if (rAffected > 0) {
				isSaved = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldData, plattsPriceBean, plattsPriceBean.getPlattsPriceRefId(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldData, plattsPriceBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSaved;
	}

	@Override
	public boolean deleteplattsPrice(String plattsPriceRefId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isDeleted = false;
		try {
			PlattsPriceBean oldData = getPlattsPrice(plattsPriceRefId);
			int rAffected = jdbcTemplate.update(PlattsPriceQueryUtil.Delete, new Object[] { plattsPriceRefId });
			if (rAffected > 0) {
				isDeleted = true;
				UserLog userLog = userlogDao.userLogForDelete(oldData, plattsPriceRefId, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldData, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isDeleted;
	}
	
	
	
	@Override
	public PlattsPriceResultBean sendMail(PlattsPriceBean plattsPriceBean,String path) {
		PlattsPriceResultBean plattsPriceResultBean = new PlattsPriceResultBean();
		String wherCond="";
		try {
			
			 if(!"".equalsIgnoreCase(plattsPriceBean.getPort())){
					wherCond = " and PLATS_PORT = '"+plattsPriceBean.getPort()+"'";
				}
			 
			String GET_PLATTS_PRICE_LIST_Date =" select PLATS_ID plattsPriceRefId,YEAR finYear,to_char(PLATS_DATE,'dd/mm/yyyy')  platsDate,case when PLATS_PORT='PSA' then 'SIN' else  PLATS_PORT end as port  ,round(MEAN_IFO_380,2) meanIfo ,round(MEAN_IFO_180,2) meanIf , "+
					" round(MEAN_MGO,2) meanMgo ,round(MEAN_MDO,2) meanMdo ,round(LOW_IFO_380,2) lowIfo ,round(LOW_IFO_180,2)  lowIf,round(LOW_MGO,2)  lowMgo,round(LOW_MDO,2) lowMdo ,round(High_IFO_380,2) highIfo ,round(High_IFO_180,2) highIf , "+
					" round(High_MGO,2) highMgo ,round(High_MDO,2)  highMdo from plats_price "
					+ "  where PLATS_DATE between  TO_DATE ('"+plattsPriceBean.getFromDate()+"', 'DD/MM/YYYY') and   TO_DATE ('"+plattsPriceBean.getToDate()+"', 'DD/MM/YYYY') "+wherCond +" order by PLATS_PORT,PLATS_DATE desc ";
			
			List<PlattsPriceBean> lPlattsPriceBean  = jdbcTemplate.query(GET_PLATTS_PRICE_LIST_Date,  new BeanPropertyRowMapper<>(PlattsPriceBean.class));
			
			String getDistinctPortFormail=" SELECT string_agg(id, ',') port  FROM (select distinct PLATS_PORT as id from plats_price where PLATS_DATE>= TO_DATE ('"+plattsPriceBean.getFromDate()+"' , 'dd/mm/yyyy') and PLATS_DATE<=  TO_DATE ('"+plattsPriceBean.getToDate()+"', 'dd/mm/yyyy') "+wherCond +") t ";
		    String port = jdbcTemplate.queryForObject(getDistinctPortFormail,  String.class);
		  
			if(lPlattsPriceBean.size() == 0)
	       { 
	    	   
	    		plattsPriceResultBean.setSuccess(false);
	       }
	       else
	       {
		   email(lPlattsPriceBean,plattsPriceBean.getFromDate(),plattsPriceBean.getToDate(),port,path);
			plattsPriceResultBean.setSuccess(true);
	       }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return plattsPriceResultBean;
	}
	
	
	
	public boolean email(List<PlattsPriceBean> lPlattsPriceBean,String fromDate,String todate,String port,String path) throws Exception {
		boolean isSuccess = false;
		int iCount = 1;
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
					new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));
			 

			Email email = new Email();
			DefaultCategoryDataset line_chart_dataset = new DefaultCategoryDataset();
			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			String toMailIds = "appsupport@marsaocean.com";
 			String[] toMailAddress =  getMailIdSeparate(toMailIds)  ;
			email.setFromEmailAddress(fromEmailId);
			email.setToEmailAddress(toMailAddress);

		   	String toCCMailIds = "appsupport@marsaocean.com";
			 String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
			 System.out.println("ccEmailAddress:::::::::::::::" + ccEmailAddress);
		 	  email.setCcEmailAddress(ccEmailAddress);


			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");
			sb.append("<div>Dear All,</div><br><br>");
			sb.append("<div style=\"width:100%\">Please Find the Platts Rates  " + "<b>" 
			/*+ CommonUtil.returnEmptyForNull(fromDate) +" to "+ CommonUtil.returnEmptyForNull(todate) +" for "+port	*/	
			+ "</b>" + " </div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#1930d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #1930d5;\">S/NO</th>"
					+ "<th style=\"padding: 10px; background-color: #1930d5;\">PORT</th>"
					+ "<th style=\"padding: 10px; background-color: #1930d5;\">PLATTS DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #1930d5;\">LOW IFO 380 CST</th>"
					+ "<th style=\"padding: 10px; background-color: #1930d5;\">HIGH IFO 380 CST</th>"
					+ "<th style=\"padding: 10px; background-color: #1930d5;\">MEAN IFO 380 CST</th>"
					/*+ "<th style=\"padding: 10px; background-color: #1930d5;\">LOW IFO 180 CST</th>"
					+ "<th style=\"padding: 10px; background-color: #1930d5;\">HIGH IFO 180 CST</th>"
					+ "<th style=\"padding: 10px; background-color: #1930d5;\">MEAN IFO 180 CST</th>"*/
					+ "<th style=\"padding: 10px; background-color: #1930d5;\">LOW MGO</th>"
					+ "<th style=\"padding: 10px; background-color: #1930d5;\">HIGH MGO</th>"
					+ "<th style=\"padding: 10px; background-color: #1930d5;\">MEAN MGO</th>"
				/*	+ "<th style=\"padding: 10px; background-color: #1930d5;\">LOW MDO</th>"
					+ "<th style=\"padding: 10px; background-color: #1930d5;\">HIGH MDO</th>"
					+ "<th style=\"padding: 10px; background-color: #1930d5;\">MEAN MDO</th>"*/
					 +"</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			for (PlattsPriceBean plattsPriceBean : lPlattsPriceBean) {
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + iCount + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + plattsPriceBean.getPort() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + plattsPriceBean.getPlatsDate() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + plattsPriceBean.getLowIfo() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"+ CommonUtil.returnEmptyForNull(plattsPriceBean.getHighIfo()) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"+ CommonUtil.returnEmptyForNull(plattsPriceBean.getMeanIfo()) + "</td>";
/*				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + plattsPriceBean.getLowIf() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + plattsPriceBean.getHighIf() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + CommonUtil.returnEmptyForNull(plattsPriceBean.getMeanIf()) + "</td>";*/
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + plattsPriceBean.getLowMgo() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + plattsPriceBean.getHighMgo() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + CommonUtil.returnEmptyForNull(plattsPriceBean.getMeanMgo()) + "</td>";
/*				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + plattsPriceBean.getLowMdo() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + plattsPriceBean.getHighMdo() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + CommonUtil.returnEmptyForNull(plattsPriceBean.getMeanMdo()) + "</td>";*/
				
				sTrHtml += "</tr> ";

				trTag = trTag + sTrHtml;

				iCount++;
				 line_chart_dataset.addValue( Double.parseDouble(plattsPriceBean.getHighIfo()) , plattsPriceBean.getPort() , plattsPriceBean.getPlatsDate() );
			}
			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<p style=\"width:100%;padding:20px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards</p>");
			
			if("E536".equalsIgnoreCase(userDetail.getUserId()) || "M001".equalsIgnoreCase(userDetail.getUserId())){
				sb.append(" Prabhu R L"	+ "<br>" + "Commercial Executive" + "</p>");
				sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;font-size: 10.0pt;color:#000;\">"
						+ "Marsa Liner Shipping LLC" +   "<br>" + "Building No.4, Third Floor, Bay square, Business Bay," + "<br>" + "Dubai - UAE" + "<br>" 
						+ "T: +9714 3663838, Ext: 210 "+"<br> F: +971 4 - 4522249"  
						+ "<br>HP: " + "+971501892411" + "<br> http://www.marsaocean.com" + "</p>" );
			}else{

			sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
					+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:15px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "</p>");
			sb.append("<address style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "</address>");
			sb.append(
					"<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" + "T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone())
							+ "<br>F: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "<br>Email: "
							+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()) + "</p>");
			}
			email.setBodyHtml(sb.toString());
			email.setSubject(port + " Platts Rate As on  "  +  CommonUtil.returnEmptyForNull(fromDate) +" to "+ CommonUtil.returnEmptyForNull(todate));
			
			
		     
		      JFreeChart lineChartObject = ChartFactory.createLineChart3D(port+" Platts","Platts Date","Platts Amount",
			line_chart_dataset,PlotOrientation.VERTICAL,true,true,false);
		      int width = 800;    /* Width of the image */
		      int height = 580;   /* Height of the image */ 
		      
		      /*CategoryPlot plot = (CategoryPlot) lineChartObject.getPlot();
		      NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
		      rangeAxis.setRange(260,380);*/
		      
		      CategoryPlot plot = (CategoryPlot) lineChartObject.getPlot();
		      NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
		      rangeAxis.setRange(260,390);
		      LineAndShapeRenderer renderer = (LineAndShapeRenderer) plot.getRenderer();
		      renderer.setShapesVisible(true);
		      DecimalFormat decimalformat1 = new DecimalFormat("##");
		      renderer.setItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}", decimalformat1));
		      renderer.setItemLabelsVisible(true);
		      renderer.setSeriesVisible(true);
		      
		 	 String l_str_file_out = path+File.separator +"LineChart.jpeg";
			 // String l_str_file_out = "E:\\GeneratedExcelfiles\\MISreports" + "/ChaterHire" + slNo + ".xlsx";
			FileOutputStream fileOut = null;
			System.out.println("filepath" + l_str_file_out);
			try {
				fileOut = new FileOutputStream(l_str_file_out);
			} catch (IOException e) {
				e.printStackTrace();
			} finally {
				try {
					fileOut.close();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		      File lineChart = new File( l_str_file_out ); 
		      ChartUtilities.saveChartAsJPEG(lineChart ,lineChartObject, width ,height);
		      String fileName="LineChart.jpeg";

			 MailUtility.sendMailimage(email, l_str_file_out,l_str_file_out);
			isSuccess = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return isSuccess;
	}
	
	 

	/**
	 * Get Comma Separated Mail Id's
	 * 
	 * @param emailids1
	 * @return
	 */
	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

	 

	@Override
	public List<PlattsPriceBean> search(PlattsPriceBean plattsPriceBean) {
		List<PlattsPriceBean> lPlattsPriceBean = new ArrayList<>();
		try {
			String wherCond="";
			 if(!"".equalsIgnoreCase(plattsPriceBean.getPort())){
					wherCond = " and PLATS_PORT = '"+plattsPriceBean.getPort()+"'";
				}
			 
			String GET_PLATTS_PRICE_LIST_Date =" select PLATS_ID plattsPriceRefId,YEAR finYear,to_char(PLATS_DATE,'dd/mm/yyyy')  platsDate,case when PLATS_PORT='PSA' then 'SIN' else  PLATS_PORT end as port  ,round(MEAN_IFO_380,2) meanIfo ,round(MEAN_IFO_180,2) meanIf , "+
					" round(MEAN_MGO,2) meanMgo ,round(MEAN_MDO,2) meanMdo ,round(LOW_IFO_380,2) lowIfo ,round(LOW_IFO_180,2)  lowIf,round(LOW_MGO,2)  lowMgo,round(LOW_MDO,2) lowMdo ,round(High_IFO_380,2) highIfo ,round(High_IFO_180,2) highIf , "+
					" round(High_MGO,2) highMgo ,round(High_MDO,2)  highMdo from plats_price "
					+ "  where PLATS_DATE between  TO_DATE ('"+plattsPriceBean.getFromDate()+"', 'DD/MM/YYYY') and   TO_DATE ('"+plattsPriceBean.getToDate()+"', 'DD/MM/YYYY') "+wherCond +" order by PLATS_PORT,PLATS_DATE  ";
			
			
		  lPlattsPriceBean  = jdbcTemplate.query(GET_PLATTS_PRICE_LIST_Date, new BeanPropertyRowMapper<>(PlattsPriceBean.class));
     
 		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}

		return lPlattsPriceBean;
	}
	
	
	
	@Override
	public String insertUploadData(List<PlattsPriceBean> plattsPriceBean){
		String alrtMsg ="";
		int value=0;
		String year="";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		for(PlattsPriceBean bean:plattsPriceBean){
			 
			 String voucher= generatePlatsNo();
				String userId = userDetails.getUserId();
				 
				  String[] temp = bean.getPlatsDate().split("/");
				  for(int i =0; i < temp.length ; i++)
					    year= temp[2];
				  
				    System.out.println(year);
				  value = jdbcTemplate.update(
						PlattsPriceQueryUtil.ADD_PLATTS_PRICE_xl,
						new Object[] { voucher, year, bean.getPort(),bean.getPlatsDate(),
								Double.parseDouble(StringUtils.strip(bean.getMeanIfo())),
								Double.parseDouble(StringUtils.strip(bean.getLowIfo())),
								Double.parseDouble(StringUtils.strip(bean.getHighIfo())),
								Double.parseDouble(StringUtils.strip(bean.getMeanMgo())),
								Double.parseDouble(StringUtils.strip(bean.getLowMgo())),
								Double.parseDouble(StringUtils.strip(bean.getHighMgo())),
								userId });
				  
				 
					 
				if (value != 0) {
					alrtMsg = plattsPriceBean.size() + " Rows uploaded successfully!";
				} else {
					alrtMsg = "File Upload Failed!";
				}
		}
		return alrtMsg;
	}

}
