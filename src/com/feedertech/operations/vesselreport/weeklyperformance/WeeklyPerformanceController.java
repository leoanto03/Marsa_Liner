package com.feedertech.operations.vesselreport.weeklyperformance;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFComment;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFRichTextString;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceResultBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateResultBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateService;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationList;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationValue;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestBean;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestResultBean;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestService;
import com.feedertech.master.user.UserDetail;
import com.itextpdf.text.Document;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfWriter;

@Controller
@RequestMapping(value = "app/weekReport")
public class WeeklyPerformanceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(WeeklyPerformanceController.class);

	@Autowired
	private WeeklyPerformanceService weeklyPerformanceService;

	@Autowired
	InvoiceGenerateService invoiceGenerateService;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	private FreightManifestService freightManifestService;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody WeeklyPerformanceResultBean getWeeklyPerformanceList(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj)
			throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformanceResultBean = new WeeklyPerformanceResultBean();
		WeeklyPerformanceResultBean resBean = new WeeklyPerformanceResultBean();
		WeeklyPerformanceResultBean resBeanCurrentVal = new WeeklyPerformanceResultBean();
		System.out.println("view weekly performance report");
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if( !userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek()!=null && !weeklyPerformanceBeanObj.getWeek().isEmpty()){
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformanceResultBean.setIsDatewise(false);
			}else{
				objWeeklyPerformanceResultBean.setIsDatewise(true);
			}
			WeeklyPerformanceBean weeklyBean=weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(weeklyBean.getFromDate());
			weeklyPerformanceBeanObj.setToDate(weeklyBean.getToDate());
			
			if(objWeeklyPerformanceResultBean.getIsDatewise()==false && tmpResBean.getIsReviewed()==true && (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag())) ){
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
//				getrefreshList(weeklyPerformanceBeanObj);
				resBean = weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				
				////for getting current value ////
				
				resBeanCurrentVal = weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj,0);
				Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
				Map  voyAmountPOL = weeklyPerformanceService.getProvFrtInvAmtPOLWise();
				String voyage="";
				for(WeeklyPerformanceBean objWeeklyPerformances : resBeanCurrentVal.getlWeeklyPerformanceBean()){
					String amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
					objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
					objWeeklyPerformances.setTotalRevenue(Double.parseDouble(objWeeklyPerformances.getRevenue())+(objWeeklyPerformances.getProvisionalRevenue()));
					objWeeklyPerformances.setProfitLoss((Double.parseDouble(objWeeklyPerformances.getProfitLoss())+objWeeklyPerformances.getProvisionalRevenue()  )+"" );
				}
				if(tmpResBean.getTpFlag()!=null && tmpResBean.getTpFlag().equals("P")){
					for(WeeklyPerformanceBean objWeeklyPerformances : resBeanCurrentVal.getTpWeeklyPerformanceBean()){
						String amt = "";
//						if(!objWeeklyPerformances.getVOYAGE_ID().equals(voyage)){
							voyage = objWeeklyPerformances.getVOYAGE_ID();
//							amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
							amt =  (String) voyAmountPOL.get(objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence());
//						}
						objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
						objWeeklyPerformances.setTotalRevenue(Double.parseDouble(objWeeklyPerformances.getRevenue())+(objWeeklyPerformances.getProvisionalRevenue()));
						objWeeklyPerformances.setProfitLoss((Double.parseDouble(objWeeklyPerformances.getProfitLoss())+objWeeklyPerformances.getProvisionalRevenue() )+"" );
					}
				}else{
					for(WeeklyPerformanceBean objWeeklyPerformances : resBeanCurrentVal.getTpWeeklyPerformanceBean()){
						String amt = "";
//						if(!objWeeklyPerformances.getVOYAGE_ID().equals(voyage)){
							voyage = objWeeklyPerformances.getVOYAGE_ID();
							amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
//							amt =  (String) voyAmountPOL.get(objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence());
//						}
						objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
						objWeeklyPerformances.setTotalRevenue(Double.parseDouble(objWeeklyPerformances.getRevenue())+(objWeeklyPerformances.getProvisionalRevenue()));
						objWeeklyPerformances.setProfitLoss((Double.parseDouble(objWeeklyPerformances.getProfitLoss())+objWeeklyPerformances.getProvisionalRevenue() )+"" );
					}
				}
				//////Including the current values into list///////
				for(WeeklyPerformanceBean objWeeklyPerformances : resBean.getlWeeklyPerformanceBean()){
					for(WeeklyPerformanceBean objWeeklyPerformancesCurrVal : resBeanCurrentVal.getlWeeklyPerformanceBean()){
						if(objWeeklyPerformances.getVOYAGE_ID().equals(objWeeklyPerformancesCurrVal.getVOYAGE_ID())){
							objWeeklyPerformances.setCurrRevenue(objWeeklyPerformancesCurrVal.getRevenue());
							objWeeklyPerformances.setCurrCost(objWeeklyPerformancesCurrVal.getCost());
						}
					}
				}
				/////3rd party/////
				if(tmpResBean.getTpFlag()!=null && tmpResBean.getTpFlag().equals("P")){
					for(WeeklyPerformanceBean objWeeklyPerformances : resBean.getTpWeeklyPerformanceBean()){
						for(WeeklyPerformanceBean objWeeklyPerformancesCurrVal : resBeanCurrentVal.getTpWeeklyPerformanceBean()){
							if((objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence()).equals(objWeeklyPerformancesCurrVal.getVOYAGE_ID()+"-"+objWeeklyPerformancesCurrVal.getPORT_ROTATION()+"-"+objWeeklyPerformancesCurrVal.getPortSequence())){
								objWeeklyPerformances.setCurrRevenue(objWeeklyPerformancesCurrVal.getRevenue());
								objWeeklyPerformances.setCurrCost(objWeeklyPerformancesCurrVal.getCost());
							}
						}
					}
				}else{
					for(WeeklyPerformanceBean objWeeklyPerformances : resBean.getTpWeeklyPerformanceBean()){
						for(WeeklyPerformanceBean objWeeklyPerformancesCurrVal : resBeanCurrentVal.getTpWeeklyPerformanceBean()){
							if(objWeeklyPerformances.getVOYAGE_ID().equals(objWeeklyPerformancesCurrVal.getVOYAGE_ID())){
								objWeeklyPerformances.setCurrRevenue(objWeeklyPerformancesCurrVal.getRevenue());
								objWeeklyPerformances.setCurrCost(objWeeklyPerformancesCurrVal.getCost());
							}
						}
					}
				}
			}
			else{
//				getrefreshList(weeklyPerformanceBeanObj);
				resBean = weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj,0);
				Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
				Map  voyAmountPOL = weeklyPerformanceService.getProvFrtInvAmtPOLWise();
				String voyage="";
				for(WeeklyPerformanceBean objWeeklyPerformances : resBean.getlWeeklyPerformanceBean()){
					String amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
					objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
					objWeeklyPerformances.setTotalRevenue(Double.parseDouble(objWeeklyPerformances.getRevenue())+(objWeeklyPerformances.getProvisionalRevenue()));
					objWeeklyPerformances.setProfitLoss((Double.parseDouble(objWeeklyPerformances.getProfitLoss())+objWeeklyPerformances.getProvisionalRevenue()  )+"" );
				}
				if(weeklyPerformanceBeanObj.getTpFlag().equals("P")){
					for(WeeklyPerformanceBean objWeeklyPerformances : resBean.getTpWeeklyPerformanceBean()){
						String amt = "";
//						if(!objWeeklyPerformances.getVOYAGE_ID().equals(voyage)){
							voyage = objWeeklyPerformances.getVOYAGE_ID();
//							amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
							amt =  (String) voyAmountPOL.get(objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence());
//						}
						objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
						objWeeklyPerformances.setTotalRevenue(Double.parseDouble(objWeeklyPerformances.getRevenue())+(objWeeklyPerformances.getProvisionalRevenue()));
						objWeeklyPerformances.setProfitLoss((Double.parseDouble(objWeeklyPerformances.getProfitLoss())+objWeeklyPerformances.getProvisionalRevenue() )+"" );
					}
				}else{
					for(WeeklyPerformanceBean objWeeklyPerformances : resBean.getTpWeeklyPerformanceBean()){
						String amt = "";
//						if(!objWeeklyPerformances.getVOYAGE_ID().equals(voyage)){
							voyage = objWeeklyPerformances.getVOYAGE_ID();
							amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
//							amt =  (String) voyAmountPOL.get(objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence());
//						}
						objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
						objWeeklyPerformances.setTotalRevenue(Double.parseDouble(objWeeklyPerformances.getRevenue())+(objWeeklyPerformances.getProvisionalRevenue()));
						objWeeklyPerformances.setProfitLoss((Double.parseDouble(objWeeklyPerformances.getProfitLoss())+objWeeklyPerformances.getProvisionalRevenue() )+"" );
					}
				}
			}
			filterBySector(resBean, weeklyPerformanceBeanObj.getSector());
			objWeeklyPerformanceResultBean.setlWeeklyPerformanceBean(resBean.getlWeeklyPerformanceBean());
			objWeeklyPerformanceResultBean.setTpWeeklyPerformanceBean(resBean.getTpWeeklyPerformanceBean());
			weeklyPerformanceBeanObj.setWeek(weeklyBean.getWeek());
			objWeeklyPerformanceResultBean.setWeeklyPerformanceBean(weeklyPerformanceBeanObj);
			objWeeklyPerformanceResultBean.setSuccess(true);
			objWeeklyPerformanceResultBean.setFinReviewSaved(tmpResBean.getFinReviewSaved());
			objWeeklyPerformanceResultBean.setOpsReviewSaved(tmpResBean.getOpsReviewSaved());
			objWeeklyPerformanceResultBean.setFinalReviewSaved(tmpResBean.getFinalReviewSaved());
			objWeeklyPerformanceResultBean.setMessage(tmpResBean.getMessage());

		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objWeeklyPerformanceResultBean;
	}
	
	@RequestMapping("/listLikePWPR")
	public @ResponseBody WeeklyPerformanceResultBean getWeeklyPerformanceListLikePWPR(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj)
			throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformanceResultBean = new WeeklyPerformanceResultBean();
		WeeklyPerformanceResultBean resBean = new WeeklyPerformanceResultBean();
		WeeklyPerformanceResultBean resBeanCurrentVal = new WeeklyPerformanceResultBean();
		System.out.println("view weekly performance report");
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if( !userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek()!=null && !weeklyPerformanceBeanObj.getWeek().isEmpty()){
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformanceResultBean.setIsDatewise(false);
			}else{
				objWeeklyPerformanceResultBean.setIsDatewise(true);
			}
			WeeklyPerformanceBean weeklyBean=weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(weeklyBean.getFromDate());
			weeklyPerformanceBeanObj.setToDate(weeklyBean.getToDate());
			
			if(objWeeklyPerformanceResultBean.getIsDatewise()==false && tmpResBean.getIsReviewed()==true && (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag())) ){
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
//				getrefreshList(weeklyPerformanceBeanObj);
				resBean = weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				
				////for getting current value ////
				
				resBeanCurrentVal = weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj,0);
				Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
				Map  voyAmountPOL = weeklyPerformanceService.getProvFrtInvAmtPOLWise();
				String voyage="";
				for(WeeklyPerformanceBean objWeeklyPerformances : resBeanCurrentVal.getlWeeklyPerformanceBean()){
					String amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
					objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
					objWeeklyPerformances.setTotalRevenue(Double.parseDouble(objWeeklyPerformances.getRevenue())+(objWeeklyPerformances.getProvisionalRevenue()));
					objWeeklyPerformances.setProfitLoss((Double.parseDouble(objWeeklyPerformances.getProfitLoss())+objWeeklyPerformances.getProvisionalRevenue()  )+"" );
				}
				if(tmpResBean.getTpFlag()!=null && tmpResBean.getTpFlag().equals("P")){
					for(WeeklyPerformanceBean objWeeklyPerformances : resBeanCurrentVal.getTpWeeklyPerformanceBean()){
						String amt = "";
//						if(!objWeeklyPerformances.getVOYAGE_ID().equals(voyage)){
							voyage = objWeeklyPerformances.getVOYAGE_ID();
//							amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
							amt =  (String) voyAmountPOL.get(objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence());
//						}
						objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
						objWeeklyPerformances.setTotalRevenue(Double.parseDouble(objWeeklyPerformances.getRevenue())+(objWeeklyPerformances.getProvisionalRevenue()));
						objWeeklyPerformances.setProfitLoss((Double.parseDouble(objWeeklyPerformances.getProfitLoss())+objWeeklyPerformances.getProvisionalRevenue() )+"" );
					}
				}else{
					for(WeeklyPerformanceBean objWeeklyPerformances : resBeanCurrentVal.getTpWeeklyPerformanceBean()){
						String amt = "";
//						if(!objWeeklyPerformances.getVOYAGE_ID().equals(voyage)){
							voyage = objWeeklyPerformances.getVOYAGE_ID();
							amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
//							amt =  (String) voyAmountPOL.get(objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence());
//						}
						objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
						objWeeklyPerformances.setTotalRevenue(Double.parseDouble(objWeeklyPerformances.getRevenue())+(objWeeklyPerformances.getProvisionalRevenue()));
						objWeeklyPerformances.setProfitLoss((Double.parseDouble(objWeeklyPerformances.getProfitLoss())+objWeeklyPerformances.getProvisionalRevenue() )+"" );
					}
				}
				//////Including the current values into list///////
				for(WeeklyPerformanceBean objWeeklyPerformances : resBean.getlWeeklyPerformanceBean()){
					for(WeeklyPerformanceBean objWeeklyPerformancesCurrVal : resBeanCurrentVal.getlWeeklyPerformanceBean()){
						if(objWeeklyPerformances.getVOYAGE_ID().equals(objWeeklyPerformancesCurrVal.getVOYAGE_ID())){
							objWeeklyPerformances.setCurrRevenue(objWeeklyPerformancesCurrVal.getRevenue());
							objWeeklyPerformances.setCurrCost(objWeeklyPerformancesCurrVal.getCost());
						}
					}
				}
				/////3rd party/////
				if(tmpResBean.getTpFlag()!=null && tmpResBean.getTpFlag().equals("P")){
					for(WeeklyPerformanceBean objWeeklyPerformances : resBean.getTpWeeklyPerformanceBean()){
						for(WeeklyPerformanceBean objWeeklyPerformancesCurrVal : resBeanCurrentVal.getTpWeeklyPerformanceBean()){
							if((objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence()).equals(objWeeklyPerformancesCurrVal.getVOYAGE_ID()+"-"+objWeeklyPerformancesCurrVal.getPORT_ROTATION()+"-"+objWeeklyPerformancesCurrVal.getPortSequence())){
								objWeeklyPerformances.setCurrRevenue(objWeeklyPerformancesCurrVal.getRevenue());
								objWeeklyPerformances.setCurrCost(objWeeklyPerformancesCurrVal.getCost());
							}
						}
					}
				}else{
					for(WeeklyPerformanceBean objWeeklyPerformances : resBean.getTpWeeklyPerformanceBean()){
						for(WeeklyPerformanceBean objWeeklyPerformancesCurrVal : resBeanCurrentVal.getTpWeeklyPerformanceBean()){
							if(objWeeklyPerformances.getVOYAGE_ID().equals(objWeeklyPerformancesCurrVal.getVOYAGE_ID())){
								objWeeklyPerformances.setCurrRevenue(objWeeklyPerformancesCurrVal.getRevenue());
								objWeeklyPerformances.setCurrCost(objWeeklyPerformancesCurrVal.getCost());
							}
						}
					}
				}
			}
			else{
//				getrefreshList(weeklyPerformanceBeanObj);
				resBean = weeklyPerformanceService.getWeeklyPerformancePendingWprList(weeklyPerformanceBeanObj,0);
//				Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
//				Map  voyAmountPOL = weeklyPerformanceService.getProvFrtInvAmtPOLWise();
				String voyage="";
				for(WeeklyPerformanceBean objWeeklyPerformances : resBean.getlWeeklyPerformanceBean()){
//					String amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
//					objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
					objWeeklyPerformances.setTotalRevenue(Double.parseDouble(objWeeklyPerformances.getRevenue())+(objWeeklyPerformances.getProvisionalRevenue()));
					objWeeklyPerformances.setTotalCost(Double.parseDouble(objWeeklyPerformances.getCost())+(objWeeklyPerformances.getProvisionalCost()));
					objWeeklyPerformances.setProfitLoss((Double.parseDouble(objWeeklyPerformances.getProfitLoss())+objWeeklyPerformances.getProvisionalRevenue()  )+"" );
				}
				if(weeklyPerformanceBeanObj.getTpFlag().equals("P")){
					for(WeeklyPerformanceBean objWeeklyPerformances : resBean.getTpWeeklyPerformanceBean()){
//						String amt = "";
//						if(!objWeeklyPerformances.getVOYAGE_ID().equals(voyage)){
							voyage = objWeeklyPerformances.getVOYAGE_ID();
//							amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
//							amt =  (String) voyAmountPOL.get(objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence());
//						}
//						objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
						objWeeklyPerformances.setTotalRevenue(Double.parseDouble(objWeeklyPerformances.getRevenue())+(objWeeklyPerformances.getProvisionalRevenue()));
						objWeeklyPerformances.setTotalCost(Double.parseDouble(objWeeklyPerformances.getCost())+(objWeeklyPerformances.getProvisionalCost()));
						objWeeklyPerformances.setProfitLoss((Double.parseDouble(objWeeklyPerformances.getProfitLoss())+objWeeklyPerformances.getProvisionalRevenue() )+"" );
					}
				}else{
					for(WeeklyPerformanceBean objWeeklyPerformances : resBean.getTpWeeklyPerformanceBean()){
//						String amt = "";
//						if(!objWeeklyPerformances.getVOYAGE_ID().equals(voyage)){
							voyage = objWeeklyPerformances.getVOYAGE_ID();
//							amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
//							amt =  (String) voyAmountPOL.get(objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence());
//						}
//						objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
						objWeeklyPerformances.setTotalRevenue(Double.parseDouble(objWeeklyPerformances.getRevenue())+(objWeeklyPerformances.getProvisionalRevenue()));
						objWeeklyPerformances.setTotalCost(Double.parseDouble(objWeeklyPerformances.getCost())+(objWeeklyPerformances.getProvisionalCost()));
						objWeeklyPerformances.setProfitLoss((Double.parseDouble(objWeeklyPerformances.getProfitLoss())+objWeeklyPerformances.getProvisionalRevenue() )+"" );
					}
				}
			}
			objWeeklyPerformanceResultBean.setlWeeklyPerformanceBean(resBean.getlWeeklyPerformanceBean());
			objWeeklyPerformanceResultBean.setTpWeeklyPerformanceBean(resBean.getTpWeeklyPerformanceBean());
			weeklyPerformanceBeanObj.setWeek(weeklyBean.getWeek());
			objWeeklyPerformanceResultBean.setWeeklyPerformanceBean(weeklyPerformanceBeanObj);
			objWeeklyPerformanceResultBean.setSuccess(true);
			objWeeklyPerformanceResultBean.setFinReviewSaved(tmpResBean.getFinReviewSaved());
			objWeeklyPerformanceResultBean.setOpsReviewSaved(tmpResBean.getOpsReviewSaved());
			objWeeklyPerformanceResultBean.setFinalReviewSaved(tmpResBean.getFinalReviewSaved());
			objWeeklyPerformanceResultBean.setMessage(tmpResBean.getMessage());

		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0202","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objWeeklyPerformanceResultBean;
	}
	

	@RequestMapping("/getPendingWeeklyPerformanceHdr")
	public @ResponseBody WeeklyPerformanceBean getPendingWeeklyPerformanceHdr(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj)
			throws CustomException {
		WeeklyPerformanceBean weeklyBean = new WeeklyPerformanceBean();

		try {
			
	          weeklyBean=weeklyPerformanceService.getPendingWeeklyPerformanceHdr(weeklyPerformanceBeanObj);
	          
	          weeklyBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return weeklyBean;
	}
	
	@RequestMapping("/editPendingWeeklyPerformance")
	public @ResponseBody WeeklyPerformanceBean editPendingWeeklyPerformance(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj)
			throws CustomException {
		WeeklyPerformanceBean weeklyBean = new WeeklyPerformanceBean();

		try {
			
	          weeklyBean=weeklyPerformanceService.editPendingWeeklyPerformance(weeklyPerformanceBeanObj);
	          
	          weeklyBean.setSuccess(true);

		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return weeklyBean;
	}
	
	

	@RequestMapping("/savePendingWpr")
	public @ResponseBody WeeklyPerformanceBean savePendingWpr(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj)
			throws CustomException {
		WeeklyPerformanceBean weeklyBean = new WeeklyPerformanceBean();

		try {
			
	          weeklyBean=weeklyPerformanceService.savePendingWpr(weeklyPerformanceBeanObj);
	          
	          weeklyBean.setSuccess(true);

		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return weeklyBean;
	}

	@RequestMapping("/getCompany")
	public @ResponseBody WeeklyPerformanceResultBean getCompanyList() throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformanceResultBean = new WeeklyPerformanceResultBean();

		try {
			objWeeklyPerformanceResultBean.setlWeeklyPerformanceBean(weeklyPerformanceService.getCompanyList());
			objWeeklyPerformanceResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objWeeklyPerformanceResultBean;
	}

	@RequestMapping("/getYear")
	public @ResponseBody WeeklyPerformanceResultBean getYearList() throws CustomException {
		List objWeeklyPerformanceBean = new ArrayList();
		WeeklyPerformanceResultBean objWeeklyPerformanceResultBean = new WeeklyPerformanceResultBean();

		try {
			objWeeklyPerformanceResultBean.setYearList(weeklyPerformanceService.getYearList());
			objWeeklyPerformanceResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objWeeklyPerformanceResultBean;
	}
	
	
	@RequestMapping("/getStatus")
	public @ResponseBody WeeklyPerformanceResultBean getStatus() throws CustomException {
		List objWeeklyPerformanceBean = new ArrayList();
		WeeklyPerformanceResultBean objWeeklyPerformanceResultBean = new WeeklyPerformanceResultBean();

		try {
			objWeeklyPerformanceResultBean=weeklyPerformanceService.getStatus();
			objWeeklyPerformanceResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objWeeklyPerformanceResultBean;
	}
	
	/**
	 * Service filter of the Performance WPR screen (view and Excel export). Keeps only the own and
	 * third-party rows whose sector is the chosen service; a blank or "ALL" sector leaves the
	 * lists untouched, so every other caller of the WPR lists behaves as before.
	 */
	private void filterBySector(WeeklyPerformanceResultBean resultBean, String sector) {
		if (resultBean == null || sector == null || sector.trim().isEmpty() || sector.trim().equalsIgnoreCase("ALL")) {
			return;
		}
		String sectorCode = sector.trim();
		resultBean.setlWeeklyPerformanceBean(keepSector(resultBean.getlWeeklyPerformanceBean(), sectorCode));
		resultBean.setTpWeeklyPerformanceBean(keepSector(resultBean.getTpWeeklyPerformanceBean(), sectorCode));
	}

	private List<WeeklyPerformanceBean> keepSector(List<WeeklyPerformanceBean> rows, String sectorCode) {
		List<WeeklyPerformanceBean> kept = new ArrayList<>();
		if (rows == null) {
			return kept;
		}
		for (WeeklyPerformanceBean row : rows) {
			if (row.getSECTOR_ID() != null && row.getSECTOR_ID().trim().equalsIgnoreCase(sectorCode)) {
				kept.add(row);
			}
		}
		return kept;
	}

	@RequestMapping(value = "/viewExcel")
	public @ResponseBody WeeklyPerformanceResultBean getExcelExportList(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			System.out.println("weekly performance excel");
			if( !userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek()!=null && !weeklyPerformanceBeanObj.getWeek().isEmpty()){
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			}else{
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}
			List<WeeklyPerformanceBean> ob = new ArrayList<>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean = new WeeklyPerformanceResultBean ();
			if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()
					&& weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
				weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
				weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			}

			String reportMode = weeklyPerformanceBeanObj.getMode();
			String reportWeek = weeklyPerformanceBeanObj.getWeek();
			String fileName = "PL".equals(reportMode)
					? "PerformancePandL" + ((reportWeek == null || reportWeek.isEmpty()) ? "report" : reportWeek) + ".xlsx"
					: "WeeklyPerformance-" + (reportWeek == null ? "" : reportWeek) + ".xlsx";
			if(objWeeklyPerformance.getIsDatewise()!= null && objWeeklyPerformance.getIsDatewise()==false && tmpResBean.getIsReviewed()==true && (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag())) ){
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				filterBySector(wprResultBean, weeklyPerformanceBeanObj.getSector());
				excellExport(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
			}
			else{
				tmpResBean.setIsReviewed(false);
				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj,0);
				filterBySector(wprResultBean, weeklyPerformanceBeanObj.getSector());
				excellExport(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
				///added pending wpr data with actual pl as new column based on binu & gopi on 8/2/2024///
//				wprResultBean=weeklyPerformanceService.getWeeklyPerformancePendingWprList(weeklyPerformanceBeanObj);
//				excellExportWPRLikePendingWpr(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
//						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
			}
			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objWeeklyPerformance;
	}
	
	@RequestMapping(value = "/viewExcelLikePWPR")
	public @ResponseBody WeeklyPerformanceResultBean getExcelExportListPWPR(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			System.out.println("weekly performance excel");
			if( !userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek()!=null && !weeklyPerformanceBeanObj.getWeek().isEmpty()){
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			}else{
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}
			List<WeeklyPerformanceBean> ob = new ArrayList<>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean = new WeeklyPerformanceResultBean ();
			if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()
					&& weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
				weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
				weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			}

			String fileName = "WeeklyPerformance-" + weeklyPerformanceBeanObj.getWeek() + ".xls";
			if(objWeeklyPerformance.getIsDatewise()!= null && objWeeklyPerformance.getIsDatewise()==false && tmpResBean.getIsReviewed()==true && (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag())) ){
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				excellExport(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
			}
			else{
				tmpResBean.setIsReviewed(false);
//				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj,0);
//				excellExport(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
//						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
				///added pending wpr data with actual pl as new column based on binu & gopi on 8/2/2024///
				wprResultBean=weeklyPerformanceService.getWeeklyPerformancePendingWprList(weeklyPerformanceBeanObj,0);
				excellExportWPRLikePendingWpr(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
			}
			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0202","","EXPORT EXCEL");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objWeeklyPerformance;
	}
	
	@RequestMapping(value = "/viewExcelopr")
	public @ResponseBody WeeklyPerformanceResultBean getExcelExportListOpr(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			System.out.println("weekly performance excel");
			if( !userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek()!=null && !weeklyPerformanceBeanObj.getWeek().isEmpty()){
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			}else{
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}
			List<WeeklyPerformanceBean> ob = new ArrayList<>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean = new WeeklyPerformanceResultBean ();
			if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()
					&& weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
				weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
				weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			}

			String fileName = "WeeklyPerformance-" + weeklyPerformanceBeanObj.getWeek() + ".xls";
			if(objWeeklyPerformance.getIsDatewise()!= null && objWeeklyPerformance.getIsDatewise()==false && tmpResBean.getIsReviewed()==true && (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag())) ){
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				excellExport(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
			}
			else{
				tmpResBean.setIsReviewed(false);
				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceList1(weeklyPerformanceBeanObj,0);
				excellExport(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
				
				///added pending wpr data with actual pl as new column based on binu & gopi on 8/2/2024/// 
//				wprResultBean=weeklyPerformanceService.getWeeklyPerformancePendingWprList1(weeklyPerformanceBeanObj);
//				excellExportWPRLikePendingWpr(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
//						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
			}
			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objWeeklyPerformance;
	}
	
	@RequestMapping(value = "/viewExceloprLikePWPR")
	public @ResponseBody WeeklyPerformanceResultBean viewExceloprLikePWPR(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			System.out.println("weekly performance excel");
			if( !userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek()!=null && !weeklyPerformanceBeanObj.getWeek().isEmpty()){
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			}else{
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}
			List<WeeklyPerformanceBean> ob = new ArrayList<>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean = new WeeklyPerformanceResultBean ();
			if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()
					&& weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
				weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
				weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			}

			String fileName = "WeeklyPerformance-" + weeklyPerformanceBeanObj.getWeek() + ".xls";
			if(objWeeklyPerformance.getIsDatewise()!= null && objWeeklyPerformance.getIsDatewise()==false && tmpResBean.getIsReviewed()==true && (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag())) ){
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				excellExport(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
			}
			else{
				tmpResBean.setIsReviewed(false);
//				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceList1(weeklyPerformanceBeanObj,0);
//				excellExport(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
//						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
				
				///added pending wpr data with actual pl as new column based on binu & gopi on 8/2/2024/// 
				wprResultBean=weeklyPerformanceService.getWeeklyPerformancePendingWprList1(weeklyPerformanceBeanObj,0);
				excellExportWPRLikePendingWpr(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
			}
			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0202","","EXPORT EXCEL(Operations)");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objWeeklyPerformance;
	}
	
	@RequestMapping(value = "/viewExcelPendingWPR")
	public @ResponseBody WeeklyPerformanceResultBean viewExcelPendingWPR(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			System.out.println("weekly performance excel");
			if( !userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek()!=null && !weeklyPerformanceBeanObj.getWeek().isEmpty()){
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			}else{
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}
			List<WeeklyPerformanceBean> ob = new ArrayList<>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean = new WeeklyPerformanceResultBean ();
			
			if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()
					&& weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
				weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
				weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			}

			String fileName = "WeeklyPerformance-" + weeklyPerformanceBeanObj.getWeek() + ".xls";
			
				tmpResBean.setIsReviewed(false);
				wprResultBean=weeklyPerformanceService.getWeeklyPerformancePendingWprList(weeklyPerformanceBeanObj,0);
				excellExportPendingWpr(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
			
			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objWeeklyPerformance;
	}
	
	
	@RequestMapping(value = "/viewExcelPendingWPROpr")
	public @ResponseBody WeeklyPerformanceResultBean viewExcelPendingWPROpr(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			System.out.println("weekly performance excel");
			if( !userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek()!=null && !weeklyPerformanceBeanObj.getWeek().isEmpty()){
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			}else{
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}
			List<WeeklyPerformanceBean> ob = new ArrayList<>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean = new WeeklyPerformanceResultBean ();
			
			if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()
					&& weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
				weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
				weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			}

			String fileName = "WeeklyPerformance-" + weeklyPerformanceBeanObj.getWeek() + ".xls";
			
				tmpResBean.setIsReviewed(false);
				wprResultBean=weeklyPerformanceService.getWeeklyPerformancePendingWprList1(weeklyPerformanceBeanObj,0);
				excellExportPendingWpr(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances, weeklyPerformanceBeanObj.getSelectedDate(),
						weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName,wprResultBean.getVoyageList(),tmpResBean);
			
			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objWeeklyPerformance;
	}
	
	@RequestMapping(value = "/viewRevCostExcel")
	public @ResponseBody WeeklyPerformanceResultBean revCostExcelExport(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		try {
			System.out.println("weekly performance excel");
			System.out.println("Voyage id*****"+weeklyPerformanceBeanObj.getVoyage());
			List<WeeklyPerformanceBean> ob = new ArrayList<>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			
			if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()
					&& weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
				weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
				weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			}

			weeklyPerformanceService.revenueCostExportExcel(ConfigurationProps.exportFilesPath,weeklyPerformanceBeanObj);
			
			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objWeeklyPerformance;
	}

	
	@RequestMapping(value = "/exportExcel")
	public @ResponseBody WeeklyPerformanceResultBean exportExcel(@RequestParam ("voyage") String voyage,@RequestParam  ("company") String company) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		try {
			 
			weeklyPerformanceService.exportExcel(ConfigurationProps.exportFilesPath,voyage, company);
			
			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0202","","Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objWeeklyPerformance;
	}
	
	
	@RequestMapping(value = "/teusExcelExport")
	public @ResponseBody WeeklyPerformanceResultBean teusExcelExport(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		try {
			System.out.println("weekly performance excel");
			System.out.println("Voyage id*****"+weeklyPerformanceBeanObj.getOperType());
			List<WeeklyPerformanceBean> ob = new ArrayList<>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			
			if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()
					&& weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
				weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
				weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			}

			weeklyPerformanceService.teusExcelExport(ConfigurationProps.exportFilesPath,weeklyPerformanceBeanObj);
			
			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objWeeklyPerformance;
	}
	
	@RequestMapping(value = "/refresh")
	public @ResponseBody WeeklyPerformanceResultBean getrefreshList(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		try {
			// objWeeklyPerformances.getSECTOR_ID();
//			List<WeeklyPerformanceBean> ob = new ArrayList<WeeklyPerformanceBean>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean=weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj,0);
//			ob = weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj).getlWeeklyPerformanceBean();
			/*Document document = new Document();
			document.setPageSize(PageSize.A2);*/
//			WeeklyPerformancePdf tableBuilder = new WeeklyPerformancePdf();
			String obVoyList = "";
			String tpVoyList = "";
			for(int i=0;i<wprResultBean.getlWeeklyPerformanceBean().size();i++){
				obVoyList = obVoyList.isEmpty()? wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID() : obVoyList+","+wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID();
			}
			for(int i=0;i<wprResultBean.getTpWeeklyPerformanceBean().size();i++){
				obVoyList = obVoyList.isEmpty()? wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID() : obVoyList+","+wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID();
			}
			Map  voyAmount = unbilledFreightAmountByVoyage(obVoyList);
		//	Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
			List<SelectivityBean> obSubSlotList = weeklyPerformanceService.getSubslotList(obVoyList);
			/*System.out.println("Weeklyperformence pdf url=" + ConfigurationProps.exportFilesPath + "/WeeklyPerformance.pdf");
			PdfWriter.getInstance(document, new FileOutputStream(ConfigurationProps.exportFilesPath + "/WeeklyPerformance.pdf"));
			document.open();
			document.add(weeklyPerformanceService.createTable(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), objWeeklyPerformances,obSubSlotList,voyAmount));
			document.close();*/

			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0202","","REFRESH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objWeeklyPerformance;
	}

	
	
	
	@RequestMapping(value = "/viewPdf")
	public @ResponseBody WeeklyPerformanceResultBean getPdfList(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			System.out.println("weekly performance pdf");
			if( !userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek()!=null && !weeklyPerformanceBeanObj.getWeek().isEmpty()){
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			}else{
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}
			// objWeeklyPerformances.getSECTOR_ID();
//			List<WeeklyPerformanceBean> ob = new ArrayList<WeeklyPerformanceBean>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean= new WeeklyPerformanceResultBean();
//			ob = weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj).getlWeeklyPerformanceBean();
			Document document = new Document();
			document.setPageSize(PageSize.A2);
//			WeeklyPerformancePdf tableBuilder = new WeeklyPerformancePdf();
			List<SelectivityBean> obSubSlotList = new ArrayList<>();
			if(objWeeklyPerformance.getIsDatewise()!= null && objWeeklyPerformance.getIsDatewise()==false && tmpResBean.getIsReviewed()==true && (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag()))){
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				obSubSlotList = weeklyPerformanceService.getReviewedSubslotList(weeklyPerformanceBeanObj.getWeek(),weeklyPerformanceBeanObj.getYear());
			}else{
				tmpResBean.setIsReviewed(false);
				String obVoyList = "";
				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj,0);
				for(int i=0;i<wprResultBean.getlWeeklyPerformanceBean().size();i++){
					obVoyList = obVoyList.isEmpty()? wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID() : obVoyList+","+wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				for(int i=0;i<wprResultBean.getTpWeeklyPerformanceBean().size();i++){
					obVoyList = obVoyList.isEmpty()? wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID() : obVoyList+","+wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				obSubSlotList = weeklyPerformanceService.getSubslotList(obVoyList);
			}
			
			String tpVoyList = "";
//			Map  voyAmount = unbilledFreightAmountByVoyage(obVoyList);
			Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
//			Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmtPOLWise();
			System.out.println("Weeklyperformence pdf url=" + ConfigurationProps.exportFilesPath + "/WeeklyPerformance.pdf");
			PdfWriter.getInstance(document, new FileOutputStream(ConfigurationProps.exportFilesPath + "/WeeklyPerformance.pdf"));
			document.open();
			document.add(weeklyPerformanceService.createTable(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), objWeeklyPerformances,obSubSlotList,voyAmount,weeklyPerformanceBeanObj,tmpResBean));
			document.close();

			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objWeeklyPerformance;
	}
	
	@RequestMapping(value = "/viewPdfLikePWPR")
	public @ResponseBody WeeklyPerformanceResultBean getPdfListLikePWPR(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			System.out.println("weekly performance pdf");
			if( !userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek()!=null && !weeklyPerformanceBeanObj.getWeek().isEmpty()){
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			}else{
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}
			// objWeeklyPerformances.getSECTOR_ID();
//			List<WeeklyPerformanceBean> ob = new ArrayList<WeeklyPerformanceBean>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean= new WeeklyPerformanceResultBean();
//			ob = weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj).getlWeeklyPerformanceBean();
			Document document = new Document();
			document.setPageSize(PageSize.A2);
//			WeeklyPerformancePdf tableBuilder = new WeeklyPerformancePdf();
			List<SelectivityBean> obSubSlotList = new ArrayList<>();
			if(objWeeklyPerformance.getIsDatewise()!= null && objWeeklyPerformance.getIsDatewise()==false && tmpResBean.getIsReviewed()==true && (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag()))){
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				obSubSlotList = weeklyPerformanceService.getReviewedSubslotList(weeklyPerformanceBeanObj.getWeek(),weeklyPerformanceBeanObj.getYear());
			}else{
				tmpResBean.setIsReviewed(false);
				String obVoyList = "";
				wprResultBean=weeklyPerformanceService.getWeeklyPerformancePendingWprList(weeklyPerformanceBeanObj,0);
				for(int i=0;i<wprResultBean.getlWeeklyPerformanceBean().size();i++){
					obVoyList = obVoyList.isEmpty()? wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID() : obVoyList+","+wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				for(int i=0;i<wprResultBean.getTpWeeklyPerformanceBean().size();i++){
					obVoyList = obVoyList.isEmpty()? wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID() : obVoyList+","+wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				obSubSlotList = weeklyPerformanceService.getSubslotList(obVoyList);
			}
			
			String tpVoyList = "";
//			Map  voyAmount = unbilledFreightAmountByVoyage(obVoyList);
			Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
//			Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmtPOLWise();
			System.out.println("Weeklyperformence pdf url=" + ConfigurationProps.exportFilesPath + "/WeeklyPerformance.pdf");
			PdfWriter.getInstance(document, new FileOutputStream(ConfigurationProps.exportFilesPath + "/WeeklyPerformance.pdf"));
			document.open();
			document.add(weeklyPerformanceService.createTable(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), objWeeklyPerformances,obSubSlotList,voyAmount,weeklyPerformanceBeanObj,tmpResBean));
			document.close();

			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objWeeklyPerformance;
	}

	@RequestMapping(value = "/viewPdfUtilDtls")
	public @ResponseBody WeeklyPerformanceResultBean getPdfListUtilDtls(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		
		String Formcode = "F3799";
		String Exporttype=".pdf";
		String ExportName="WeeklyPerformanceConsolidated";
		try {
			System.out.println("weekly performance pdf");
			if( !userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek()!=null && !weeklyPerformanceBeanObj.getWeek().isEmpty()){
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			}else{
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}
			// objWeeklyPerformances.getSECTOR_ID();
//			List<WeeklyPerformanceBean> ob = new ArrayList<WeeklyPerformanceBean>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean= new WeeklyPerformanceResultBean();
//			ob = weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj).getlWeeklyPerformanceBean();
			Document document = new Document();
			document.setPageSize(PageSize.A2);
//			WeeklyPerformancePdf tableBuilder = new WeeklyPerformancePdf();
			List<SelectivityBean> obSubSlotList = new ArrayList<>();
			if(objWeeklyPerformance.getIsDatewise()!= null && objWeeklyPerformance.getIsDatewise()==false && tmpResBean.getIsReviewed()==true && (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag()))){
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				obSubSlotList = weeklyPerformanceService.getReviewedSubslotList(weeklyPerformanceBeanObj.getWeek(),weeklyPerformanceBeanObj.getYear());
			}else{
				tmpResBean.setIsReviewed(false);
				String obVoyList = "";
				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj,1);
				for(int i=0;i<wprResultBean.getlWeeklyPerformanceBean().size();i++){
					obVoyList = obVoyList.isEmpty()? wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID() : obVoyList+","+wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				for(int i=0;i<wprResultBean.getTpWeeklyPerformanceBean().size();i++){
					obVoyList = obVoyList.isEmpty()? wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID() : obVoyList+","+wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				obSubSlotList = weeklyPerformanceService.getSubslotList(obVoyList);
			}
			
			String tpVoyList = "";
//			Map  voyAmount = unbilledFreightAmountByVoyage(obVoyList);
			Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
//			Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmtPOLWise();
			System.out.println("Weeklyperformence pdf url=" + ConfigurationProps.exportFilesPath + "/WeeklyPerformanceConsolidated.pdf");
			PdfWriter.getInstance(document, new FileOutputStream(ConfigurationProps.exportFilesPath + "/WeeklyPerformanceConsolidated.pdf"));
			document.open();
			document.add(weeklyPerformanceService.createTableUtilDtls(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), objWeeklyPerformances,obSubSlotList,voyAmount,weeklyPerformanceBeanObj,tmpResBean));
			document.close();

			objWeeklyPerformance.setSuccess(true);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objWeeklyPerformance;
	}
	
	@RequestMapping(value = "/viewPdfUtilDtlsLikePWPR")
	public @ResponseBody WeeklyPerformanceResultBean getPdfListUtilDtlsLikePWPR(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		
		String Formcode = "F0202";
		String Exporttype=".pdf";
		String ExportName="WeeklyPerformanceConsolidated";
		try {
			System.out.println("weekly performance pdf");
			if( !userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek()!=null && !weeklyPerformanceBeanObj.getWeek().isEmpty()){
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			}else{
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}
			// objWeeklyPerformances.getSECTOR_ID();
//			List<WeeklyPerformanceBean> ob = new ArrayList<WeeklyPerformanceBean>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean= new WeeklyPerformanceResultBean();
//			ob = weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj).getlWeeklyPerformanceBean();
			Document document = new Document();
			document.setPageSize(PageSize.A2);
//			WeeklyPerformancePdf tableBuilder = new WeeklyPerformancePdf();
			List<SelectivityBean> obSubSlotList = new ArrayList<>();
			if(objWeeklyPerformance.getIsDatewise()!= null && objWeeklyPerformance.getIsDatewise()==false && tmpResBean.getIsReviewed()==true && (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag()))){
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
				wprResultBean=weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				obSubSlotList = weeklyPerformanceService.getReviewedSubslotList(weeklyPerformanceBeanObj.getWeek(),weeklyPerformanceBeanObj.getYear());
			}else{
				tmpResBean.setIsReviewed(false);
				String obVoyList = "";
				wprResultBean=weeklyPerformanceService.getWeeklyPerformancePendingWprList1(weeklyPerformanceBeanObj,1);
				for(int i=0;i<wprResultBean.getlWeeklyPerformanceBean().size();i++){
					obVoyList = obVoyList.isEmpty()? wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID() : obVoyList+","+wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				for(int i=0;i<wprResultBean.getTpWeeklyPerformanceBean().size();i++){
					obVoyList = obVoyList.isEmpty()? wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID() : obVoyList+","+wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				obSubSlotList = weeklyPerformanceService.getSubslotList(obVoyList);
			}
			
			String tpVoyList = "";
//			Map  voyAmount = unbilledFreightAmountByVoyage(obVoyList);
			Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
//			Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmtPOLWise();
			System.out.println("Weeklyperformence pdf url=" + ConfigurationProps.exportFilesPath + "/WeeklyPerformanceConsolidated.pdf");
			PdfWriter.getInstance(document, new FileOutputStream(ConfigurationProps.exportFilesPath + "/WeeklyPerformanceConsolidated.pdf"));
			document.open();
			document.add(weeklyPerformanceService.createTableUtilDtls(wprResultBean.getlWeeklyPerformanceBean(),wprResultBean.getTpWeeklyPerformanceBean(), objWeeklyPerformances,obSubSlotList,voyAmount,weeklyPerformanceBeanObj,tmpResBean));
			document.close();

			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0202","","EXPORT PDF");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);
		return objWeeklyPerformance;
	}
	
	public void excellExport(List<WeeklyPerformanceBean> ob,List<WeeklyPerformanceBean> tp, String filePath, WeeklyPerformanceBean weeklyPerformanceBeanObj, String weekDate,
			String companyCode, WeeklyPerformanceBean weeklyPerformanceBeanReqObj, String fileName,String voyageStr,WeeklyPerformanceResultBean resBeanReviewed) {
		FileInputStream fileInputStream = null;

		try {
			String obVoyList = "";
			String allVoyList = "";
			for(int i=0;i<ob.size();i++){
				allVoyList = allVoyList.isEmpty()? ob.get(i).getVOYAGE_ID() : allVoyList+","+ob.get(i).getVOYAGE_ID();
				obVoyList = obVoyList.isEmpty()? ob.get(i).getVOYAGE_ID() : obVoyList+","+ob.get(i).getVOYAGE_ID();
			}
			for(int i=0;i<tp.size();i++){
				allVoyList = allVoyList.isEmpty()? tp.get(i).getVOYAGE_ID() : allVoyList+","+tp.get(i).getVOYAGE_ID();
			}
			
			List<SelectivityBean> obSubSlotList = new ArrayList<>(); 
			if(resBeanReviewed.getIsReviewed()){
				obSubSlotList = weeklyPerformanceService.getReviewedSubslotList(weeklyPerformanceBeanReqObj.getWeek(),weeklyPerformanceBeanReqObj.getYear());
			}else{
				obSubSlotList = weeklyPerformanceService.getSubslotList(allVoyList);
			}
			Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
			// Provisional Details worksheet is currently unavailable.

			// The direction-wise utilization columns and the Utilization_Allocation details sheet
			// are commented out; the export now carries TEU % and Tonnage % instead, worked out
			// the same way as the Voyage Profitability report. The two maps are kept empty so the
			// row builder's signature is untouched.
			Map  dirUtiLeg = new HashMap();
			Map  wgtDirUtiLeg = new HashMap();
//			Map  dirUtiLeg = weeklyPerformanceService.getDirectionUtilization_leg_wise();
//			Map  wgtDirUtiLeg = weeklyPerformanceService.getWgtDirectionUtilization_leg_wise();
//			List<Map<String,Object>>  utilzBreakupDtl = weeklyPerformanceService.getutilizationBreakup(obVoyList);

			// One call for every voyage on the report, own and third party alike. Two extra columns
			// must never cost anybody the whole export, so a failure here - fn_voyage_utilization
			// not created yet, for instance - only leaves those two columns blank.
			Map<String, VoyageUtilizationBean> utilizationByVoyage = new HashMap<String, VoyageUtilizationBean>();
			try {
				for (VoyageUtilizationBean utilization : weeklyPerformanceService.getVoyageUtilization(allVoyList)) {
					utilizationByVoyage.put(utilization.getVoyageId(), utilization);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

			// The IMR cycle per voyage for the Cycle column, one query for the whole report. As with
			// utilization, a failure only leaves that column blank.
			Map<String, VoyageCycleBean> cycleByVoyage = new HashMap<String, VoyageCycleBean>();
			try {
				List<String> cycleVoyages = new ArrayList<String>();
				for (String voyage : allVoyList.split(",")) {
					if (!voyage.trim().isEmpty() && !cycleVoyages.contains(voyage.trim())) {
						cycleVoyages.add(voyage.trim());
					}
				}
				for (VoyageCycleBean cycle : weeklyPerformanceService.getVoyageCycle(cycleVoyages)) {
					cycleByVoyage.put(cycle.getVoyageId(), cycle);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

//			List<SelectivityBean> tpSubSlotList = weeklyPerformanceService.getSubslotList(obVoyList);
//			Map  voyAmount = unbilledFreightAmountByVoyage(obVoyList);
			
//			Map  voyAmountPOL = weeklyPerformanceService.getProvFrtInvAmtPOLWise();
			// Blank workbook
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(XSSFCellStyle.BORDER_NONE);
			my_style.setBorderRight(XSSFCellStyle.BORDER_NONE);
			my_style.setBorderTop(XSSFCellStyle.BORDER_NONE);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_NONE);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			Font font = workbook.createFont();
			font.setFontName("Calibri");
			font.setColor(HSSFColor.DARK_BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 16);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style1.setFillForegroundColor(new XSSFColor(new java.awt.Color(38, 53, 72)));
			my_style1.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style1.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style1.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			my_style1.setWrapText(true);
			Font font1 = workbook.createFont();
			font1.setFontName("Calibri");
			font1.setColor(HSSFColor.WHITE.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 9);
			my_style1.setFont(font1);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			Font bodyFont = workbook.createFont();
			bodyFont.setFontName("Calibri");
			bodyFont.setFontHeightInPoints((short) 10);
			my_style2.setFont(bodyFont);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Calibri");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Calibri");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style7.setFillForegroundColor(new XSSFColor(new java.awt.Color(217, 225, 242)));
			my_style7.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font font7 = workbook.createFont();

			font7.setFontName("Calibri");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style4.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			my_style4.setWrapText(true);
			Font font2 = workbook.createFont();

			font2.setFontName("Calibri");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style5.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			Font font3 = workbook.createFont();

			font3.setFontName("Calibri");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Weekly Performance");
			// Provisional Details worksheet is intentionally not created.
			// Utilization_Allocation details worksheet is intentionally not created.
//			XSSFSheet utiAllDetaSheet = workbook.createSheet("Utilization_Allocation details");
			// set main header (the banner names the service when the export is service-filtered)
			weeklyPerformanceBeanObj.setSector(weeklyPerformanceBeanReqObj.getSector());
			setExcelMainHeader(excelSheet, my_style, weeklyPerformanceBeanObj, my_style1,obSubSlotList);
			// Provisional Details worksheet header is intentionally not created.
//			setExcelMainHeaderUtilizeDetails(utiAllDetaSheet, my_style, weeklyPerformanceBeanObj, my_style1);
			// setExcelMainHeader1(excelSheet, my_style1);
			// set header
			setExcelHeader(excelSheet, my_style1,obSubSlotList);
			// Provisional Details worksheet column header is intentionally not created.
//			setExcelHeaderUtilizeDetails(utiAllDetaSheet, my_style1);

			// set Data
			setExcelRows(workbook, excelSheet, obSubSlotList,ob,tp, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7,voyAmount,dirUtiLeg,wgtDirUtiLeg, resBeanReviewed ,weeklyPerformanceBeanReqObj);
			removeWprExportColumns(excelSheet, obSubSlotList.size());
			addWprCostBreakupColumns(excelSheet, obSubSlotList.size());
			removeWprCostColumn(excelSheet, obSubSlotList.size());
			applyWprProfitLossFontColors(workbook, excelSheet, obSubSlotList.size());
			// TEU % and Tonnage % are appended last, after every column has been added or removed
			// above, so they always land at the right-hand end and no index shifting touches them.
			addWprUtilizationColumns(excelSheet, utilizationByVoyage);
			trimWprBannerToTableWidth(excelSheet);
			// Provisional Details worksheet rows are intentionally not created.
//			setExcelRowsUtilizeDetails(workbook, utiAllDetaSheet,utilzBreakupDtl, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7);

			// Provisional Details worksheet sizing is intentionally not applied.
			// export excell

			/*	workbook = weeklyPerformanceService.createSailingsExcelSheet(weeklyPerformanceBeanReqObj, companyCode, workbook,voyageStr);
			JvReportBean objWholeData = new JvReportBean();
			objWholeData.setValidFrom(weeklyPerformanceBeanObj.getFromDate());
			objWholeData.setValidTo(weeklyPerformanceBeanObj.getToDate());

			workbook = weeklyPerformanceService.revenueExcellExport(weeklyPerformanceBeanReqObj, workbook,voyageStr);
			workbook = weeklyPerformanceService.revenueThirdPartyExcellExport(weeklyPerformanceBeanReqObj, workbook,voyageStr);
			workbook = weeklyPerformanceService.provisionsExcellExport(weeklyPerformanceBeanReqObj, workbook,voyageStr);
			objWholeData.setValidFrom(weeklyPerformanceBeanObj.getFromDate());
			objWholeData.setValidTo(weeklyPerformanceBeanObj.getToDate());

			workbook = weeklyPerformanceService.jvRevenueExcellExport(objWholeData, workbook,voyageStr);
			TransRevenueReportResultBean tsRevenueResultBean = new TransRevenueReportResultBean();
			TransRevenueReportBean tsRevenueBean = new TransRevenueReportBean();
			tsRevenueBean.setFromdate(weeklyPerformanceBeanObj.getFromDate());
			tsRevenueBean.setTodate(weeklyPerformanceBeanObj.getToDate());
			tsRevenueResultBean.setBean(tsRevenueBean);
			workbook = weeklyPerformanceService.exportTsExcel(tsRevenueResultBean, workbook,voyageStr);*/
			
			// autoSizeColumn re-renders every cell of the column and its result was overwritten by
			// applyWeeklyPerformanceSheetLayout below anyway, which sets every column's width.
//			for (int i = 0; i < 40; i++) {
//				excelSheet.autoSizeColumn(i);
//			}

			// Provisional Details worksheet sizing loop is intentionally not applied.
			// Utilization_Allocation details worksheet sizing loop is intentionally not applied.
//			for (int i = 0; i < 40; i++) {
//				utiAllDetaSheet.autoSizeColumn(i);
//			}

			applyWeeklyPerformanceSheetLayout(excelSheet, obSubSlotList.size());
			wrapWprPortRotationColumn(excelSheet);
			alignWprNumberCells(excelSheet);
			formatWprCompletionDates(excelSheet);
			// Cycle goes in beside Voyage last of all: every step above addresses columns by fixed
			// index, so inserting it any earlier would shift them all.
			insertWprCycleColumn(excelSheet, cycleByVoyage);
			applyWprCalibriFont(workbook);
			writeExcel(workbook, filePath, fileName);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	private void removeWprExportColumns(XSSFSheet excelSheet, int subSlotCount) {
		int totalTeusColumn = 6 + subSlotCount;
		int[] columnsToRemove = { totalTeusColumn + 12, totalTeusColumn + 11, totalTeusColumn + 10,
				totalTeusColumn + 6, totalTeusColumn + 5 };

		for (int columnIndex : columnsToRemove) {
			removeColumnFromWeeklyPerformanceSheet(excelSheet, columnIndex);
		}
	}

	/**
	 * Adds the actual-cost split requested for WPR export.  The first three
	 * categories correspond to Charter Hire, Bunker Cost and EWRI rows in
	 * voyage_costing_summary.  Port Cost is the remaining value from the
	 * displayed COST column, which keeps the split reconciled to COST even when
	 * a voyage has a cost head that is not one of the three named categories.
	 * In practice that remainder is the agents' port expense, agency fee and
	 * container commission invoices, hence the name (it was "Other Cost").
	 */
	/**
	 * COST is retained temporarily while the split is calculated, then removed
	 * from the generated workbook so only the requested breakdown is displayed.
	 */
	private void removeWprCostColumn(XSSFSheet excelSheet, int subSlotCount) {
		int costColumn = (6 + subSlotCount) + 4;
		removeColumnFromWeeklyPerformanceSheet(excelSheet, costColumn);
	}
	/**
	 * Highlights the visible P&L values without changing their borders, number
	 * format or bold total-row treatment.
	 */
	private void applyWprProfitLossFontColors(XSSFWorkbook workbook, XSSFSheet excelSheet, int subSlotCount) {
		int profitLossColumn = (6 + subSlotCount) + 10;
		Map<String, XSSFCellStyle> coloredStyles = new HashMap<String, XSSFCellStyle>();
		for (int rowIndex = 6; rowIndex <= excelSheet.getLastRowNum(); rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row == null) {
				continue;
			}
			Cell profitLossCell = row.getCell(profitLossColumn);
			if (profitLossCell == null) {
				continue;
			}
			double profitLossValue = getWeeklyPerformanceCellNumber(profitLossCell);
			if (profitLossValue > 0.0) {
				profitLossCell.setCellStyle(getWprFontColorStyle(workbook, profitLossCell, HSSFColor.GREEN.index, coloredStyles));
			} else if (profitLossValue < 0.0) {
				profitLossCell.setCellStyle(getWprFontColorStyle(workbook, profitLossCell, HSSFColor.RED.index, coloredStyles));
			}
		}
	}

	private XSSFCellStyle getWprFontColorStyle(XSSFWorkbook workbook, Cell sourceCell, short fontColor,
			Map<String, XSSFCellStyle> coloredStyles) {
		XSSFCellStyle sourceStyle = (XSSFCellStyle) sourceCell.getCellStyle();
		String styleKey = sourceStyle.getIndex() + "-" + fontColor;
		XSSFCellStyle existingStyle = coloredStyles.get(styleKey);
		if (existingStyle != null) {
			return existingStyle;
		}

		XSSFCellStyle coloredStyle = workbook.createCellStyle();
		coloredStyle.cloneStyleFrom(sourceStyle);
		Font sourceFont = workbook.getFontAt(sourceStyle.getFontIndex());
		Font coloredFont = workbook.createFont();
		coloredFont.setFontName(sourceFont.getFontName());
		coloredFont.setFontHeight(sourceFont.getFontHeight());
		coloredFont.setItalic(sourceFont.getItalic());
		coloredFont.setStrikeout(sourceFont.getStrikeout());
		coloredFont.setTypeOffset(sourceFont.getTypeOffset());
		coloredFont.setUnderline(sourceFont.getUnderline());
		coloredFont.setCharSet(sourceFont.getCharSet());
		coloredFont.setBoldweight(sourceFont.getBoldweight());
		coloredFont.setColor(fontColor);
		coloredStyle.setFont(coloredFont);
		coloredStyles.put(styleKey, coloredStyle);
		return coloredStyle;
	}
	private void addWprCostBreakupColumns(XSSFSheet excelSheet, int subSlotCount) {
		int totalTeusColumn = 6 + subSlotCount;
		int costColumn = totalTeusColumn + 4;
		int firstBreakupColumn = costColumn + 1;
		int breakupColumnCount = 4;
		insertWeeklyPerformanceColumns(excelSheet, firstBreakupColumn, breakupColumnCount);

		Cell headerSource = excelSheet.getRow(3).getCell(costColumn);
		XSSFCellStyle headerStyle = (XSSFCellStyle) headerSource.getCellStyle();
		String[] headers = { "Charter Cost", "Bunker Cost", "EWRI Cost", "Port Cost" };
		// The four sit under one COST heading, the way the screen shows them and the way
		// Proforma / Performed sit under R/V DAYS.
		for (int columnOffset = 0; columnOffset < headers.length; columnOffset++) {
			int columnIndex = firstBreakupColumn + columnOffset;
			for (int rowIndex = 3; rowIndex <= 5; rowIndex++) {
				Row row = excelSheet.getRow(rowIndex);
				Cell cell = row.createCell(columnIndex);
				cell.setCellStyle(headerStyle);
				if (rowIndex == 3) {
					cell.setCellValue(columnOffset == 0 ? "COST" : "");
				} else {
					cell.setCellValue(rowIndex == 4 ? headers[columnOffset] : "");
				}
			}
			excelSheet.addMergedRegion(new CellRangeAddress(4, 5, columnIndex, columnIndex));
		}
		excelSheet.addMergedRegion(new CellRangeAddress(3, 3, firstBreakupColumn,
				firstBreakupColumn + breakupColumnCount - 1));

		Map<String, WprCostBreakup> costBreakupsByVoyage = new HashMap<String, WprCostBreakup>();
		double[] sectionTotals = new double[breakupColumnCount];
		double[] grandTotals = new double[breakupColumnCount];
		for (int rowIndex = 6; rowIndex <= excelSheet.getLastRowNum(); rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row == null) {
				continue;
			}
			if (isWeeklyPerformanceDataRow(row)) {
				String voyage = getWeeklyPerformanceCellText(row.getCell(3));
				double displayedCost = getWeeklyPerformanceCellNumber(row.getCell(costColumn));
				WprCostBreakup breakup = getWprCostBreakup(costBreakupsByVoyage, voyage);
				double[] values = new double[] { breakup.charterCost, breakup.bunkerCost, breakup.ewriCost,
						displayedCost - breakup.charterCost - breakup.bunkerCost - breakup.ewriCost };
				writeWprCostBreakupValues(row, firstBreakupColumn, values);
				for (int index = 0; index < values.length; index++) {
					sectionTotals[index] += values[index];
					grandTotals[index] += values[index];
				}
				continue;
			}

			String rowLabel = getWeeklyPerformanceCellText(row.getCell(5));
			if ("Total".equalsIgnoreCase(rowLabel)) {
				writeWprCostBreakupValues(row, firstBreakupColumn, sectionTotals);
				sectionTotals = new double[breakupColumnCount];
			} else if ("Grand Total".equalsIgnoreCase(rowLabel)) {
				writeWprCostBreakupValues(row, firstBreakupColumn, grandTotals);
			}
		}
	}

	/**
	 * Appends TEU % and Tonnage % at the right-hand end of the Weekly Performance sheet, in
	 * place of the old direction-wise utilization block. The figures are worked out exactly as
	 * the Voyage Profitability report's Utilization tile does - the average quantity on board
	 * over the voyage's laden legs, against the vessel's nominal TEUs and deadweight - and they
	 * arrive from one query for the whole report, not one per voyage. A voyage with no ROB on
	 * record, or a vessel whose capacity is missing, is left blank rather than shown as zero.
	 * The columns are appended after every other column has been added or removed, so they are
	 * not affected by the index shifting those steps do.
	 */
	private void addWprUtilizationColumns(XSSFSheet excelSheet, Map<String, VoyageUtilizationBean> utilizationByVoyage) {
		Row headerRow = excelSheet.getRow(3);
		if (headerRow == null) {
			return;
		}
		// Anchor on the table itself, from the column header row down. Rows 0 to 2 carry the report
		// banner, which is merged far wider than the table, and measuring those would leave a gap
		// of empty columns between P&L and these two.
		int firstColumn = 0;
		for (int rowIndex = 3; rowIndex <= excelSheet.getLastRowNum(); rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row != null && row.getLastCellNum() > firstColumn) {
				firstColumn = row.getLastCellNum();
			}
		}
		Cell headerSource = headerRow.getCell(firstColumn - 1);
		XSSFCellStyle headerStyle = headerSource == null ? null : (XSSFCellStyle) headerSource.getCellStyle();

		String[] headers = { "TEU %", "Tonnage %" };
		for (int rowIndex = 3; rowIndex <= 5; rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row == null) {
				row = excelSheet.createRow(rowIndex);
			}
			for (int columnOffset = 0; columnOffset < headers.length; columnOffset++) {
				Cell cell = row.createCell(firstColumn + columnOffset);
				if (headerStyle != null) {
					cell.setCellStyle(headerStyle);
				}
				if (rowIndex == 3) {
					cell.setCellValue(columnOffset == 0 ? "Utilization" : "");
				} else if (rowIndex == 4) {
					cell.setCellValue(headers[columnOffset]);
				} else {
					cell.setCellValue("");
				}
			}
		}
		excelSheet.addMergedRegion(new CellRangeAddress(3, 3, firstColumn, firstColumn + 1));
		excelSheet.addMergedRegion(new CellRangeAddress(4, 5, firstColumn, firstColumn));
		excelSheet.addMergedRegion(new CellRangeAddress(4, 5, firstColumn + 1, firstColumn + 1));

		Map<String, XSSFCellStyle> plainStyles = new HashMap<String, XSSFCellStyle>();
		for (int rowIndex = 6; rowIndex <= excelSheet.getLastRowNum(); rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row == null || !isWeeklyPerformanceDataRow(row)) {
				continue;
			}
			VoyageUtilizationBean utilization = utilizationByVoyage.get(getWeeklyPerformanceCellText(row.getCell(3)));
			XSSFCellStyle valueStyle = getWprPlainNumberStyle(excelSheet, row.getCell(firstColumn - 1), plainStyles);
			writeWprUtilizationValue(row, firstColumn, valueStyle,
					utilization == null ? null : utilization.getTeuUtilPct());
			writeWprUtilizationValue(row, firstColumn + 1, valueStyle,
					utilization == null ? null : utilization.getTonUtilPct());
		}
	}

	/**
	 * Puts the IMR cycle in its own column right after VOYAGE, as the MIS report shows it beside the
	 * vessel: "CYCLE - 21" for the main voyage and each partner voyage in the cycle, and on the main
	 * voyage a second line with the partner voyages folded into it, "+ FOJA-2617, STBL-2616".
	 * Voyages in no cycle are left blank. It runs after every other pass because those address the
	 * columns by fixed index; the column widths, which inserting does not move, are shifted here.
	 */
	private void insertWprCycleColumn(XSSFSheet excelSheet, Map<String, VoyageCycleBean> cycleByVoyage) {
		int voyageColumn = 3;
		int cycleColumn = voyageColumn + 1;
		Row headerRow = excelSheet.getRow(3);
		if (headerRow == null) {
			return;
		}
		int lastColumn = 0;
		for (int rowIndex = excelSheet.getFirstRowNum(); rowIndex <= excelSheet.getLastRowNum(); rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row != null && row.getLastCellNum() - 1 > lastColumn) {
				lastColumn = row.getLastCellNum() - 1;
			}
		}
		insertWeeklyPerformanceColumns(excelSheet, cycleColumn, 1);
		for (int column = lastColumn; column >= cycleColumn; column--) {
			excelSheet.setColumnWidth(column + 1, excelSheet.getColumnWidth(column));
		}
		excelSheet.setColumnWidth(cycleColumn, 26 * 256);

		Cell headerSource = headerRow.getCell(voyageColumn);
		XSSFCellStyle headerStyle = headerSource == null ? null : (XSSFCellStyle) headerSource.getCellStyle();
		for (int rowIndex = 3; rowIndex <= 5; rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row == null) {
				row = excelSheet.createRow(rowIndex);
			}
			Cell cell = row.createCell(cycleColumn);
			if (headerStyle != null) {
				cell.setCellStyle(headerStyle);
			}
			cell.setCellValue(rowIndex == 3 ? "Cycle" : "");
		}
		excelSheet.addMergedRegion(new CellRangeAddress(3, 5, cycleColumn, cycleColumn));

		XSSFWorkbook workbook = excelSheet.getWorkbook();
		Map<String, XSSFCellStyle> wrappedStyles = new HashMap<String, XSSFCellStyle>();
		for (int rowIndex = 6; rowIndex <= excelSheet.getLastRowNum(); rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row == null) {
				continue;
			}
			Cell voyageCell = row.getCell(voyageColumn);
			if (voyageCell == null) {
				continue;
			}
			// total and section rows get an empty cell in the voyage cell's style, so borders run on
			Cell cell = row.createCell(cycleColumn);
			XSSFCellStyle sourceStyle = (XSSFCellStyle) voyageCell.getCellStyle();
			if (!isWeeklyPerformanceDataRow(row)) {
				cell.setCellStyle(sourceStyle);
				cell.setCellValue("");
				continue;
			}
			String styleKey = String.valueOf(sourceStyle.getIndex());
			XSSFCellStyle wrappedStyle = wrappedStyles.get(styleKey);
			if (wrappedStyle == null) {
				wrappedStyle = workbook.createCellStyle();
				wrappedStyle.cloneStyleFrom(sourceStyle);
				wrappedStyle.setWrapText(true);
				wrappedStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
				wrappedStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
				wrappedStyles.put(styleKey, wrappedStyle);
			}
			cell.setCellStyle(wrappedStyle);
			VoyageCycleBean cycle = cycleByVoyage.get(getWeeklyPerformanceCellText(voyageCell));
			String text = "";
			if (cycle != null && cycle.getCycle() != null) {
				text = cycle.getCycle();
				if (cycle.getCombinedVoyages() != null && !cycle.getCombinedVoyages().trim().isEmpty()) {
					text = text + "\n+ " + cycle.getCombinedVoyages();
				}
			}
			cell.setCellValue(text);
		}
	}

	/**
	 * Borders and alignment of the neighbouring cell, but always a plain black font. The cell next
	 * to these columns is P&L, which applyWprProfitLossFontColors has already coloured green or
	 * red; copying its style outright would paint the utilization figures in profit-and-loss
	 * colours, which mean nothing here.
	 */
	private XSSFCellStyle getWprPlainNumberStyle(XSSFSheet excelSheet, Cell sourceCell,
			Map<String, XSSFCellStyle> plainStyles) {
		if (sourceCell == null) {
			return null;
		}
		XSSFWorkbook workbook = excelSheet.getWorkbook();
		XSSFCellStyle sourceStyle = (XSSFCellStyle) sourceCell.getCellStyle();
		String styleKey = String.valueOf(sourceStyle.getIndex());
		XSSFCellStyle existingStyle = plainStyles.get(styleKey);
		if (existingStyle != null) {
			return existingStyle;
		}

		XSSFCellStyle plainStyle = workbook.createCellStyle();
		plainStyle.cloneStyleFrom(sourceStyle);
		Font sourceFont = workbook.getFontAt(sourceStyle.getFontIndex());
		Font plainFont = workbook.createFont();
		plainFont.setFontName(sourceFont.getFontName());
		plainFont.setFontHeight(sourceFont.getFontHeight());
		plainFont.setBoldweight(sourceFont.getBoldweight());
		plainFont.setColor(HSSFColor.BLACK.index);
		plainStyle.setFont(plainFont);
		plainStyles.put(styleKey, plainStyle);
		return plainStyle;
	}

	/**
	 * Pulls the report banner (the title rows and the "Voyages Completed between" row) back to the
	 * width of the table. setExcelMainHeader merges them across a fixed 26 + sub-slot columns, which
	 * was the old column count; with the utilization block gone the banner would otherwise run past
	 * the last column and hang over empty space.
	 */
	private void trimWprBannerToTableWidth(XSSFSheet excelSheet) {
		Row headerRow = excelSheet.getRow(3);
		if (headerRow == null) {
			return;
		}
		int lastColumn = headerRow.getLastCellNum() - 1;
		for (int rowIndex = 4; rowIndex <= 5; rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row != null && row.getLastCellNum() - 1 > lastColumn) {
				lastColumn = row.getLastCellNum() - 1;
			}
		}
		if (lastColumn < 0) {
			return;
		}

		List<CellRangeAddress> trimmedRegions = new ArrayList<CellRangeAddress>();
		for (int regionIndex = 0; regionIndex < excelSheet.getNumMergedRegions(); regionIndex++) {
			CellRangeAddress region = excelSheet.getMergedRegion(regionIndex);
			if (region.getFirstRow() <= 2 && region.getLastColumn() > lastColumn) {
				trimmedRegions.add(new CellRangeAddress(region.getFirstRow(), region.getLastRow(),
						region.getFirstColumn(), lastColumn));
			} else {
				trimmedRegions.add(region);
			}
		}
		for (int regionIndex = excelSheet.getNumMergedRegions() - 1; regionIndex >= 0; regionIndex--) {
			excelSheet.removeMergedRegion(regionIndex);
		}
		for (CellRangeAddress trimmedRegion : trimmedRegions) {
			excelSheet.addMergedRegion(trimmedRegion);
		}

		for (int rowIndex = 0; rowIndex <= 2; rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row == null) {
				continue;
			}
			for (int column = row.getLastCellNum() - 1; column > lastColumn; column--) {
				Cell cell = row.getCell(column);
				if (cell != null) {
					row.removeCell(cell);
				}
			}
		}
	}

	private void writeWprUtilizationValue(Row row, int columnIndex, XSSFCellStyle valueStyle, Double value) {
		Cell cell = row.createCell(columnIndex);
		if (valueStyle != null) {
			cell.setCellStyle(valueStyle);
		}
		if (value == null) {
			cell.setCellValue("");
			return;
		}
		cell.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell.setCellValue(value.doubleValue());
	}

	private WprCostBreakup getWprCostBreakup(Map<String, WprCostBreakup> costBreakupsByVoyage, String voyage) {
		if (voyage == null || voyage.trim().isEmpty()) {
			return new WprCostBreakup();
		}
		WprCostBreakup existingBreakup = costBreakupsByVoyage.get(voyage);
		if (existingBreakup != null) {
			return existingBreakup;
		}

		WprCostBreakup breakup = new WprCostBreakup();
		try {
			List<WprCostDtlBean> costDetails = weeklyPerformanceService.getVoyageCostDetail(voyage);
			if (costDetails != null) {
				for (WprCostDtlBean costDetail : costDetails) {
					String costType = costDetail.getCostType() == null ? "" : costDetail.getCostType().trim();
					if ("Charter Hire".equalsIgnoreCase(costType)) {
						breakup.charterCost += costDetail.getActual();
					} else if ("Bunker Cost".equalsIgnoreCase(costType)) {
						breakup.bunkerCost += costDetail.getActual();
					} else if ("EWRI".equalsIgnoreCase(costType)) {
						breakup.ewriCost += costDetail.getActual();
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		costBreakupsByVoyage.put(voyage, breakup);
		return breakup;
	}

	private boolean isWeeklyPerformanceDataRow(Row row) {
		Cell serialNumberCell = row.getCell(0);
		return serialNumberCell != null && serialNumberCell.getCellType() == Cell.CELL_TYPE_NUMERIC;
	}

	private double getWeeklyPerformanceCellNumber(Cell cell) {
		if (cell == null) {
			return 0.0;
		}
		if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
			return cell.getNumericCellValue();
		}
		try {
			return Double.parseDouble(getWeeklyPerformanceCellText(cell).replace(",", ""));
		} catch (NumberFormatException e) {
			return 0.0;
		}
	}

	private String getWeeklyPerformanceCellText(Cell cell) {
		if (cell == null) {
			return "";
		}
		if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
			return cell.getStringCellValue().trim();
		}
		if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
			return String.valueOf(cell.getNumericCellValue());
		}
		return "";
	}

	private void writeWprCostBreakupValues(Row row, int firstBreakupColumn, double[] values) {
		Cell styleSource = row.getCell(firstBreakupColumn - 1);
		for (int columnOffset = 0; columnOffset < values.length; columnOffset++) {
			Cell cell = row.createCell(firstBreakupColumn + columnOffset);
			if (styleSource != null) {
				cell.setCellStyle(styleSource.getCellStyle());
			}
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(values[columnOffset]);
		}
	}

	private void insertWeeklyPerformanceColumns(XSSFSheet excelSheet, int columnIndex, int columnCount) {
		List<CellRangeAddress> adjustedMergedRegions = new ArrayList<CellRangeAddress>();
		for (int regionIndex = 0; regionIndex < excelSheet.getNumMergedRegions(); regionIndex++) {
			CellRangeAddress region = excelSheet.getMergedRegion(regionIndex);
			int firstColumn = region.getFirstColumn();
			int lastColumn = region.getLastColumn();
			if (firstColumn >= columnIndex) {
				firstColumn += columnCount;
				lastColumn += columnCount;
			} else if (lastColumn >= columnIndex) {
				lastColumn += columnCount;
			}
			adjustedMergedRegions.add(new CellRangeAddress(region.getFirstRow(), region.getLastRow(), firstColumn, lastColumn));
		}
		for (int regionIndex = excelSheet.getNumMergedRegions() - 1; regionIndex >= 0; regionIndex--) {
			excelSheet.removeMergedRegion(regionIndex);
		}
		for (CellRangeAddress adjustedRegion : adjustedMergedRegions) {
			excelSheet.addMergedRegion(adjustedRegion);
		}

		for (int rowIndex = excelSheet.getFirstRowNum(); rowIndex <= excelSheet.getLastRowNum(); rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row == null || row.getLastCellNum() <= columnIndex) {
				continue;
			}
			for (int sourceColumn = row.getLastCellNum() - 1; sourceColumn >= columnIndex; sourceColumn--) {
				Cell sourceCell = row.getCell(sourceColumn);
				if (sourceCell == null) {
					continue;
				}
				Cell targetCell = row.getCell(sourceColumn + columnCount);
				if (targetCell != null) {
					row.removeCell(targetCell);
				}
				targetCell = row.createCell(sourceColumn + columnCount);
				copyWeeklyPerformanceCell(sourceCell, targetCell);
				row.removeCell(sourceCell);
			}
		}
	}

	private static class WprCostBreakup {
		private double charterCost;
		private double bunkerCost;
		private double ewriCost;
	}
	private void removeColumnFromWeeklyPerformanceSheet(XSSFSheet excelSheet, int columnIndex) {
		List<CellRangeAddress> adjustedMergedRegions = new ArrayList<CellRangeAddress>();
		for (int regionIndex = 0; regionIndex < excelSheet.getNumMergedRegions(); regionIndex++) {
			CellRangeAddress region = excelSheet.getMergedRegion(regionIndex);
			int firstColumn = region.getFirstColumn();
			int lastColumn = region.getLastColumn();
			if (firstColumn == columnIndex && lastColumn == columnIndex) {
				continue;
			}
			if (firstColumn > columnIndex) {
				firstColumn--;
				lastColumn--;
			} else if (lastColumn >= columnIndex) {
				lastColumn--;
			}
			if (firstColumn <= lastColumn) {
				adjustedMergedRegions.add(new CellRangeAddress(region.getFirstRow(), region.getLastRow(), firstColumn, lastColumn));
			}
		}
		for (int regionIndex = excelSheet.getNumMergedRegions() - 1; regionIndex >= 0; regionIndex--) {
			excelSheet.removeMergedRegion(regionIndex);
		}
		for (CellRangeAddress adjustedRegion : adjustedMergedRegions) {
			excelSheet.addMergedRegion(adjustedRegion);
		}
		for (int rowIndex = excelSheet.getFirstRowNum(); rowIndex <= excelSheet.getLastRowNum(); rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row == null || row.getLastCellNum() <= columnIndex) {
				continue;
			}
			for (int sourceColumn = columnIndex + 1; sourceColumn < row.getLastCellNum(); sourceColumn++) {
				Cell sourceCell = row.getCell(sourceColumn);
				Cell targetCell = row.getCell(sourceColumn - 1);
				if (targetCell != null) {
					row.removeCell(targetCell);
				}
				if (sourceCell != null) {
					targetCell = row.createCell(sourceColumn - 1);
					copyWeeklyPerformanceCell(sourceCell, targetCell);
					row.removeCell(sourceCell);
				}
			}
			// Nothing follows a trailing column, so the shift above leaves it standing. It has to
			// go as well, or the sheet keeps a header the caller asked to drop - which is what kept
			// "Final Remarks" on the sheet once the utilization columns after it were taken out.
			Cell trailingCell = row.getCell(columnIndex);
			if (trailingCell != null && columnIndex == row.getLastCellNum() - 1) {
				row.removeCell(trailingCell);
			}
		}
	}

	private void copyWeeklyPerformanceCell(Cell sourceCell, Cell targetCell) {
		targetCell.setCellStyle(sourceCell.getCellStyle());
		if (sourceCell.getHyperlink() != null) {
			targetCell.setHyperlink(sourceCell.getHyperlink());
		}
		switch (sourceCell.getCellType()) {
		case Cell.CELL_TYPE_BOOLEAN:
			targetCell.setCellValue(sourceCell.getBooleanCellValue());
			break;
		case Cell.CELL_TYPE_ERROR:
			targetCell.setCellErrorValue(sourceCell.getErrorCellValue());
			break;
		case Cell.CELL_TYPE_FORMULA:
			targetCell.setCellFormula(sourceCell.getCellFormula());
			break;
		case Cell.CELL_TYPE_NUMERIC:
			targetCell.setCellValue(sourceCell.getNumericCellValue());
			break;
		case Cell.CELL_TYPE_STRING:
			targetCell.setCellValue(sourceCell.getRichStringCellValue());
			break;
		default:
			break;
		}
	}
	/**
	 * Port rotation is the only free-text column, and a long voyage runs well past the width it is
	 * given, so the rest of the rotation was cut off. The cells now wrap and their rows go back to
	 * automatic height, which lets Excel lay the rotation out over two or three lines and fit the
	 * row around it. This is one pass over the rows re-using one cloned style per source style -
	 * unlike POI's autoSizeColumn, which re-renders every cell and costs far more on a long report.
	 */
	private void wrapWprPortRotationColumn(XSSFSheet excelSheet) {
		XSSFWorkbook workbook = excelSheet.getWorkbook();
		Map<String, XSSFCellStyle> wrappedStyles = new HashMap<String, XSSFCellStyle>();
		for (int rowIndex = 6; rowIndex <= excelSheet.getLastRowNum(); rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row == null || !isWeeklyPerformanceDataRow(row)) {
				continue;
			}
			Cell portRotationCell = row.getCell(4);
			if (portRotationCell == null) {
				continue;
			}
			XSSFCellStyle sourceStyle = (XSSFCellStyle) portRotationCell.getCellStyle();
			String styleKey = String.valueOf(sourceStyle.getIndex());
			XSSFCellStyle wrappedStyle = wrappedStyles.get(styleKey);
			if (wrappedStyle == null) {
				wrappedStyle = workbook.createCellStyle();
				wrappedStyle.cloneStyleFrom(sourceStyle);
				wrappedStyle.setWrapText(true);
				wrappedStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
				wrappedStyles.put(styleKey, wrappedStyle);
			}
			portRotationCell.setCellStyle(wrappedStyle);
			// -1 puts the row back on automatic height; a fixed height would clip the wrapped lines
			row.setHeight((short) -1);
		}
	}

	/**
	 * Aligns the figures: counts, days and percentages read better centred under their centred
	 * headings, while money stays right-aligned so the amounts line up on their digits. The money
	 * block runs from REVENUE to P&L, found by heading rather than by a hard-coded index, since the
	 * columns before it shift with the number of sub-slots. Styles are cloned once per source style
	 * and alignment, so this is a single walk over the rows and the workbook does not end up
	 * carrying a style per cell.
	 */
	private void alignWprNumberCells(XSSFSheet excelSheet) {
		Row headerRow = excelSheet.getRow(3);
		int firstAmountColumn = findWprHeaderColumn(headerRow, "REVENUE");
		int lastAmountColumn = findWprHeaderColumn(headerRow, "P&L");
		if (firstAmountColumn < 0 || lastAmountColumn < firstAmountColumn) {
			// headings not where they are expected - leave every cell as the builder wrote it
			return;
		}

		XSSFWorkbook workbook = excelSheet.getWorkbook();
		// Amounts read with thousands separators and two decimals throughout, so 722440 shows as
		// 722,440.00 and 228602.12 as 228,602.12. The "up to two decimals" form left whole amounts
		// with a decimal point and nothing after it.
		short amountFormat = workbook.createDataFormat().getFormat("#,##0.00");
		Map<String, XSSFCellStyle> alignedStyles = new HashMap<String, XSSFCellStyle>();
		for (int rowIndex = 6; rowIndex <= excelSheet.getLastRowNum(); rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row == null) {
				continue;
			}
			for (int columnIndex = 0; columnIndex < row.getLastCellNum(); columnIndex++) {
				Cell cell = row.getCell(columnIndex);
				if (cell == null || cell.getCellType() != Cell.CELL_TYPE_NUMERIC) {
					continue;
				}
				boolean isAmount = columnIndex >= firstAmountColumn && columnIndex <= lastAmountColumn;
				short alignment = isAmount ? XSSFCellStyle.ALIGN_RIGHT : XSSFCellStyle.ALIGN_CENTER;
				XSSFCellStyle sourceStyle = (XSSFCellStyle) cell.getCellStyle();
				if (sourceStyle.getAlignment() == alignment
						&& (!isAmount || sourceStyle.getDataFormat() == amountFormat)) {
					continue;
				}
				String styleKey = sourceStyle.getIndex() + "-" + alignment;
				XSSFCellStyle alignedStyle = alignedStyles.get(styleKey);
				if (alignedStyle == null) {
					alignedStyle = workbook.createCellStyle();
					alignedStyle.cloneStyleFrom(sourceStyle);
					alignedStyle.setAlignment(alignment);
					if (isAmount) {
						alignedStyle.setDataFormat(amountFormat);
					}
					alignedStyles.put(styleKey, alignedStyle);
				}
				cell.setCellStyle(alignedStyle);
			}
		}
	}

	/**
	 * Completion dates the way ops read them: 3 - Aug - 2026. The row builders write whatever the
	 * query handed them, so the column is reformatted here instead of in each builder. Anything that
	 * does not parse as a date is left exactly as it was.
	 */
	private void formatWprCompletionDates(XSSFSheet excelSheet) {
		int dateColumn = findWprHeaderColumn(excelSheet.getRow(3), "Completion Date");
		if (dateColumn < 0) {
			return;
		}
		String[] sourcePatterns = { "yyyy-MM-dd", "dd/MM/yyyy", "dd-MM-yyyy", "yyyy/MM/dd" };
		SimpleDateFormat[] sourceFormats = new SimpleDateFormat[sourcePatterns.length];
		for (int index = 0; index < sourcePatterns.length; index++) {
			sourceFormats[index] = new SimpleDateFormat(sourcePatterns[index], Locale.ENGLISH);
			sourceFormats[index].setLenient(false);
		}
		SimpleDateFormat displayFormat = new SimpleDateFormat("d - MMM - yyyy", Locale.ENGLISH);

		for (int rowIndex = 6; rowIndex <= excelSheet.getLastRowNum(); rowIndex++) {
			Row row = excelSheet.getRow(rowIndex);
			if (row == null) {
				continue;
			}
			Cell dateCell = row.getCell(dateColumn);
			if (dateCell == null || dateCell.getCellType() != Cell.CELL_TYPE_STRING) {
				continue;
			}
			String completionDate = dateCell.getStringCellValue().trim();
			if (completionDate.isEmpty()) {
				continue;
			}
			for (SimpleDateFormat sourceFormat : sourceFormats) {
				try {
					Date parsedDate = sourceFormat.parse(completionDate);
					dateCell.setCellValue(displayFormat.format(parsedDate));
					break;
				} catch (ParseException e) {
					// not this pattern; try the next one and leave anything unknown untouched
				}
			}
		}
	}

	/**
	 * One typeface across the sheet. The builders mix Arial and Calibri depending on which style a
	 * cell picked up; renaming the workbook's fonts in place touches a handful of objects instead of
	 * every cell, and every style pointing at them follows. Runs last, so fonts created by the
	 * earlier passes are included.
	 */
	private void applyWprCalibriFont(XSSFWorkbook workbook) {
		short fontCount = workbook.getNumberOfFonts();
		for (short fontIndex = 0; fontIndex < fontCount; fontIndex++) {
			Font font = workbook.getFontAt(fontIndex);
			if (font != null && !"Calibri".equalsIgnoreCase(font.getFontName())) {
				font.setFontName("Calibri");
			}
		}
	}

	private int findWprHeaderColumn(Row headerRow, String heading) {
		if (headerRow == null) {
			return -1;
		}
		for (int columnIndex = 0; columnIndex < headerRow.getLastCellNum(); columnIndex++) {
			if (heading.equalsIgnoreCase(getWeeklyPerformanceCellText(headerRow.getCell(columnIndex)))) {
				return columnIndex;
			}
		}
		return -1;
	}

	private void applyWeeklyPerformanceSheetLayout(XSSFSheet excelSheet, int subSlotCount) {
		int totalTeusColumn = 6 + subSlotCount;
		excelSheet.createFreezePane(0, 6);
		excelSheet.setDisplayGridlines(false);
		excelSheet.setAutobreaks(true);
		excelSheet.setFitToPage(true);
		excelSheet.getPrintSetup().setLandscape(true);
		excelSheet.getPrintSetup().setFitWidth((short) 1);
		excelSheet.setDefaultRowHeightInPoints((short) 18);

		excelSheet.setColumnWidth(0, 8 * 256);
		excelSheet.setColumnWidth(1, 14 * 256);
		excelSheet.setColumnWidth(2, 20 * 256);
		excelSheet.setColumnWidth(3, 16 * 256);
		// Port rotation: rotations run to about 90 characters, so this width plus the wrapping in
		// wrapWprPortRotationColumn keeps even the longest one to two lines.
		excelSheet.setColumnWidth(4, 48 * 256);
		excelSheet.setColumnWidth(5, 16 * 256);
		for (int column = 6; column < totalTeusColumn; column++) {
			excelSheet.setColumnWidth(column, 14 * 256);
		}
		for (int column = totalTeusColumn; column <= totalTeusColumn + 10; column++) {
			excelSheet.setColumnWidth(column, 15 * 256);
		}
		for (int column = totalTeusColumn + 11; column <= totalTeusColumn + 18; column++) {
			excelSheet.setColumnWidth(column, 10 * 256);
		}
	}
	
	// Pending WPR 
	
	public void excellExportPendingWpr(List<WeeklyPerformanceBean> ob,List<WeeklyPerformanceBean> tp, String filePath, WeeklyPerformanceBean weeklyPerformanceBeanObj, String weekDate,
			String companyCode, WeeklyPerformanceBean weeklyPerformanceBeanReqObj, String fileName,String voyageStr,WeeklyPerformanceResultBean resBeanReviewed) {
		FileInputStream fileInputStream = null;

		try {
			List<SelectivityBean> obSubSlotList = new ArrayList<>(); 
			
		     obSubSlotList = weeklyPerformanceService.getSubslotList(voyageStr);
			
			//List<Map<String,Object>> provDetails = weeklyPerformanceService.getProvDetailsBreakUp(obVoyList);
//			List<SelectivityBean> tpSubSlotList = weeklyPerformanceService.getSubslotList(obVoyList);
//			Map  voyAmount = unbilledFreightAmountByVoyage(obVoyList);
		    String obVoyList = "";
		    for(int i=0;i<ob.size();i++){
					obVoyList = obVoyList.isEmpty()? ob.get(i).getVOYAGE_ID() : obVoyList+","+ob.get(i).getVOYAGE_ID();
			}
		     
			Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
			
			Map  dirUtiLeg = weeklyPerformanceService.getDirectionUtilization_leg_wise();
			
			Map  wgtDirUtiLeg = weeklyPerformanceService.getWgtDirectionUtilization_leg_wise();
			
			List<Map<String,Object>>  utilzBreakupDtl = weeklyPerformanceService.getutilizationBreakup(obVoyList);
			
//			Map  voyAmountPOL = weeklyPerformanceService.getProvFrtInvAmtPOLWise();
			// Blank workbook
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			/*
			 * XSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style1.setFillForegroundColor(new XSSFColor(new java.awt.Color(64, 249, 249)));
			my_style1.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font2 = workbook.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Weekly Performance");
			XSSFSheet utiAllDetaSheet = workbook.createSheet("Utilization_Allocation details");
			//XSSFSheet Provisional_Details_sheet = workbook.createSheet("Provisional Details");
			// set main header
			setExcelMainHeaderPending(excelSheet, my_style, weeklyPerformanceBeanObj, my_style1,obSubSlotList);
			setExcelMainHeaderUtilizeDetails(utiAllDetaSheet, my_style, weeklyPerformanceBeanObj, my_style1);
			// setExcelMainHeader1(excelSheet, my_style1);
			// set header
			setExcelHeaderPendingWpr(excelSheet, my_style1,obSubSlotList);
			setExcelHeaderUtilizeDetails(utiAllDetaSheet, my_style1);

			// set Data
			setExcelRowsPendingWpr(workbook, excelSheet, obSubSlotList,ob,tp, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7,voyAmount,dirUtiLeg,wgtDirUtiLeg,resBeanReviewed ,weeklyPerformanceBeanReqObj);
			setExcelRowsUtilizeDetails(workbook, utiAllDetaSheet,utilzBreakupDtl, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7);

			//Provisional_Details_sheet.autoSizeColumn(3);
			

			writeExcel(workbook, filePath, fileName);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}
	
    // End Pending WPR  
	
	
	// start pending WPR rows
	

	private void setExcelRowsPendingWpr(XSSFWorkbook workbook, XSSFSheet excelSheet,List<SelectivityBean> subslotList, List<WeeklyPerformanceBean> objWeeklyPerformance,List<WeeklyPerformanceBean> TPdetails, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7,Map voyAmount,Map dirUti,Map wgtDirUtiLeg, WeeklyPerformanceResultBean resBeanReviewed ,WeeklyPerformanceBean weeklyPerformanceBeanReqObj) {
		// TODO Auto-generated method stub
		int record = 6, sno = 1;
//		String companyCodeXl = "",thirdParty="";


		XSSFCellStyle tmp_my_style2 = workbook.createCellStyle();
		tmp_my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		tmp_my_style2.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style2.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		XSSFCellStyle tmp_my_style3 = workbook.createCellStyle();
		tmp_my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		tmp_my_style3.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style3.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font fonts = workbook.createFont();

		fonts.setFontName("Arial");
		fonts.setFontHeight((short) 200);
		fonts.setColor(HSSFColor.RED.index);
		fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
		// font3.setfonts
		fonts.setFontHeightInPoints((short) 12);
		tmp_my_style3.setFont(fonts);

		/**
		 * Style For Focus on differentiate Income or Expenses
		 */
		XSSFCellStyle tmp_my_style4 = workbook.createCellStyle();
		tmp_my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		tmp_my_style4.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font2 = workbook.createFont();

		font2.setFontName("Arial");
		font2.setFontHeight((short) 200);
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font2.setFontHeightInPoints((short) 10);
		tmp_my_style4.setFont(font2);

		/**
		 * Style For Focus on differentiate Income or Expenses
		 */
		XSSFCellStyle tmp_my_style5 = workbook.createCellStyle();
		tmp_my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		tmp_my_style5.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style5.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font3 = workbook.createFont();

		font3.setFontName("Arial");
		font3.setFontHeight((short) 200);
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font3.setFontHeightInPoints((short) 10);
		tmp_my_style5.setFont(font3);
		
		XSSFCellStyle tmp_my_style6 = workbook.createCellStyle();
		tmp_my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		tmp_my_style6.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style6.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font6 = workbook.createFont();

		font6.setFontName("Arial");
		font6.setFontHeight((short) 200);
		font6.setColor(HSSFColor.BLACK.index);
		font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
		// font3.setfonts
		font6.setFontHeightInPoints((short) 12);
		tmp_my_style6.setFont(font6);

		XSSFCellStyle tmp_my_style7 = workbook.createCellStyle();
		tmp_my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		tmp_my_style7.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style7.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font7 = workbook.createFont();

		font7.setFontName("Arial");
		font7.setFontHeight((short) 200);
		font7.setColor(HSSFColor.BLACK.index);
		font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
		// font3.setfonts
		font7.setFontHeightInPoints((short) 10);
		tmp_my_style7.setFont(font7);
		
		XSSFCellStyle tmp_my_style5_prov_amt = workbook.createCellStyle();
		tmp_my_style5_prov_amt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		tmp_my_style5_prov_amt.setFillForegroundColor(IndexedColors.CORNFLOWER_BLUE .getIndex());
		tmp_my_style5_prov_amt.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font3provamt = workbook.createFont();

		font3provamt.setFontName("Arial");
		font3provamt.setFontHeight((short) 200);
		font3provamt.setColor(HSSFColor.BLACK.index);
		font3provamt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font3provamt.setFontHeightInPoints((short) 10);
		tmp_my_style5_prov_amt.setFont(font3provamt);
		try {
			int j = 5;
			int teusTotalCellPosition=5;
			double performa = 0;
			double performed = 0;
			double teus = 0;
			double revenue = 0;
			double cost = 0;
			double pl = 0;
			double provAmount = 0;
			double provcost = 0;
			double totRevAmount = 0;
			double totRevAmountTotal = 0;
			double performaTotal = 0;
			double performedTotal = 0;
			double teusTotal = 0;
			double revenueTotal = 0;
			double costTotal = 0;
			double plTotal = 0;
			double provAmountTotal = 0;
			double provcostTotal = 0;
			double totCostAmount=0,totCostAmountTotal=0;
			DecimalFormat df = new DecimalFormat("##.00");
			int indexValue = 0;
			DataFormat df1 = workbook.createDataFormat();
			// my_style7.setDataFormat(df1.getFormat("$#,#0"));
			excelSheet.addMergedRegion(new CellRangeAddress(record, (short) record, 0, (short) 10));
			
			if(objWeeklyPerformance!=null && objWeeklyPerformance.size()>0){
			Row row3 = excelSheet.createRow((short) record++);
			Cell cell2 = row3.createCell((short) 0);
			cell2.setCellStyle(my_style3);
			cell2.setCellValue("Marsa Ocean - Own");
			performa = 0;
			performed = 0;
			teus = 0;
			revenue = 0;
			cost = 0;
			pl = 0;
			for(WeeklyPerformanceBean objWeeklyPerformances : objWeeklyPerformance){
				
				Row row2 = excelSheet.createRow((short) record++);
				Cell cell1 = row2.createCell((short) 0);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style2);
				}else{
					cell1.setCellStyle(my_style2);					
				}
				cell1.setCellValue(sno++);

				cell1 = row2.createCell((short) 1);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getSECTOR_ID());

				cell1 = row2.createCell((short) 2);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getVesselName());

				cell1 = row2.createCell((short) 3);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getVOYAGE_ID());

				cell1 = row2.createCell((short) 4);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getPORT_ROTATION());
				
				cell1 = row2.createCell((short) 5);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getCOMPLETION_DATE());

				int colCount = 6;
				int slotTotalTeus = 0;
				for(int k=0;k<subslotList.size();k++){
					cell1 = row2.createCell((short) colCount);
					if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
						cell1.setCellStyle(tmp_my_style5);
					}else{
						cell1.setCellStyle(my_style5);					
					}
					int val = 0; 
			
						val = weeklyPerformanceService.getReviewedSubslotTeusPendingWpr(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getText(),weeklyPerformanceBeanReqObj.getWeek(),weeklyPerformanceBeanReqObj.getYear()) ;						
				
					System.out.println("Voyage-"+objWeeklyPerformances.getVOYAGE_ID()+"-Subslot-"+subslotList.get(k).getId()+"-Val-"+val);
					cell1.setCellValue(val);
					slotTotalTeus = val+slotTotalTeus;
					colCount++;
				}
				
				cell1 = row2.createCell((short) colCount);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
//				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getTEUS()));
//				teus = teus + Double.parseDouble(objWeeklyPerformances.getTEUS());
//				teusTotal = teusTotal + Double.parseDouble(objWeeklyPerformances.getTEUS());
				cell1.setCellValue(Double.parseDouble(slotTotalTeus+""));
				teus = teus + Double.parseDouble(slotTotalTeus+"");
				teusTotal = teusTotal + Double.parseDouble(slotTotalTeus+"");
				teusTotalCellPosition= colCount;
				
				cell1 = row2.createCell((short) colCount+1);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPROFORMA()));
				performa = performa + Double.parseDouble(objWeeklyPerformances.getPROFORMA());
				performaTotal += Double.parseDouble(objWeeklyPerformances.getPROFORMA());

				cell1 = row2.createCell((short) colCount+2);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPERFORMED()));
				performed = performed + Double.parseDouble(objWeeklyPerformances.getPERFORMED());
				performedTotal = performedTotal + Double.parseDouble(objWeeklyPerformances.getPERFORMED());
				
				cell1 = row2.createCell((short) colCount+3);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getRevenue()));
				revenue = revenue + Double.parseDouble(objWeeklyPerformances.getRevenue());
				revenueTotal = revenueTotal + Double.parseDouble(objWeeklyPerformances.getRevenue());

				cell1 = row2.createCell((short) colCount+4);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getCost()));
				cost = cost + Double.parseDouble(objWeeklyPerformances.getCost());
				costTotal = costTotal + Double.parseDouble(objWeeklyPerformances.getCost());

				cell1 = row2.createCell((short) colCount+5);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5_prov_amt);
				}else{
					cell1.setCellStyle(tmp_my_style5_prov_amt);					
				}
				String amt =  "0";
				//if(resBeanReviewed.getIsReviewed()){
					amt = objWeeklyPerformances.getProvisionalRevenue()+"";
			/*	}else{
					amt = (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());					
				}*/
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
				provAmount = provAmount + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
				provAmountTotal = provAmountTotal + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
				
				cell1 = row2.createCell((short) colCount+6);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				String prvcst =  "0";
				if(resBeanReviewed.getIsReviewed()){
					prvcst = objWeeklyPerformances.getProvisionalCost()+"";
				}else{
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(objWeeklyPerformances.getProvisionalCost());
				provcost = provcost + Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst); 
				provcostTotal = provcostTotal +  Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst);

				
				
				cell1 = row2.createCell((short) colCount+7);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				totRevAmount = totRevAmount + ((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				totRevAmountTotal = totRevAmountTotal + ((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				
				
				
				cell1 = row2.createCell((short) colCount+8);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(objWeeklyPerformances.getCost())+ (Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst)) ));
				totCostAmount = totCostAmount + (Double.parseDouble( objWeeklyPerformances.getCost()) +Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst) );
				totCostAmountTotal = totCostAmountTotal + (Double.parseDouble(objWeeklyPerformances.getCost())+Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst));
				
				
				
				cell1 = row2.createCell((short) colCount+9);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				
				
					/*cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss())   );
					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())   );
					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())  );
					*/

					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt) - (objWeeklyPerformances.getProvisionalCost()) );
					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );
					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble(amt==null || amt.isEmpty() ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );
					cell1 = row2.createCell((short) colCount+10);
					amt =  "0";
					amt = (String) dirUti.get(objWeeklyPerformances.getVOYAGE_ID());
					String wgtUti = (String) wgtDirUtiLeg.get(objWeeklyPerformances.getVOYAGE_ID());
					
					
					if ( (amt == null || amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty()) ) {
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
					} else if( (amt == null || amt.isEmpty()) && (wgtUti != null && !wgtUti.isEmpty()) ) {
						String all[]=wgtUti.split("-");
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[0])+"%");
						
						cell1 = row2.createCell((short) colCount+12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1])+"%");
						
						cell1 = row2.createCell((short) colCount+14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2])+"%");
						
						cell1 = row2.createCell((short) colCount+16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3])+"%");
					} else if( (amt != null && !amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty()) ) {
						String all[]=amt.split("-");
						cell1.setCellValue(Double.parseDouble(all[0])+"%");
						
						cell1 = row2.createCell((short) colCount+11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1])+"%");
						
						cell1 = row2.createCell((short) colCount+13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2])+"%");
						
						cell1 = row2.createCell((short) colCount+15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3])+"%");
						
						cell1 = row2.createCell((short) colCount+17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
					} else if( amt != null && !amt.isEmpty() && wgtUti != null && !wgtUti.isEmpty() ) {
						String all[] = amt.split("-");
						String allwgt[] = wgtUti.split("-");
						cell1.setCellValue(Double.parseDouble(all[0])+"%");
						
						cell1 = row2.createCell((short) colCount+11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[0])+"%");
						
						cell1 = row2.createCell((short) colCount+12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1])+"%");
						
						cell1 = row2.createCell((short) colCount+13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[1])+"%");
						
						cell1 = row2.createCell((short) colCount+14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2])+"%");
						
						cell1 = row2.createCell((short) colCount+15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[2])+"%");
						
						cell1 = row2.createCell((short) colCount+16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3])+"%");
						
						cell1 = row2.createCell((short) colCount+17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[3])+"%");
					}
				
					
					
				j = j + 1;
				
			}
			indexValue = record++;
			Row row5 = excelSheet.createRow((short) indexValue);
			excelSheet.addMergedRegion(new CellRangeAddress(indexValue, (short) indexValue, 0, (short) 5));
			Cell cell3 = row5.createCell((short) 0);
			cell3.setCellStyle(my_style7);
			cell3.setCellValue("Total");
			
			cell3 = row5.createCell((short) teusTotalCellPosition);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(teus);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+1);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(performa);
			
    		cell3 = row5.createCell((short) teusTotalCellPosition+2);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(performed);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+3);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(revenue);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+4);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(cost);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+5);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(provAmount);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+6);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(provcost);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+7);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(totRevAmount);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+8);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(totCostAmount);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+9);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(pl);
			
			}
			if(TPdetails!=null && TPdetails.size()>0){
			
			excelSheet.addMergedRegion(new CellRangeAddress(record, (short) record, 0, (short) 10));
			Row row4 = excelSheet.createRow((short) record++);
			Cell cell0 = row4.createCell((short) 0);
			cell0.setCellStyle(my_style3);
			cell0.setCellValue(" Third Party");
			performa = 0;
			performed = 0;
			teus = 0;
			revenue = 0;
			cost = 0;
			provcost = 0;
			pl = 0;
			provAmount=0;
			totRevAmount = 0;
			totCostAmount = 0;
			Map  voyAmountPOL = weeklyPerformanceService.getProvFrtInvAmtPOLWise();

			for(WeeklyPerformanceBean objWeeklyPerformances : TPdetails){
//				excelSheet.addMergedRegion(new CellRangeAddress(j, (short) j, 0, (short) 4));
//				excelSheet.addMergedRegion(new CellRangeAddress(j, (short) j, 0, (short) 10));
//				
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style2);
				}else{
					cell1.setCellStyle(my_style2);					
				}
				cell1.setCellValue(sno++);

				cell1 = row1.createCell((short) 1);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getSECTOR_ID());

				cell1 = row1.createCell((short) 2);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getVesselName());

				cell1 = row1.createCell((short) 3);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getVOYAGE_ID());

				cell1 = row1.createCell((short) 4);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getPORT_ROTATION());
				
			   cell1 = row1.createCell((short) 5);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getCOMPLETION_DATE());

				int colCount = 6;
				int slotTotalTeus = 0;
				for(int k=0;k<subslotList.size();k++){
					cell1 = row1.createCell((short) colCount);
					if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
						cell1.setCellStyle(tmp_my_style5);
					}else{
						cell1.setCellStyle(my_style5);					
					}
					
					int val = 0; 
					
						
							val = weeklyPerformanceService.getReviewedSubslotTeusPendingWpr(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getText(),weeklyPerformanceBeanReqObj.getWeek(),weeklyPerformanceBeanReqObj.getYear()) ;						
					
				
					
					System.out.println("Voyage-"+objWeeklyPerformances.getVOYAGE_ID()+"-Subslot-"+subslotList.get(k).getId()+"-Val-"+val);
					cell1.setCellValue(val);
					slotTotalTeus = val+slotTotalTeus;
					colCount++;
				}
				
				cell1 = row1.createCell((short) colCount);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getTEUS()));
//				teus = teus + Double.parseDouble(objWeeklyPerformances.getTEUS());
//				teusTotal = teusTotal + Double.parseDouble(objWeeklyPerformances.getTEUS());
				cell1.setCellValue(Double.parseDouble(slotTotalTeus+""));
				teus = teus + Double.parseDouble(slotTotalTeus+"");
				teusTotal = teusTotal + Double.parseDouble(slotTotalTeus+"");
				teusTotalCellPosition= colCount;
				
				cell1 = row1.createCell((short) colCount+1);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPROFORMA()));
				performa = performa + Double.parseDouble(objWeeklyPerformances.getPROFORMA());
				performaTotal += Double.parseDouble(objWeeklyPerformances.getPROFORMA());

				cell1 = row1.createCell((short) colCount+2);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPERFORMED()));
				performed = performed + Double.parseDouble(objWeeklyPerformances.getPERFORMED());
				performedTotal = performedTotal + Double.parseDouble(objWeeklyPerformances.getPERFORMED());

				cell1 = row1.createCell((short) colCount+3);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getRevenue()));
				revenue = revenue + Double.parseDouble(objWeeklyPerformances.getRevenue());
				revenueTotal = revenueTotal + Double.parseDouble(objWeeklyPerformances.getRevenue());

				cell1 = row1.createCell((short) colCount+4);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getCost()));
				cost = cost + Double.parseDouble(objWeeklyPerformances.getCost());
				costTotal = costTotal + Double.parseDouble(objWeeklyPerformances.getCost());

				cell1 = row1.createCell((short) colCount+5);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5_prov_amt);
				}else{
					cell1.setCellStyle(tmp_my_style5_prov_amt);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				
				String amt = "",voyage="";
				
						amt = objWeeklyPerformances.getProvisionalRevenue()+"";
					
			
//				String amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
				cell1.setCellValue(Double.parseDouble(amt==null ? "0" : amt));
				provAmount = provAmount + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
				provAmountTotal = provAmountTotal + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
						
				cell1 = row1.createCell((short) colCount+6);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				String prvcst =  "0";
			
					prvcst = objWeeklyPerformances.getProvisionalCost()+"";
				
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(objWeeklyPerformances.getProvisionalCost());
				provcost = provcost +Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst); 
				provcostTotal = provcostTotal +  Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst);
				
				cell1 = row1.createCell((short) colCount+7);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				totRevAmount = totRevAmount + ((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				totRevAmountTotal = totRevAmountTotal + ((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				
				
				cell1 = row1.createCell((short) colCount+8);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(objWeeklyPerformances.getCost())+ (Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst)) ));
				totCostAmount = totCostAmount + (Double.parseDouble( objWeeklyPerformances.getCost()) +Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst) );
				totCostAmountTotal = totCostAmountTotal + (Double.parseDouble( objWeeklyPerformances.getCost()) +Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst) );
				
				cell1 = row1.createCell((short) colCount+9);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				if(resBeanReviewed.getIsReviewed()){
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss())   );
					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())   );
					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())  );

				}else{
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt) - (objWeeklyPerformances.getProvisionalCost()) );
					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );
					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble(amt==null || amt.isEmpty() ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );

				}
				
				amt = "";voyage="";
				if(!objWeeklyPerformances.getVOYAGE_ID().equals(voyage)){
					voyage = objWeeklyPerformances.getVOYAGE_ID();
//					if(resBeanReviewed.getIsReviewed()){
//						amt = objWeeklyPerformances.getProvisionalRevenue()+"";
//					}else{
					cell1 = row1.createCell((short) colCount+10);

					amt = (String) dirUti.get(objWeeklyPerformances.getVOYAGE_ID());
					String wgtUti = (String) wgtDirUtiLeg.get(objWeeklyPerformances.getVOYAGE_ID());

					if ((amt == null || amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty())) {
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

					} else if ((amt == null || amt.isEmpty()) && (wgtUti != null && !wgtUti.isEmpty())) {
						String all[] = wgtUti.split("-");
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[0])+"%");

						cell1 = row1.createCell((short) colCount + 12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1])+"%");

						cell1 = row1.createCell((short) colCount + 14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2])+"%");

						cell1 = row1.createCell((short) colCount + 16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3]));
					} else if ((amt != null && !amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty())) {
						String all[] = amt.split("-");
						cell1.setCellValue(Double.parseDouble(all[0])+"%");

						cell1 = row1.createCell((short) colCount + 11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1])+"%");

						cell1 = row1.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2])+"%");

						cell1 = row1.createCell((short) colCount + 15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3])+"%");

						cell1 = row1.createCell((short) colCount + 17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
					} else if (amt != null && !amt.isEmpty() && wgtUti != null && !wgtUti.isEmpty()) {
						String all[] = amt.split("-");
						String allwgt[] = wgtUti.split("-");
						cell1.setCellValue(Double.parseDouble(all[0])+"%");

						cell1 = row1.createCell((short) colCount + 11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[0])+"%");

						cell1 = row1.createCell((short) colCount + 12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1])+"%");

						cell1 = row1.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[1])+"%");

						cell1 = row1.createCell((short) colCount + 14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2])+"%");

						cell1 = row1.createCell((short) colCount + 15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[2])+"%");

						cell1 = row1.createCell((short) colCount + 16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3])+"%");

						cell1 = row1.createCell((short) colCount + 17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[3])+"%");
					}
				
//						amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
//					}
				}
//				String amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
//				cell1.setCellValue(Double.parseDouble(amt==null ? "0" : amt));
				
				
			}
			 indexValue = record++;
			Row row51 = excelSheet.createRow((short) indexValue);
			excelSheet.addMergedRegion(new CellRangeAddress(indexValue, (short) indexValue, 0, (short) 5));
			Cell cell33 = row51.createCell((short) 0);
			cell33.setCellStyle(my_style7);
			cell33.setCellValue("Total");
			
			cell33 = row51.createCell((short) teusTotalCellPosition);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(teus);
			
		    cell33 = row51.createCell((short) teusTotalCellPosition+1);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(performa);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+2);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(performed);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+3);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(revenue);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+4);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(cost);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+5);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(provAmount);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+6);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(provcost);
			
			
			cell33 = row51.createCell((short) teusTotalCellPosition+7);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(totRevAmount);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+8);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(totCostAmount);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+9);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(pl);

			}
			Row row6 = excelSheet.createRow((short) indexValue + 1);
			excelSheet.addMergedRegion(new CellRangeAddress(indexValue + 1, (short) indexValue + 1, 0, (short) 5));
			Cell cell4 = row6.createCell((short) 0);
			cell4.setCellStyle(my_style7);
			cell4.setCellValue("Grand Total");
			
			cell4 = row6.createCell((short) teusTotalCellPosition);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(teusTotal);
			
		 	cell4 = row6.createCell((short) teusTotalCellPosition+1);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(performaTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+2);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(performedTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+3);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(revenueTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+4);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(costTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+5);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(provAmountTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+6);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(provcostTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+7);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(totRevAmountTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+8);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(totCostAmountTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+9);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(plTotal);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	// end pending WPR rows

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet,List<SelectivityBean> subslotList, List<WeeklyPerformanceBean> objWeeklyPerformance,List<WeeklyPerformanceBean> TPdetails, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7,Map voyAmount,Map dirUti,Map wgtDirUtiLeg,WeeklyPerformanceResultBean resBeanReviewed ,WeeklyPerformanceBean weeklyPerformanceBeanReqObj) {
		// TODO Auto-generated method stub
		int record = 6, sno = 1;
		String companyCodeXl = "",thirdParty="";


		XSSFCellStyle tmp_my_style2 = workbook.createCellStyle();
		tmp_my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		XSSFCellStyle tmp_my_style3 = workbook.createCellStyle();
		tmp_my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		Font fonts = workbook.createFont();

		fonts.setFontName("Arial");
		fonts.setFontHeight((short) 200);
		fonts.setColor(HSSFColor.RED.index);
		fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
		// font3.setfonts
		fonts.setFontHeightInPoints((short) 12);
		tmp_my_style3.setFont(fonts);

		/**
		 * Style For Focus on differentiate Income or Expenses
		 */
		XSSFCellStyle tmp_my_style4 = workbook.createCellStyle();
		tmp_my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		Font font2 = workbook.createFont();

		font2.setFontName("Arial");
		font2.setFontHeight((short) 200);
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font2.setFontHeightInPoints((short) 10);
		tmp_my_style4.setFont(font2);

		/**
		 * Style For Focus on differentiate Income or Expenses
		 */
		XSSFCellStyle tmp_my_style5 = workbook.createCellStyle();
		tmp_my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		Font font3 = workbook.createFont();

		font3.setFontName("Arial");
		font3.setFontHeight((short) 200);
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font3.setFontHeightInPoints((short) 10);
		tmp_my_style5.setFont(font3);
		
		XSSFCellStyle tmp_my_style6 = workbook.createCellStyle();
		tmp_my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		Font font6 = workbook.createFont();

		font6.setFontName("Arial");
		font6.setFontHeight((short) 200);
		font6.setColor(HSSFColor.BLACK.index);
		font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
		// font3.setfonts
		font6.setFontHeightInPoints((short) 12);
		tmp_my_style6.setFont(font6);

		XSSFCellStyle tmp_my_style7 = workbook.createCellStyle();
		tmp_my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		Font font7 = workbook.createFont();

		font7.setFontName("Arial");
		font7.setFontHeight((short) 200);
		font7.setColor(HSSFColor.BLACK.index);
		font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
		// font3.setfonts
		font7.setFontHeightInPoints((short) 10);
		tmp_my_style7.setFont(font7);
		
		XSSFCellStyle tmp_my_style5_prov_amt = workbook.createCellStyle();
		tmp_my_style5_prov_amt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		tmp_my_style5_prov_amt.setFillForegroundColor(IndexedColors.CORNFLOWER_BLUE .getIndex());
		tmp_my_style5_prov_amt.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font3provamt = workbook.createFont();

		font3provamt.setFontName("Arial");
		font3provamt.setFontHeight((short) 200);
		font3provamt.setColor(HSSFColor.BLACK.index);
		font3provamt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font3provamt.setFontHeightInPoints((short) 10);
		tmp_my_style5_prov_amt.setFont(font3provamt);
		try {
			int j = 5;
			int teusTotalCellPosition=5;
			double performa = 0;
			double performed = 0;
			double teus = 0;
			double revenue = 0;
			double cost = 0;
			double pl = 0;
			double provAmount = 0;
			double provcost = 0;
			double totRevAmount = 0;
			double totRevAmountTotal = 0;
			double performaTotal = 0;
			double performedTotal = 0;
			double teusTotal = 0;
			double revenueTotal = 0;
			double costTotal = 0;
			double plTotal = 0;
			double provAmountTotal = 0;
			double provcostTotal = 0;
			double totCostAmount=0,totCostAmountTotal=0;
			DecimalFormat df = new DecimalFormat("##.00");
			int indexValue = 0;
			DataFormat df1 = workbook.createDataFormat();
			// my_style7.setDataFormat(df1.getFormat("$#,#0"));
			excelSheet.addMergedRegion(new CellRangeAddress(record, (short) record, 0, (short) 10));
			
			if(objWeeklyPerformance!=null && objWeeklyPerformance.size()>0){
			Row row3 = excelSheet.createRow((short) record++);
			Cell cell2 = row3.createCell((short) 0);
			cell2.setCellStyle(my_style3);
			cell2.setCellValue("Marsa Ocean - Own");
			performa = 0;
			performed = 0;
			teus = 0;
			revenue = 0;
			cost = 0;
			pl = 0;
			for(WeeklyPerformanceBean objWeeklyPerformances : objWeeklyPerformance){
				
				Row row2 = excelSheet.createRow((short) record++);
				Cell cell1 = row2.createCell((short) 0);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style2);
				}else{
					cell1.setCellStyle(my_style2);					
				}
				cell1.setCellValue(sno++);

				cell1 = row2.createCell((short) 1);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getSECTOR_ID());

				cell1 = row2.createCell((short) 2);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getVesselName());

				cell1 = row2.createCell((short) 3);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getVOYAGE_ID());

				cell1 = row2.createCell((short) 4);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getPORT_ROTATION());
				
				cell1 = row2.createCell((short) 5);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getCOMPLETION_DATE());

				int colCount = 6;
				int slotTotalTeus = 0;
				for(int k=0;k<subslotList.size();k++){
					cell1 = row2.createCell((short) colCount);
					if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
						cell1.setCellStyle(tmp_my_style5);
					}else{
						cell1.setCellStyle(my_style5);					
					}
					int val = 0; 
					if(resBeanReviewed.getIsReviewed()){
						val = weeklyPerformanceService.getReviewedSubslotTeus(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getId(),weeklyPerformanceBeanReqObj.getWeek(),weeklyPerformanceBeanReqObj.getYear()) ;						
					}else{
						val = weeklyPerformanceService.getSubslotTeus(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getId()) ;						
					}
					System.out.println("Voyage-"+objWeeklyPerformances.getVOYAGE_ID()+"-Subslot-"+subslotList.get(k).getId()+"-Val-"+val);
					cell1.setCellValue(val);
					slotTotalTeus = val+slotTotalTeus;
					colCount++;
				}
				
				cell1 = row2.createCell((short) colCount);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
//				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getTEUS()));
//				teus = teus + Double.parseDouble(objWeeklyPerformances.getTEUS());
//				teusTotal = teusTotal + Double.parseDouble(objWeeklyPerformances.getTEUS());
				cell1.setCellValue(Double.parseDouble(slotTotalTeus+""));
				teus = teus + Double.parseDouble(slotTotalTeus+"");
				teusTotal = teusTotal + Double.parseDouble(slotTotalTeus+"");
				teusTotalCellPosition= colCount;
				
				cell1 = row2.createCell((short) colCount+1);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPROFORMA()));
				performa = performa + Double.parseDouble(objWeeklyPerformances.getPROFORMA());
				performaTotal += Double.parseDouble(objWeeklyPerformances.getPROFORMA());

				cell1 = row2.createCell((short) colCount+2);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPERFORMED()));
				performed = performed + Double.parseDouble(objWeeklyPerformances.getPERFORMED());
				performedTotal = performedTotal + Double.parseDouble(objWeeklyPerformances.getPERFORMED());
				
				cell1 = row2.createCell((short) colCount+3);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getRevenue()));
				revenue = revenue + Double.parseDouble(objWeeklyPerformances.getRevenue());
				revenueTotal = revenueTotal + Double.parseDouble(objWeeklyPerformances.getRevenue());

				cell1 = row2.createCell((short) colCount+4);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getCost()));
				cost = cost + Double.parseDouble(objWeeklyPerformances.getCost());
				costTotal = costTotal + Double.parseDouble(objWeeklyPerformances.getCost());

				cell1 = row2.createCell((short) colCount+5);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5_prov_amt);
				}else{
					cell1.setCellStyle(tmp_my_style5_prov_amt);					
				}
				String amt =  "0";
				if(resBeanReviewed.getIsReviewed()){
					amt = objWeeklyPerformances.getProvisionalRevenue()+"";
				}else{
					amt = (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
				provAmount = provAmount + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
				provAmountTotal = provAmountTotal + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
				
				cell1 = row2.createCell((short) colCount+6);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				String prvcst =  "0";
				if(resBeanReviewed.getIsReviewed()){
					prvcst = objWeeklyPerformances.getProvisionalCost()+"";
				}else{
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(objWeeklyPerformances.getProvisionalCost());
				provcost = provcost + Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst); 
				provcostTotal = provcostTotal +  Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst);

				
				
				cell1 = row2.createCell((short) colCount+7);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				totRevAmount = totRevAmount + ((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				totRevAmountTotal = totRevAmountTotal + ((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				
				
				
				cell1 = row2.createCell((short) colCount+8);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(objWeeklyPerformances.getCost())+ (Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst)) ));
				totCostAmount = totCostAmount + (Double.parseDouble( objWeeklyPerformances.getCost()) +Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst) );
				totCostAmountTotal = totCostAmountTotal + (Double.parseDouble(objWeeklyPerformances.getCost())+Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst));
				
				
				
				cell1 = row2.createCell((short) colCount+9);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				
				if(resBeanReviewed.getIsReviewed()){
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss())   );
					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())   );
					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())  );

				}else{
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt) - (objWeeklyPerformances.getProvisionalCost()) );
					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );
					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble(amt==null || amt.isEmpty() ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );
				}
				
				
				cell1 = row2.createCell((short) colCount+10);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getReviewRemarks());
				
				cell1 = row2.createCell((short) colCount+11);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getReviewRemarksOps());
				
				cell1 = row2.createCell((short) colCount+12);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getReviewRemarksFinal());
				
				/* Direction-wise utilization (EB/WB/NB/SB, TEU and WT) is commented out. The export now
				   carries TEU % and Tonnage % at the right-hand end, worked out like the Voyage
				   Profitability report does. See addWprUtilizationColumns.
				cell1 = row2.createCell((short) colCount+13);
				amt =  "0";
				amt = (String) dirUti.get(objWeeklyPerformances.getVOYAGE_ID());
				String wgtUti = (String) wgtDirUtiLeg.get(objWeeklyPerformances.getVOYAGE_ID());
				
				
				if ( (amt == null || amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty()) ) {
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+14);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+15);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+16);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+17);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+18);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+19);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+20);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
				} else if( (amt == null || amt.isEmpty()) && (wgtUti != null && !wgtUti.isEmpty()) ) {
					String all[]=wgtUti.split("-");
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+14);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(all[0])+"%");
					
					cell1 = row2.createCell((short) colCount+15);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+16);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(all[1])+"%");
					
					cell1 = row2.createCell((short) colCount+17);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+18);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(all[2])+"%");
					
					cell1 = row2.createCell((short) colCount+19);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+20);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(all[3])+"%");
				} else if( (amt != null && !amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty()) ) {
					String all[]=amt.split("-");
					cell1.setCellValue(Double.parseDouble(all[0])+"%");
					
					cell1 = row2.createCell((short) colCount+14);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+15);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(all[1])+"%");
					
					cell1 = row2.createCell((short) colCount+16);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+17);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(all[2])+"%");
					
					cell1 = row2.createCell((short) colCount+18);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
					
					cell1 = row2.createCell((short) colCount+19);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(all[3])+"%");
					
					cell1 = row2.createCell((short) colCount+20);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble("0.0")+"%");
				} else if( amt != null && !amt.isEmpty() && wgtUti != null && !wgtUti.isEmpty() ) {
					String all[] = amt.split("-");
					String allwgt[] = wgtUti.split("-");
					cell1.setCellValue(Double.parseDouble(all[0])+"%");
					
					cell1 = row2.createCell((short) colCount+14);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(allwgt[0])+"%");
					
					cell1 = row2.createCell((short) colCount+15);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(all[1])+"%");
					
					cell1 = row2.createCell((short) colCount+16);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(allwgt[1])+"%");
					
					cell1 = row2.createCell((short) colCount+17);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(all[2])+"%");
					
					cell1 = row2.createCell((short) colCount+18);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(allwgt[2])+"%");
					
					cell1 = row2.createCell((short) colCount+19);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(all[3])+"%");
					
					cell1 = row2.createCell((short) colCount+20);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(allwgt[3])+"%");
				}
				*/
				
				j = j + 1;
				
			}
			indexValue = record++;
			Row row5 = excelSheet.createRow((short) indexValue);
//			excelSheet.addMergedRegion(new CellRangeAddress(indexValue, (short) indexValue, 0, (short) 5));
			Cell cell3 = row5.createCell((short) 5);
			cell3.setCellStyle(my_style7);
			cell3.setCellValue("Total");
			
			cell3 = row5.createCell((short) teusTotalCellPosition);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(teus);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+1);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(performa);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+2);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(performed);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+3);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(revenue);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+4);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(cost);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+5);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(provAmount);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+6);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(provcost);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+7);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(totRevAmount);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+8);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(totCostAmount);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+9);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(pl);
			
			}
			if(TPdetails!=null && TPdetails.size()>0){
			
			excelSheet.addMergedRegion(new CellRangeAddress(record, (short) record, 0, (short) 10));
			Row row4 = excelSheet.createRow((short) record++);
			Cell cell0 = row4.createCell((short) 0);
			cell0.setCellStyle(my_style3);
			cell0.setCellValue(" Third Party");
			performa = 0;
			performed = 0;
			teus = 0;
			revenue = 0;
			cost = 0;
			provcost = 0;
			pl = 0;
			provAmount=0;
			totRevAmount = 0;
			totCostAmount = 0;
			Map  voyAmountPOL = weeklyPerformanceService.getProvFrtInvAmtPOLWise();

			for(WeeklyPerformanceBean objWeeklyPerformances : TPdetails){
//				excelSheet.addMergedRegion(new CellRangeAddress(j, (short) j, 0, (short) 4));
//				excelSheet.addMergedRegion(new CellRangeAddress(j, (short) j, 0, (short) 10));
//				
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style2);
				}else{
					cell1.setCellStyle(my_style2);					
				}
				cell1.setCellValue(sno++);

				cell1 = row1.createCell((short) 1);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getSECTOR_ID());

				cell1 = row1.createCell((short) 2);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getVesselName());

				cell1 = row1.createCell((short) 3);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getVOYAGE_ID());

				cell1 = row1.createCell((short) 4);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getPORT_ROTATION());
				
				cell1 = row1.createCell((short) 5);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getCOMPLETION_DATE());

				int colCount = 6;
				int slotTotalTeus = 0;
				for(int k=0;k<subslotList.size();k++){
					cell1 = row1.createCell((short) colCount);
					if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
						cell1.setCellStyle(tmp_my_style5);
					}else{
						cell1.setCellStyle(my_style5);					
					}
					
					int val = 0; 
					if(resBeanReviewed.getIsReviewed()){
						if(weeklyPerformanceBeanReqObj.getTpFlag()!=null && weeklyPerformanceBeanReqObj.getTpFlag().equals("P")){
							val = weeklyPerformanceService.getReviewedSubslotTeus(objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence(), subslotList.get(k).getId(),weeklyPerformanceBeanReqObj.getWeek(),weeklyPerformanceBeanReqObj.getYear()) ;						
						}
						if(weeklyPerformanceBeanReqObj.getTpFlag()!=null && (weeklyPerformanceBeanReqObj.getTpFlag().equals("V") || weeklyPerformanceBeanReqObj.getTpFlag().equals("N"))){
							val = weeklyPerformanceService.getReviewedSubslotTeus(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getId(),weeklyPerformanceBeanReqObj.getWeek(),weeklyPerformanceBeanReqObj.getYear()) ;						
						}
					}else{
						if(weeklyPerformanceBeanReqObj.getTpFlag()!=null && weeklyPerformanceBeanReqObj.getTpFlag().equals("P")){
							val = weeklyPerformanceService.getSubslotTeusByPol(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getId(),objWeeklyPerformances.getPORT_ROTATION(),objWeeklyPerformances.getPortSequence()) ;
						}
						if(weeklyPerformanceBeanReqObj.getTpFlag()!=null && (weeklyPerformanceBeanReqObj.getTpFlag().equals("V") || weeklyPerformanceBeanReqObj.getTpFlag().equals("N"))){
							val = weeklyPerformanceService.getSubslotTeus(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getId()) ;						
						}
					}
					
					System.out.println("Voyage-"+objWeeklyPerformances.getVOYAGE_ID()+"-Subslot-"+subslotList.get(k).getId()+"-Val-"+val);
					cell1.setCellValue(val);
					slotTotalTeus = val+slotTotalTeus;
					colCount++;
				}
				
				cell1 = row1.createCell((short) colCount);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getTEUS()));
//				teus = teus + Double.parseDouble(objWeeklyPerformances.getTEUS());
//				teusTotal = teusTotal + Double.parseDouble(objWeeklyPerformances.getTEUS());
				cell1.setCellValue(Double.parseDouble(slotTotalTeus+""));
				teus = teus + Double.parseDouble(slotTotalTeus+"");
				teusTotal = teusTotal + Double.parseDouble(slotTotalTeus+"");
				teusTotalCellPosition= colCount;
				
				cell1 = row1.createCell((short) colCount+1);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPROFORMA()));
				performa = performa + Double.parseDouble(objWeeklyPerformances.getPROFORMA());
				performaTotal += Double.parseDouble(objWeeklyPerformances.getPROFORMA());

				cell1 = row1.createCell((short) colCount+2);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPERFORMED()));
				performed = performed + Double.parseDouble(objWeeklyPerformances.getPERFORMED());
				performedTotal = performedTotal + Double.parseDouble(objWeeklyPerformances.getPERFORMED());

				cell1 = row1.createCell((short) colCount+3);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getRevenue()));
				revenue = revenue + Double.parseDouble(objWeeklyPerformances.getRevenue());
				revenueTotal = revenueTotal + Double.parseDouble(objWeeklyPerformances.getRevenue());

				cell1 = row1.createCell((short) colCount+4);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getCost()));
				cost = cost + Double.parseDouble(objWeeklyPerformances.getCost());
				costTotal = costTotal + Double.parseDouble(objWeeklyPerformances.getCost());

				cell1 = row1.createCell((short) colCount+5);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5_prov_amt);
				}else{
					cell1.setCellStyle(tmp_my_style5_prov_amt);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				
				String amt = "",voyage="";
				if(!objWeeklyPerformances.getVOYAGE_ID().equals(voyage)){
					voyage = objWeeklyPerformances.getVOYAGE_ID();
					if(resBeanReviewed.getIsReviewed()){
						amt = objWeeklyPerformances.getProvisionalRevenue()+"";
					}else{
						if(weeklyPerformanceBeanReqObj.getTpFlag()!=null && weeklyPerformanceBeanReqObj.getTpFlag().equals("P")){
							amt =  (String) voyAmountPOL.get(objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence());
						}else{
							amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
						}
//						amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
					}
				}
//				String amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
				cell1.setCellValue(Double.parseDouble(amt==null ? "0" : amt));
				provAmount = provAmount + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
				provAmountTotal = provAmountTotal + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
						
				cell1 = row1.createCell((short) colCount+6);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				String prvcst =  "0";
				if(resBeanReviewed.getIsReviewed()){
					prvcst = objWeeklyPerformances.getProvisionalCost()+"";
				}else{
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(objWeeklyPerformances.getProvisionalCost());
				provcost = provcost +Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst); 
				provcostTotal = provcostTotal +  Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst);
				
				cell1 = row1.createCell((short) colCount+7);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				totRevAmount = totRevAmount + ((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				totRevAmountTotal = totRevAmountTotal + ((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				
				
				cell1 = row1.createCell((short) colCount+8);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(objWeeklyPerformances.getCost())+ (Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst)) ));
				totCostAmount = totCostAmount + (Double.parseDouble( objWeeklyPerformances.getCost()) +Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst) );
				totCostAmountTotal = totCostAmountTotal + (Double.parseDouble( objWeeklyPerformances.getCost()) +Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst) );
				
				cell1 = row1.createCell((short) colCount+9);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				if(resBeanReviewed.getIsReviewed()){
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss())   );
					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())   );
					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())  );

				}else{
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt) - (objWeeklyPerformances.getProvisionalCost()) );
					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );
					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble(amt==null || amt.isEmpty() ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );

				}
				
				cell1 = row1.createCell((short) colCount+10);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getReviewRemarks());
				
				cell1 = row1.createCell((short) colCount+11);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getReviewRemarksOps());
				
				cell1 = row1.createCell((short) colCount+12);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getReviewRemarksFinal());
				
				/* Direction-wise utilization (EB/WB/NB/SB, TEU and WT) is commented out. The export now
				   carries TEU % and Tonnage % at the right-hand end, worked out like the Voyage
				   Profitability report does. See addWprUtilizationColumns.
				cell1 = row1.createCell((short) colCount+13);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				
				amt = "";voyage="";
					if (!objWeeklyPerformances.getVOYAGE_ID().equals(voyage)) {
						amt = (String) dirUti.get(objWeeklyPerformances.getVOYAGE_ID());
						String wgtUti = (String) wgtDirUtiLeg.get(objWeeklyPerformances.getVOYAGE_ID());

						if ((amt == null || amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty())) {
							cell1.setCellValue(Double.parseDouble("0.0%")+"%");

							cell1 = row1.createCell((short) colCount + 14);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

							cell1 = row1.createCell((short) colCount + 15);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

							cell1 = row1.createCell((short) colCount + 16);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

							cell1 = row1.createCell((short) colCount + 17);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

							cell1 = row1.createCell((short) colCount + 18);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

							cell1 = row1.createCell((short) colCount + 19);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

							cell1 = row1.createCell((short) colCount + 20);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

						} else if ((amt == null || amt.isEmpty()) && (wgtUti != null && !wgtUti.isEmpty())) {
							String all[] = wgtUti.split("-");
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

							cell1 = row1.createCell((short) colCount + 14);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(all[0])+"%");

							cell1 = row1.createCell((short) colCount + 15);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

							cell1 = row1.createCell((short) colCount + 16);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(all[1])+"%");

							cell1 = row1.createCell((short) colCount + 17);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

							cell1 = row1.createCell((short) colCount + 18);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(all[2])+"%");

							cell1 = row1.createCell((short) colCount + 19);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

							cell1 = row1.createCell((short) colCount + 20);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(all[3]));
						} else if ((amt != null && !amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty())) {
							String all[] = amt.split("-");
							cell1.setCellValue(Double.parseDouble(all[0])+"%");

							cell1 = row1.createCell((short) colCount + 14);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

							cell1 = row1.createCell((short) colCount + 15);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(all[1])+"%");

							cell1 = row1.createCell((short) colCount + 16);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

							cell1 = row1.createCell((short) colCount + 17);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(all[2])+"%");

							cell1 = row1.createCell((short) colCount + 18);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");

							cell1 = row1.createCell((short) colCount + 19);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(all[3])+"%");

							cell1 = row1.createCell((short) colCount + 20);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0")+"%");
						} else if (amt != null && !amt.isEmpty() && wgtUti != null && !wgtUti.isEmpty()) {
							String all[] = amt.split("-");
							String allwgt[] = wgtUti.split("-");
							cell1.setCellValue(Double.parseDouble(all[0])+"%");

							cell1 = row1.createCell((short) colCount + 14);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(allwgt[0])+"%");

							cell1 = row1.createCell((short) colCount + 15);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(all[1])+"%");

							cell1 = row1.createCell((short) colCount + 16);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(allwgt[1])+"%");

							cell1 = row1.createCell((short) colCount + 17);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(all[2])+"%");

							cell1 = row1.createCell((short) colCount + 18);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(allwgt[2])+"%");

							cell1 = row1.createCell((short) colCount + 19);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(all[3])+"%");

							cell1 = row1.createCell((short) colCount + 20);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(allwgt[3])+"%");
						}
					}
				*/
				amt = ""; voyage = "";
			}
			 indexValue = record++;
			Row row51 = excelSheet.createRow((short) indexValue);
//			excelSheet.addMergedRegion(new CellRangeAddress(indexValue, (short) indexValue, 0, (short) 5));
			Cell cell33 = row51.createCell((short) 5);
			cell33.setCellStyle(my_style7);
			cell33.setCellValue("Total");
			
			cell33 = row51.createCell((short) teusTotalCellPosition);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(teus);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+1);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(performa);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+2);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(performed);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+3);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(revenue);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+4);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(cost);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+5);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(provAmount);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+6);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(provcost);
			
			
			cell33 = row51.createCell((short) teusTotalCellPosition+7);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(totRevAmount);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+8);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(totCostAmount);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+9);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(pl);

			}
			Row row6 = excelSheet.createRow((short) indexValue + 1);
//			excelSheet.addMergedRegion(new CellRangeAddress(indexValue + 1, (short) indexValue + 1, 0, (short) 5));
			Cell cell4 = row6.createCell((short) 5);
			cell4.setCellStyle(my_style7);
			cell4.setCellValue("Grand Total");
			
			cell4 = row6.createCell((short) teusTotalCellPosition);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(teusTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+1);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(performaTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+2);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(performedTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+3);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(revenueTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+4);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(costTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+5);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(provAmountTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+6);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(provcostTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+7);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(totRevAmountTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+8);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(totCostAmountTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+9);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(plTotal);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRowsProvDetails(XSSFWorkbook workbook, XSSFSheet excelSheet,List<Map<String,Object>> provDetailList,XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7) {
		// TODO Auto-generated method stub
		int record = 5, sno = 1;


		try {
			// my_style7.setDataFormat(df1.getFormat("$#,#0"));
//			excelSheet.addMergedRegion(new CellRangeAddress(record, (short) record, 0, (short) 5));
//			Row row3 = excelSheet.createRow((short) record++);
//			Cell cell2 = row3.createCell((short) 0);
//			cell2.setCellStyle(my_style3);
//			cell2.setCellValue("");
			for(Map prvDtl : provDetailList){
				my_style4.setWrapText(true);
				Row row2 = excelSheet.createRow((short) record++);
				
				Cell cell1 = row2.createCell((short) 0);
				cell1.setCellStyle(my_style2);					
				cell1.setCellValue(sno++);

				cell1 = row2.createCell((short) 1);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("voyage").toString());

				cell1 = row2.createCell((short) 2);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("bl_no").toString());

				cell1 = row2.createCell((short) 3);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("billing_description").toString());

				cell1 = row2.createCell((short) 4);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("inv_amount").toString());
				
				cell1 = row2.createCell((short) 5);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("missing_charges").toString());
				
				row2.setHeight((short)-1);
			}

			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRowsUtilizeDetails(XSSFWorkbook workbook, XSSFSheet excelSheet,List<Map<String,Object>> utilzBreakupDtl ,XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7) {
		// TODO Auto-generated method stub
		int record = 6, sno = 1;


		try {
			// my_style7.setDataFormat(df1.getFormat("$#,#0"));
//			excelSheet.addMergedRegion(new CellRangeAddress(record, (short) record, 0, (short) 5));
//			Row row3 = excelSheet.createRow((short) record++);
//			Cell cell2 = row3.createCell((short) 0);
//			cell2.setCellStyle(my_style3);
//			cell2.setCellValue("");
			for(Map prvDtl : utilzBreakupDtl){
				my_style4.setWrapText(true);
				Row row2 = excelSheet.createRow((short) record++);
				
				Cell cell1 = row2.createCell((short) 0);
				cell1.setCellStyle(my_style2);					
				cell1.setCellValue(sno++);

				cell1 = row2.createCell((short) 1);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("voyage_id").toString());

				cell1 = row2.createCell((short) 2);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("sector_id").toString());

				cell1 = row2.createCell((short) 3);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("t_eb").toString());

				cell1 = row2.createCell((short) 4);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("w_eb").toString());
				
				cell1 = row2.createCell((short) 5);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("t_wb").toString());
				
				cell1 = row2.createCell((short) 6);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("w_wb").toString());
				
				cell1 = row2.createCell((short) 7);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("t_nb").toString());
				
				cell1 = row2.createCell((short) 8);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("w_nb").toString());
				
				cell1 = row2.createCell((short) 9);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("t_sb").toString());
				
				cell1 = row2.createCell((short) 10);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("w_sb").toString());
				
				cell1 = row2.createCell((short) 11);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("eb_allocation").toString());
				
				cell1 = row2.createCell((short) 12);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("eb_wgt_allocation").toString());
				
				cell1 = row2.createCell((short) 13);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("wb_allocation").toString());
				
				cell1 = row2.createCell((short) 14);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("wb_wgt_allocation").toString());
				
				cell1 = row2.createCell((short) 15);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("nb_allocation").toString());
				
				cell1 = row2.createCell((short) 16);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("nb_wgt_allocation").toString());
				
				cell1 = row2.createCell((short) 17);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("sb_allocation").toString());
				
				cell1 = row2.createCell((short) 18);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("sb_wgt_allocation").toString());
				
				cell1 = row2.createCell((short) 19);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("eb_utilization_per").toString());
				
				cell1 = row2.createCell((short) 20);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("eb_wgt_utilization_per").toString());
				
				cell1 = row2.createCell((short) 21);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("wb_utilization_per").toString());
				
				cell1 = row2.createCell((short) 22);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("wb_wgt_utilization_per").toString());
				
				cell1 = row2.createCell((short) 23);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("nb_utilization_per").toString());
				
				cell1 = row2.createCell((short) 24);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("nb_wgt_utilization_per").toString());
				
				cell1 = row2.createCell((short) 25);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("sb_utilization_per").toString());
				
				cell1 = row2.createCell((short) 26);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(prvDtl.get("sb_wgt_utilization_per").toString());
				
				row2.setHeight((short)-1);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style, WeeklyPerformanceBean objWeeklyPerformanceBean,
			XSSFCellStyle my_style1, List<SelectivityBean> subSlotList) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				26 + subSlotList.size() // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("WEEKLY PERFORMANCE REPORT WEEK #" + objWeeklyPerformanceBean.getWeek());
		cell.setCellStyle(my_style);
		Row row1 = excelSheet.createRow((short) 2);

		int length = 26 + subSlotList.size();

		for (int i = 0; i <= length; i++) {
			if (i == 0) {
				Cell cel2 = row1.createCell((short) 0);
				String sector = objWeeklyPerformanceBean.getSector();
				boolean serviceFiltered = sector != null && !sector.trim().isEmpty() && !sector.trim().equalsIgnoreCase("ALL");
				cel2.setCellValue("Voyages Completed between " + objWeeklyPerformanceBean.getFromDate() + " to "
						+ objWeeklyPerformanceBean.getToDate() + (serviceFiltered ? "  |  Service: " + sector.trim() : ""));
				cel2.setCellStyle(my_style1);
			} else {
				Cell cel2 = row1.createCell((short) i);
				cel2.setCellValue("");
				cel2.setCellStyle(my_style1);
			}
		}

		excelSheet.addMergedRegion(new CellRangeAddress(2, // first row
				2, // last row
				0, // first column
				length // last column
		));

	}

	
	public void setExcelMainHeaderPending(XSSFSheet excelSheet, XSSFCellStyle my_style, WeeklyPerformanceBean objWeeklyPerformanceBean,
			XSSFCellStyle my_style1,List<SelectivityBean> subSlotList) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				23+subSlotList.size() // last column (0-based)
				));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("PENDING WEEKLY PERFORMANCE REPORT WEEK #" + objWeeklyPerformanceBean.getWeek());
		cell.setCellStyle(my_style);
		Row row1 = excelSheet.createRow((short) 2);
		excelSheet.addMergedRegion(new CellRangeAddress(2, // first row
				2, // last row
				0, // first column
				23+subSlotList.size() // last column
				));
		Cell cel2 = row1.createCell((short) 0);
		cel2.setCellValue("Voyages Completed between " + objWeeklyPerformanceBean.getFromDate() + " to " + objWeeklyPerformanceBean.getToDate());
		cel2.setCellStyle(my_style1);
	}

	public void setExcelMainHeaderProvDetails(XSSFSheet excelSheet, XSSFCellStyle my_style, WeeklyPerformanceBean objWeeklyPerformanceBean,
			XSSFCellStyle my_style1) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				5 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Provisional Details For Week #" + objWeeklyPerformanceBean.getWeek());
		cell.setCellStyle(my_style);
		Row row1 = excelSheet.createRow((short) 2);

		for (int i = 0; i < 6; i++) {
			if (i == 0) {
				Cell cel2 = row1.createCell((short) 0);
				cel2.setCellValue("Voyages Completed between " + objWeeklyPerformanceBean.getFromDate() + " to "
						+ objWeeklyPerformanceBean.getToDate());
				cel2.setCellStyle(my_style1);
			} else {
				Cell cel2 = row1.createCell((short) i);
				cel2.setCellValue("");
				cel2.setCellStyle(my_style1);
			}
		}

		excelSheet.addMergedRegion(new CellRangeAddress(2, // first row
				2, // last row
				0, // first column
				5 // last column
		));
	}
	
	public void setExcelMainHeaderUtilizeDetails(XSSFSheet excelSheet, XSSFCellStyle my_style, WeeklyPerformanceBean objWeeklyPerformanceBean,
			XSSFCellStyle my_style1) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				26 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Utilization/Allocation Details For Week #" + objWeeklyPerformanceBean.getWeek());
		cell.setCellStyle(my_style);
		Row row1 = excelSheet.createRow((short) 2);

		for (int i = 0; i < 27; i++) {
			if (i == 0) {
				Cell cel2 = row1.createCell((short) 0);
				cel2.setCellValue("Voyages Completed between " + objWeeklyPerformanceBean.getFromDate() + " to "
						+ objWeeklyPerformanceBean.getToDate());
				cel2.setCellStyle(my_style1);
			} else {
				Cell cel2 = row1.createCell((short) i);
				cel2.setCellValue("");
				cel2.setCellStyle(my_style1);
			}
		}

		excelSheet.addMergedRegion(new CellRangeAddress(2, // first row
				2, // last row
				0, // first column
				26 // last column
		));

	}
	
	public void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1,List<SelectivityBean> subSlotList) {
		try {

			Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			Row row2 = excelSheet.createRow((short) 4);
			row2.setHeight((short) 350);
			Row row3 = excelSheet.createRow((short) 5);
			row3.setHeight((short) 350);
			// int columWidth[] = { 30, 30, 50, 30, 30, 30, 30, 30, 30 };

			/*
			 * for (int i = 0; i < 10; i++) { // excelSheet.setColumnWidth(i,
			 * columWidth[i]); excelSheet.autoSizeColumn(i); }
			 */

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sl #");
			
			cell1 = row2.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 0, (short) 0));
			// excelSheet.setColumnWidth((short) 15,(short) ((30 * 15) /
			// ((double) 1 / 20)));
			/*
			 * cell = row1.createCell((short) 2); cell.setCellStyle(style);
			 * cell.setCellValue("ETD"); sheet1.setColumnWidth( (short) 8,
			 * (short) ((30 * 8) / ((double) 1 / 20))); cell =
			 * row1.createCell((short) 3);
			 */

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SECTOR");
			
			cell1 = row2.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 1, (short) 1));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL");
			
			cell1 = row2.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 2, (short) 2));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VOYAGE");
			
			cell1 = row2.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 3, (short) 3));

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORT ROTATION");
			
			cell1 = row2.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 4, (short) 4));
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Completion Date");
			
			cell1 = row2.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 5, (short) 5));

			int colCount = 6;
			for(int i =0 ;i<subSlotList.size();i++){
				cell1 = row1.createCell((short) colCount);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue(subSlotList.get(i).getText());
				
				cell1 = row2.createCell((short) colCount);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("");
				
				cell1 = row3.createCell((short) colCount);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("");
				
				excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount, (short) colCount));
				colCount++;
			}
			
			cell1 = row1.createCell((short) colCount);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total TEUS");
			
			cell1 = row2.createCell((short) colCount);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount, (short) colCount));
			
			cell1 = row1.createCell((short) colCount+1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R/V DAYS");
			
			cell1 = row2.createCell((short) colCount+1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) colCount+2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row2.createCell((short) colCount+2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
//			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 10) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+1, (short) colCount+2));

			Cell cell2 = row3.createCell((short) colCount+1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("PROFORMA");
//			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 5) / ((double) 1 / 20)));
			//excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+1, (short) colCount+1));

			cell2 = row3.createCell((short) colCount+2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("PERFORMED");
//			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 6) / ((double) 1 / 20)));
		//	excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+1, (short) colCount+1));

			cell1 = row1.createCell((short) colCount+3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("REVENUE");
			
			cell1 = row2.createCell((short) colCount+3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+3, (short) colCount+3));

			cell1 = row1.createCell((short) colCount+4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("COST");
			
			cell1 = row2.createCell((short) colCount+4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+4, (short) colCount+4));

			cell1 = row1.createCell((short) colCount+5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Provisional Revenue");
			
			cell1 = row2.createCell((short) colCount+5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+5, (short) colCount+5));
			
			cell1 = row1.createCell((short) colCount+6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Provisional Cost");
			
			cell1 = row2.createCell((short) colCount+6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+6, (short) colCount+6));
			
			cell1 = row1.createCell((short) colCount+7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total Revenue");
			
			cell1 = row2.createCell((short) colCount+7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+7, (short) colCount+7));
			
			
			cell1 = row1.createCell((short) colCount+8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total Cost");
			
			cell1 = row2.createCell((short) colCount+8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+8, (short) colCount+8));
			
			cell1 = row1.createCell((short) colCount+9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("P&L");
			
			cell1 = row2.createCell((short) colCount+9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+9, (short) colCount+9));
			
			cell1 = row1.createCell((short) colCount+10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Remarks");
			
			cell1 = row2.createCell((short) colCount+10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+10, (short) colCount+10));
			
			cell1 = row1.createCell((short) colCount+11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Ops Remarks");
			
			cell1 = row2.createCell((short) colCount+11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+11, (short) colCount+11));
			
			cell1 = row1.createCell((short) colCount+12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Final Remarks");
			
			cell1 = row2.createCell((short) colCount+12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+12, (short) colCount+12));
			
			/* Direction-wise utilization (EB/WB/NB/SB, TEU and WT) is commented out. The export now
			   carries TEU % and Tonnage % at the right-hand end, worked out like the Voyage
			   Profitability report does. See addWprUtilizationColumns.
			cell1 = row1.createCell((short) colCount+13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Utilization");
			
			cell1 = row1.createCell((short) colCount+20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
//			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 10) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 3, colCount+13, (short) colCount+20));
			
			cell1 = row2.createCell((short) colCount+13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("EB %");
			
			cell1 = row2.createCell((short) colCount+14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+13, (short) colCount+14));
			
			cell1 = row2.createCell((short) colCount+15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WB %");
			
			cell1 = row2.createCell((short) colCount+16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+15, (short) colCount+16));
			
			cell1 = row2.createCell((short) colCount+17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NB %");
			
			cell1 = row2.createCell((short) colCount+18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+17, (short) colCount+18));
			
			cell1 = row2.createCell((short) colCount+19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SB %");
			
			cell1 = row2.createCell((short) colCount+20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+19, (short) colCount+20));

			cell1 = row3.createCell((short) colCount+13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			
			cell1 = row3.createCell((short) colCount+14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");
			
			cell1 = row3.createCell((short) colCount+15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			
			cell1 = row3.createCell((short) colCount+16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");
			
			cell1 = row3.createCell((short) colCount+17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			
			cell1 = row3.createCell((short) colCount+18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");
			
			cell1 = row3.createCell((short) colCount+19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			
			cell1 = row3.createCell((short) colCount+20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");
			*/
			

//			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 3, colCount+1, (short) colCount+2));
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelHeaderPendingWpr(XSSFSheet excelSheet, XSSFCellStyle my_style1,List<SelectivityBean> subSlotList) {
		try {

			Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			Row row2 = excelSheet.createRow((short) 4);
			row2.setHeight((short) 350);
			Row row3 = excelSheet.createRow((short) 5);
			row2.setHeight((short) 350);
			// int columWidth[] = { 30, 30, 50, 30, 30, 30, 30, 30, 30 };

			/*
			 * for (int i = 0; i < 10; i++) { // excelSheet.setColumnWidth(i,
			 * columWidth[i]); excelSheet.autoSizeColumn(i); }
			 */

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sl #");
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 0, (short) 0));
			// excelSheet.setColumnWidth((short) 15,(short) ((30 * 15) /
			// ((double) 1 / 20)));
			/*
			 * cell = row1.createCell((short) 2); cell.setCellStyle(style);
			 * cell.setCellValue("ETD"); sheet1.setColumnWidth( (short) 8,
			 * (short) ((30 * 8) / ((double) 1 / 20))); cell =
			 * row1.createCell((short) 3);
			 */

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SECTOR");
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 1, (short) 1));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL");
			excelSheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 2, (short) 2));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VOYAGE");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 3, (short) 3));

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORT ROTATION");
			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 4, (short) 4));
			
		    cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Completion Date");
			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 5, (short) 5));

			int colCount = 6;
			for(int i =0 ;i<subSlotList.size();i++){
				cell1 = row1.createCell((short) colCount);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue(subSlotList.get(i).getText());
				excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount, (short) colCount));
				colCount++;
			}
			
			cell1 = row1.createCell((short) colCount);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total TEUS");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount, (short) colCount));
			
			cell1 = row1.createCell((short) colCount+1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R/V DAYS");
//			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 10) / ((double) 1 / 20)));  pending
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+1, (short) colCount+2));

			Cell cell2 = row3.createCell((short) colCount+1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("PROFORMA");
//			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 5) / ((double) 1 / 20)));
			//excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+1, (short) colCount+1));

		 	cell2 = row3.createCell((short) colCount+2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("PERFORMED");
//			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 6) / ((double) 1 / 20)));
		//	excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+1, (short) colCount+1));

			cell1 = row1.createCell((short) colCount+3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("REVENUE");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+3, (short) colCount+3));

			cell1 = row1.createCell((short) colCount+4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("COST");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+4, (short) colCount+4));

			cell1 = row1.createCell((short) colCount+5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Provisional Revenue");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+5, (short) colCount+5));
			
			cell1 = row1.createCell((short) colCount+6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Provisional Cost");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+6, (short) colCount+6));
			
			cell1 = row1.createCell((short) colCount+7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total Revenue");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+7, (short) colCount+7));
			
			
			cell1 = row1.createCell((short) colCount+8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total Cost");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+8, (short) colCount+8));
			
			cell1 = row1.createCell((short) colCount+9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("P&L");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+9, (short) colCount+9));

			cell1 = row1.createCell((short) colCount+10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Utilization");
//			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 10) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 3, colCount+10, (short) colCount+17));
			
			cell1 = row2.createCell((short) colCount+10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("EB");
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+10, (short) colCount+11));
			
			cell1 = row2.createCell((short) colCount+12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WB");
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+12, (short) colCount+13));
			
			cell1 = row2.createCell((short) colCount+14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NB");
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+14, (short) colCount+15));
			
			cell1 = row2.createCell((short) colCount+16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SB");
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+16, (short) colCount+17));
			
			cell1 = row3.createCell((short) colCount+10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			
			cell1 = row3.createCell((short) colCount+11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");
			
			cell1 = row3.createCell((short) colCount+12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			
			cell1 = row3.createCell((short) colCount+13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");
			
			cell1 = row3.createCell((short) colCount+14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			
			cell1 = row3.createCell((short) colCount+15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");
			
			cell1 = row3.createCell((short) colCount+16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			
			cell1 = row3.createCell((short) colCount+17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderProvDetails(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			Row row2 = excelSheet.createRow((short) 4);
			row2.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sl #");
			
			cell1 = row2.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 0, (short) 0));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");
			
			cell1 = row2.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 1, (short) 1));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BL No.");
			
			cell1 = row2.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 2, (short) 2));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Description / Breakup");
			
			cell1 = row2.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 3, (short) 3));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Prov. Amount");
			
			cell1 = row2.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 4, (short) 4));
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Missing");
			
			cell1 = row2.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 5, (short) 5));

		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelHeaderUtilizeDetails(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			Row row2 = excelSheet.createRow((short) 4);
			row2.setHeight((short) 350);
			Row row3 = excelSheet.createRow((short) 5);
			row3.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sl #");
			
			cell1 = row2.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 0, (short) 0));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");
			
			cell1 = row2.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 1, (short) 1));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sector");

			cell1 = row2.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 2, (short) 2));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Loadings");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 3, 3, (short) 10));
			
			cell1 = row2.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("EB");
			
			cell1 = row2.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 3, (short) 4));
			
			cell1 = row3.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row3.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row2.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WB");
			
			cell1 = row2.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 5, (short) 6));
			
			cell1 = row3.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row3.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row2.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NB");
			
			cell1 = row2.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 7, (short) 8));
			
			cell1 = row3.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row3.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row2.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SB");
			
			cell1 = row2.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 9, (short) 10));
			
			cell1 = row3.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row3.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Allocation");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 3, 11, (short) 18));
			
			cell1 = row2.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("EB");
			
			cell1 = row2.createCell((short) 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 11, (short) 12));
			
			cell1 = row3.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row3.createCell((short) 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row2.createCell((short) 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WB");
			
			cell1 = row2.createCell((short) 14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 13, (short) 14));
			
			cell1 = row3.createCell((short) 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row3.createCell((short) 14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row2.createCell((short) 15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NB");
			
			cell1 = row2.createCell((short) 16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 15, (short) 16));
			
			cell1 = row3.createCell((short) 15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row3.createCell((short) 16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row2.createCell((short) 17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SB");
			
			cell1 = row2.createCell((short) 18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 17, (short) 18));

			cell1 = row3.createCell((short) 17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row3.createCell((short) 18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Utilization");
			
			cell1 = row1.createCell((short) 26);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 3, 19, (short) 26));
			
			cell1 = row2.createCell((short) 19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("EB");
			
			cell1 = row2.createCell((short) 20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 19, (short) 20));
			
			cell1 = row3.createCell((short) 19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row3.createCell((short) 20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row2.createCell((short) 21);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WB ");
			
			cell1 = row2.createCell((short) 22);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 21, (short) 22));
			
			cell1 = row3.createCell((short) 21);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row3.createCell((short) 22);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row2.createCell((short) 23);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NB");
			
			cell1 = row2.createCell((short) 24);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 23, (short) 24));
			
			cell1 = row3.createCell((short) 23);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row3.createCell((short) 24);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row2.createCell((short) 25);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SB");
			
			cell1 = row2.createCell((short) 26);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 25, (short) 26));
			
			cell1 = row3.createCell((short) 25);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row3.createCell((short) 26);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void writeExcel(XSSFWorkbook myWorkBook, String filePath, String fileName) {
		String l_str_file_out = filePath + "/" + fileName;
		FileOutputStream fileOut = null;
		System.out.println("filepath =" + l_str_file_out);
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
	
	@RequestMapping(value = "/viewRevCost")
	public @ResponseBody WeeklyPerformanceResultBean revCost(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		try {
			System.out.println("weekly performance excel");
			System.out.println("Voyage id*****"+weeklyPerformanceBeanObj.getVoyage());
			List<WeeklyPerformanceBean> ob = new ArrayList<>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			
			if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()
					&& weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
				weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
				weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			}

			objWeeklyPerformances=	weeklyPerformanceService.revenueCost(weeklyPerformanceBeanObj);
			objWeeklyPerformance.setWeeklyPerformanceBean(objWeeklyPerformances);
			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objWeeklyPerformance;
	}
	
	
	
	@RequestMapping(value = "/viewRevCostPendingWpr")
	public @ResponseBody WeeklyPerformanceResultBean viewRevCostPendingWpr(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		try {
			System.out.println("weekly performance excel");
			System.out.println("Voyage id*****"+weeklyPerformanceBeanObj.getVoyage());
			List<WeeklyPerformanceBean> ob = new ArrayList<>();
			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			
			if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()
					&& weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
				weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
				weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			}

			objWeeklyPerformances=	weeklyPerformanceService.viewRevCostPendingWpr(weeklyPerformanceBeanObj);
			objWeeklyPerformance.setWeeklyPerformanceBean(objWeeklyPerformances);
			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objWeeklyPerformance;
	}
	
private  Map unbilledFreightAmountByVoyage(String obVoyList) {
		String [] voyageList = obVoyList.split(",");
		List<InvoiceGenerationList> List1 = new ArrayList<>();
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		//ArrayList totList = new ArrayList();
		ArrayList<HashMap<String, String>> totList = new ArrayList();

		HashMap<String, String> voyAmt = new HashMap<>();
		List detaillist = new ArrayList();
//		FreightInvoicePendingAmount tmpFrAmt = new FreightInvoicePendingAmount();
		try{
		for (String obj : voyageList) {
			String invAmount = "0.0";
			InvoiceGenerationValue bean = new InvoiceGenerationValue();
			InvoiceGenerateResultBean bean1 = new InvoiceGenerateResultBean();
			System.out.println(obj);
			bean.setVesselCode(obj.split("-")[0]);
			bean.setVoyageId(obj);
			
			List1 = new ArrayList<>();
			ArrayList missedBL = new ArrayList<String>();
			ArrayList invoiceList = (ArrayList) weeklyPerformanceService. showInvoiceList(bean, "M").get(0);
			ArrayList GETBLLIST = weeklyPerformanceService.GETBLLIST(bean, "M");
			
			List1 = getInvoiceListFilter(invoiceList,missedBL,obj);
			ArrayList viewlistpage = weeklyPerformanceService.getQuotationListPending(missedBL, bean);
			List1.addAll(getInvoiceListFilter(invoiceList,missedBL,obj));
			
			// ///whole list print//////
			for (InvoiceGenerationList lis : List1) {
				System.out.println(lis.getSubmitBlno());
			}

			// ////////////Removing the duplicate BL///////////
			List<InvoiceGenerationList> tmpList = new ArrayList<>();
			for (int i = 0; i < List1.size(); i++) {
				int count = 0;
				for (int j = List1.size() - 1; j >= 0; j--) {
					if (List1.get(i).getSubmitBlno().equals(List1.get(j).getSubmitBlno()) && i != j) {
						count++;
						// if (count > 0 ) {
						List1.remove(j);
//						missedBL.add(List1.get(j).getSubmitBlno());
						// }
					}
				}
				if (count > 0) {
//					tmpList.add(List1.get(i));
				}
			}

			// ////whole to be delete list ////////
			for (InvoiceGenerationList tp : tmpList) {
				System.out.println(tp.getSubmitBlno());
			}

			// //////removing the HEAD BL that are duplicated/////////
			for (int k = tmpList.size() - 1; k >= 0; k--) {
				for (int j = List1.size() - 1; j >= 0; j--) {
					if (tmpList.get(k).getSubmitBlno().equals(List1.get(j).getSubmitBlno())) {
						List1.remove(j);
					}
				}
//				missedBL.add(tmpList.get(k).getSubmitBlno());
			}

			// ///////////Removing Group invoice List///////////////
			for (int j = List1.size() - 1; j >= 0; j--) {
				Boolean groupInvoice = checkGroupInvoice(List1.get(j));
				if (groupInvoice) {
					List1.remove(j);
				}
			}

			// ///////////Removing based SPECIAL CONDITIONS
			// List///////////////
			for (int j = List1.size() - 1; j >= 0; j--) {
				// ///////////Removing EMC customer with IWCS sector
				// List///////////////
				// if (List1.get(j).getSubmitShortMlo().equals("EMC") &&
				// List1.get(j).getSectorCode().equals("IWCS")) {
				// List1.remove(j);
				// }

				// ///////////Removing CMA customer with BMS sector JEA
				// to SOBBo List///////////////
//				if (List1.get(j).getSubmitShortMlo().equals("CMA") && List1.get(j).getSectorCode().equals("BMS") && List1.get(j).getSubmitPol().matches("AEJE1|AEJE2|AEJE3")
//						&& List1.get(j).getSubmitPod().equals("SOBBO")) {
//					List1.remove(j);
//					missedBL.add(List1.get(j).getSubmitBlno());
//				}

				// ///////////Removing APL customer///////////////
				// if (List1.get(j).getSubmitShortMlo().equals("APL")) {
				// List1.remove(j);
				// }
			}
			if(List1!=null && List1.size()>0){
			for (InvoiceGenerationList generateList : List1) {
				String userId = "M001";
				int i = 0;
				System.out.println("Loop-" + i + "-" + generateList.getSubmitVoyageId());
				String companycode = null;
				try {
					companycode = invoiceGenerateService.getcompcodebysector(generateList.getSubmitVoyageId());
				} catch (CustomException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				System.out.println("comanycode" + companycode);
//				invoiceGenerateResultBean.setCompany(companycode);
				System.out.println(generateList.getCompanyCode());
				try {
					voyAmt = new HashMap();

					// if (invCount < 26) {
					HashMap<String, String> mapObjfinal = weeklyPerformanceService.showListOfInvoices(generateList, userId, generateList.getSubmitVoyageId(), generateList.getSubmitVesselName(),
							companycode, null, "A");
					i++;
					String tmp = "",provDescription="";
					for ( String key : mapObjfinal.keySet()) {
						tmp =key;
						provDescription=provDescription+"\n"+mapObjfinal.get(key);
					}
					if(tmp==null || tmp.isEmpty() || tmp.equals("0")){
						HashMap<String, String> finalGeneric = weeklyPerformanceService.getFinalAmount(generateList.getSubmitBlno());
						for ( String key : finalGeneric.keySet()) {
							tmp =key;
							provDescription=provDescription+"\n"+finalGeneric.get(key);
						}
					}
					GETBLLIST.remove(generateList.getSubmitBlno());
//					invAmount = (Double.parseDouble(invAmount)+ Double.parseDouble(tmp))+"";
					voyAmt.put("voyage", obj);
					voyAmt.put("bl", generateList.getSubmitBlno());
					voyAmt.put("amt", tmp);
					voyAmt.put("description", provDescription);
					totList.add(voyAmt);
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		///////for missed out BL///////////////
						for (int i = 0; i < GETBLLIST.size(); i++) {
							voyAmt = new HashMap();
							String tmp = "",provDescription = "";
							HashMap<String, String> finalGeneric = weeklyPerformanceService.getFinalAmount(GETBLLIST.get(i).toString());
							for ( String key : finalGeneric.keySet()) {
								tmp =key;
								provDescription=provDescription+"\n"+finalGeneric.get(key);
							}
							voyAmt.put("voyage", obj);
							voyAmt.put("bl", GETBLLIST.get(i).toString());
							voyAmt.put("amt", tmp);
							voyAmt.put("description", provDescription);
							totList.add(voyAmt);
						}
		}else{
			for (int i = 0; i < GETBLLIST.size(); i++) {
				voyAmt = new HashMap();
				String tmp = "",provDescription="";
				HashMap<String, String> finalGeneric = weeklyPerformanceService.getFinalAmount(GETBLLIST.get(i).toString());
				for ( String key : finalGeneric.keySet()) {
					tmp =key;
					provDescription=provDescription+"\n"+finalGeneric.get(key);
				}
				voyAmt.put("voyage", obj);
				voyAmt.put("bl", GETBLLIST.get(i).toString());
				voyAmt.put("amt", tmp);
				voyAmt.put("description", provDescription);
				totList.add(voyAmt);
			}
		}
			
			voyAmt.put(obj, invAmount);
			// }
//			detaillist.add(voyAmt);
		}
		
		try {
			String voyage = "";
			for(HashMap<String, String> map : totList){
				if(!map.get("voyage").toString().equals(voyage)){
					voyage = map.get("voyage").toString();
					jdbcTemplate.update("delete from prov_frt_amt_voyage where voyage = '"+map.get("voyage").toString()+"' ");
				}

//				for (Map.Entry<String, String> entry : map.entrySet()) {
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.INSERT_PROV_AMT_FRT_INV, map.get("voyage").toString(), map.get("bl").toString(),map.get("amt").toString(),map.get("description").toString(),map.get("bl").toString());
//				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		}catch(Exception e){
			e.printStackTrace();
		}
		return voyAmt;
	
	}


	public List<InvoiceGenerationList> getInvoiceListFilter (ArrayList invoiceList, ArrayList missedBL,String obj){
		List<InvoiceGenerationList> List1 = new ArrayList<>();
		Iterator ite = invoiceList.iterator();
		while (ite.hasNext()) {
			InvoiceGenerateResultBean obj1 = (InvoiceGenerateResultBean) ite.next();
			InvoiceGenerationList newObj = new InvoiceGenerationList();
			
			if (obj1.getCheckalt() == false && obj1.getSubmitDisableMode() != null && obj1.getSubmitDisableMode().equalsIgnoreCase("No")) {
				newObj.setSubmitVesselName(obj.split("-")[0]);
				newObj.setSubmitVoyageId(obj);
				newObj.setCompanyCode(obj1.getCompanyCode());
				newObj.setTaxStatus(obj1.getTaxStatus());
				newObj.setSubmitShortMlo(obj1.getSubmitShortMlo());
				newObj.setSubmitMlo(obj1.getSubmitMlo());
				newObj.setSubmitPayer(obj1.getSubmitPayer());
				newObj.setsubmitShortPayer(obj1.getSubmitShortPayer());
				newObj.setSubmitPol(obj1.getSubmitPol());
				newObj.setSubmitPod(obj1.getSubmitPod());
				newObj.setSubmitSlot(obj1.getSubmitSlot());
				newObj.setSubmitShortSlot(obj1.getSubmitShortSlot());
				newObj.setSubmitBlno(obj1.getSubmitBlno());
				newObj.setSubmithidBlno(obj1.getSubmitHidBlno());
				newObj.setQuotationNo(obj1.getSubmitQuotationNo());
				newObj.setSailingDate(obj1.getSubmitSailingDate());
				newObj.setCurrency(obj1.getSubmitCurrency());
				newObj.setExRate(obj1.getSubmitex_rate());
				newObj.setSubmitTranshipment(obj1.getSubmitTranshipment());
				newObj.setQutoRemarks(obj1.getSubmitQuotRemarks());
				newObj.setFlsRemarks(obj1.getSubmitFLSRemarks());
				newObj.setsubmitDisableMode(obj1.getSubmitDisableMode());
				newObj.setSubmitSubSlot(obj1.getSubmitSubSlot());
				newObj.setSectorCode(obj1.getService());
				newObj.setSubmitLpo("");

				List1.add(newObj);

			} else {
				missedBL.add(obj1.getSubmitBlno());
			}
//			System.out.println(sb.toString());
		}
		return List1;
	}
	
	public Boolean checkGroupInvoice(InvoiceGenerationList invBean) {
		Boolean groupInvoice = false;
		String subSlotOFLoading = invBean.getSubmitSubSlot();
		String blPol = invBean.getSubmitPol();
		String blPod = invBean.getSubmitPod();
		String sector = invBean.getSectorCode();
		try {
			if ((((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL"))
					&& (blPol.matches("INMRM|INGOA|SAGT|JCT|CICT") && (blPod.matches("INMRM|INGOA|SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("IWCS"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL")) && (blPol.matches("INCOK") && (blPod.matches("SAGT|JCT|CICT"))) && sector
							.equalsIgnoreCase("IWCS"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL")) && (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector
							.equalsIgnoreCase("CCG SERVICE"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX")) && (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector.equalsIgnoreCase("IWCS"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX"))
							&& ((blPol.matches("INKRI") && (blPod.matches("SAGT|JCT|CICT"))) || (blPod.matches("INKRI") && (blPol.matches("SAGT|JCT|CICT")))) && sector
								.equalsIgnoreCase("CCG SERVICE"))
					|| ((subSlotOFLoading.equalsIgnoreCase("XPF"))
							&& ((blPol.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQBGT") && blPod.matches("AEJE1|AEJE2|AEJE3")) || (blPol.matches("AEJE1|AEJE2|AEJE3") && blPod
									.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQBGT"))) && sector.equalsIgnoreCase("UAE-UMQ")) || ((subSlotOFLoading.equalsIgnoreCase("XPF")) && ((blPol
					.matches("INVTZ") && blPod.matches("SAGT|JCT|CICT")) || (blPol.matches("SAGT|JCT|CICT") && blPod.matches("INVTZ")))))
					|| (subSlotOFLoading.equalsIgnoreCase("FPL"))) {
				groupInvoice = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return groupInvoice;
	}
	
	@RequestMapping(value = "/saveWPRReview")
	public @ResponseBody WeeklyPerformanceResultBean saveWPRReview(@RequestBody WeeklyPerformanceResultBean resltBean ) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		List<WeeklyPerformanceBean> lWeeklyPerformanceBean = resltBean.getlWeeklyPerformanceBean();
		List<WeeklyPerformanceBean> tpWeeklyPerformanceBean= resltBean.getTpWeeklyPerformanceBean();
		WeeklyPerformanceBean weeklyPerformanceBeanObj= resltBean.getWeeklyPerformanceBean();
		WeeklyPerformanceBean weeklyBean=weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
		weeklyPerformanceBeanObj.setFromDate(weeklyBean.getFromDate());
		weeklyPerformanceBeanObj.setToDate(weeklyBean.getToDate());
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			WeeklyPerformanceResultBean resBean = weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
			WeeklyPerformanceResultBean tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek());

//			if( (!tmpResBean.getFinReviewSaved() && userDetails.getUserId().equals("E108")) || ( (tmpResBean.getFinReviewSaved() || !tmpResBean.getFinReviewSaved() ) && !tmpResBean.getOpsReviewSaved() && userDetails.getUserId().matches("E180|E402") ) || ( ((tmpResBean.getFinReviewSaved() || !tmpResBean.getFinReviewSaved() ) && (tmpResBean.getOpsReviewSaved() || !tmpResBean.getOpsReviewSaved()) ) && !tmpResBean.getFinalReviewSaved() && userDetails.getUserId().equals("E046")  ) ){
			if( userDetails.getUserId().equals("E108") || userDetails.getUserId().matches("E180|E402|E1134")  || userDetails.getUserId().equals("E046") ){

				String obVoyList = "";
				for(int i=0;i<lWeeklyPerformanceBean.size();i++){
					obVoyList = obVoyList.isEmpty()? lWeeklyPerformanceBean.get(i).getVOYAGE_ID() : obVoyList+","+lWeeklyPerformanceBean.get(i).getVOYAGE_ID();
				}
				for(int i=0;i<tpWeeklyPerformanceBean.size();i++){
					obVoyList = obVoyList.isEmpty()? tpWeeklyPerformanceBean.get(i).getVOYAGE_ID() : obVoyList+","+tpWeeklyPerformanceBean.get(i).getVOYAGE_ID();
				}
			
				List<SelectivityBean> obSubSlotList = weeklyPerformanceService.getSubslotList(obVoyList);
				WeeklyPerformanceResultBean rsBean = weeklyPerformanceService.saveReview(lWeeklyPerformanceBean,tpWeeklyPerformanceBean, weeklyPerformanceBeanObj,obSubSlotList,obVoyList,userDetails,resltBean,tmpResBean.getIsReviewed());
				resltBean.setSuccess(rsBean.isSuccess());
				if(userDetails.getDepartmentName().equalsIgnoreCase("Finance")){
					resltBean.setFinReviewSaved(rsBean.isSuccess());
				}else if(userDetails.getDepartmentName().equalsIgnoreCase("OPERATION")){
					resltBean.setOpsReviewSaved(rsBean.isSuccess());
				}else if(userDetails.getUserId().equalsIgnoreCase("E046")){
					resltBean.setFinalReviewSaved(rsBean.isSuccess());
				}
			}else{
				resltBean.setSuccess(false);
//				resltBean.setErrors("Previous department review not done!");
				resltBean.setErrors("Not authorized to review!");
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resltBean;
	}
	
	@RequestMapping(value = "/ConsolidatedviewExcel")
	public @ResponseBody WeeklyPerformanceResultBean getConsolidatedviewExcel1(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		
		String Formcode = "F3799";
		String Exporttype=".xls";
		String ExportName="ConsolidatedWeeklyPerformance";
		try {
			System.out.println("weekly performance Consolidate excel");
			if (!userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().isEmpty()) {
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(), weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			} else {
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}

			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean = new WeeklyPerformanceResultBean();
			List<SelectivityBean> obSubSlotList = new ArrayList<>();

			Map voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
			String fileName = "ConsolidatedWeeklyPerformance-" + weeklyPerformanceBeanObj.getWeek() + ".xls";
			if (objWeeklyPerformance.getIsDatewise() != null && objWeeklyPerformance.getIsDatewise() == false && tmpResBean.getIsReviewed() == true
					&& (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag()))) {
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
				wprResultBean = weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				obSubSlotList = weeklyPerformanceService.getReviewedSubslotList(weeklyPerformanceBeanObj.getWeek(), weeklyPerformanceBeanObj.getYear());
				excellExport1(wprResultBean.getlWeeklyPerformanceBean(), wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances,
						weeklyPerformanceBeanObj.getSelectedDate(), weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName, wprResultBean.getVoyageList(),
						tmpResBean, voyAmount, obSubSlotList);
			} else {
				tmpResBean.setIsReviewed(false);
				String obVoyList = "";
				wprResultBean = weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj, 1);
				excellExport1(wprResultBean.getlWeeklyPerformanceBean(), wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances,
						weeklyPerformanceBeanObj.getSelectedDate(), weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName, wprResultBean.getVoyageList(),
						tmpResBean, voyAmount, obSubSlotList);
				for (int i = 0; i < wprResultBean.getlWeeklyPerformanceBean().size(); i++) {
					obVoyList = obVoyList.isEmpty() ? wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID()
							: obVoyList + "," + wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				for (int i = 0; i < wprResultBean.getTpWeeklyPerformanceBean().size(); i++) {
					obVoyList = obVoyList.isEmpty() ? wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID()
							: obVoyList + "," + wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				obSubSlotList = weeklyPerformanceService.getSubslotList(obVoyList);
			}

			String tpVoyList = "";

			objWeeklyPerformance.setSuccess(true);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objWeeklyPerformance;
	}
	
	@RequestMapping(value = "/ConsolidatedviewExcelLikePWPR")
	public @ResponseBody WeeklyPerformanceResultBean getConsolidatedviewExcel1LikePWPR(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		
		String Formcode = "F0202";
		String Exporttype=".xls";
		String ExportName="ConsolidatedWeeklyPerformance";
		try {
			System.out.println("weekly performance Consolidate excel");
			if (!userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().isEmpty()) {
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(), weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			} else {
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}

			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean = new WeeklyPerformanceResultBean();
			List<SelectivityBean> obSubSlotList = new ArrayList<>();

			Map voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
			String fileName = "ConsolidatedWeeklyPerformance-" + weeklyPerformanceBeanObj.getWeek() + ".xls";
			if (objWeeklyPerformance.getIsDatewise() != null && objWeeklyPerformance.getIsDatewise() == false && tmpResBean.getIsReviewed() == true
					&& (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag()))) {
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
				wprResultBean = weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				obSubSlotList = weeklyPerformanceService.getReviewedSubslotList(weeklyPerformanceBeanObj.getWeek(), weeklyPerformanceBeanObj.getYear());
				excellExport1(wprResultBean.getlWeeklyPerformanceBean(), wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances,
						weeklyPerformanceBeanObj.getSelectedDate(), weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName, wprResultBean.getVoyageList(),
						tmpResBean, voyAmount, obSubSlotList);
			} else {
				tmpResBean.setIsReviewed(false);
				String obVoyList = "";
				wprResultBean = weeklyPerformanceService.getWeeklyPerformancePendingWprList(weeklyPerformanceBeanObj,1);
				excellExport1(wprResultBean.getlWeeklyPerformanceBean(), wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances,
						weeklyPerformanceBeanObj.getSelectedDate(), weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName, wprResultBean.getVoyageList(),
						tmpResBean, voyAmount, obSubSlotList);
				for (int i = 0; i < wprResultBean.getlWeeklyPerformanceBean().size(); i++) {
					obVoyList = obVoyList.isEmpty() ? wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID()
							: obVoyList + "," + wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				for (int i = 0; i < wprResultBean.getTpWeeklyPerformanceBean().size(); i++) {
					obVoyList = obVoyList.isEmpty() ? wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID()
							: obVoyList + "," + wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				obSubSlotList = weeklyPerformanceService.getSubslotList(obVoyList);
			}

			String tpVoyList = "";

			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0202","","CONSOLIDATED EXPORT EXCEL");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);
		return objWeeklyPerformance;
	}
	
	@RequestMapping(value = "/ConsolidatedviewExcelOpr")
	public @ResponseBody WeeklyPerformanceResultBean getConsolidatedviewExcelOpr(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		
		String Formcode = "F3799";
		String Exporttype=".xls";
		String ExportName="ConsolidatedWeeklyPerformanceOpr";
		try {
			System.out.println("weekly performance Consolidate excel");
			if (!userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().isEmpty()) {
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(), weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			} else {
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}

			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean = new WeeklyPerformanceResultBean();
			List<SelectivityBean> obSubSlotList = new ArrayList<>();

			Map voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
			String fileName = "ConsolidatedWeeklyPerformanceOpr-" + weeklyPerformanceBeanObj.getWeek() + ".xls";
			if (objWeeklyPerformance.getIsDatewise() != null && objWeeklyPerformance.getIsDatewise() == false && tmpResBean.getIsReviewed() == true
					&& (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag()))) {
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
				wprResultBean = weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				obSubSlotList = weeklyPerformanceService.getReviewedSubslotList(weeklyPerformanceBeanObj.getWeek(), weeklyPerformanceBeanObj.getYear());
				excellExport1(wprResultBean.getlWeeklyPerformanceBean(), wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances,
						weeklyPerformanceBeanObj.getSelectedDate(), weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName, wprResultBean.getVoyageList(),
						tmpResBean, voyAmount, obSubSlotList);
			} else {
				tmpResBean.setIsReviewed(false);
				String obVoyList = "";
				wprResultBean = weeklyPerformanceService.getWeeklyPerformanceList1(weeklyPerformanceBeanObj, 1);
				excellExport1(wprResultBean.getlWeeklyPerformanceBean(), wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances,
						weeklyPerformanceBeanObj.getSelectedDate(), weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName, wprResultBean.getVoyageList(),
						tmpResBean, voyAmount, obSubSlotList);
				for (int i = 0; i < wprResultBean.getlWeeklyPerformanceBean().size(); i++) {
					obVoyList = obVoyList.isEmpty() ? wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID()
							: obVoyList + "," + wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				for (int i = 0; i < wprResultBean.getTpWeeklyPerformanceBean().size(); i++) {
					obVoyList = obVoyList.isEmpty() ? wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID()
							: obVoyList + "," + wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				obSubSlotList = weeklyPerformanceService.getSubslotList(obVoyList);
			}

			String tpVoyList = "";

			objWeeklyPerformance.setSuccess(true);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error", e);
			
		}
		return objWeeklyPerformance;
	}
	
	@RequestMapping(value = "/ConsolidatedviewExcelOprLikePWPR")
	public @ResponseBody WeeklyPerformanceResultBean getConsolidatedviewExcelOprLikePWPR(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		WeeklyPerformanceResultBean objWeeklyPerformance = new WeeklyPerformanceResultBean();
		WeeklyPerformanceResultBean tmpResBean = new WeeklyPerformanceResultBean();
		WeeklyPerformanceBean objWeeklyPerformances = new WeeklyPerformanceBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		
		
		String Formcode = "F0202";
		String Exporttype=".xls";
		String ExportName="ConsolidatedWeeklyPerformanceOpr";
		try {
			System.out.println("weekly performance Consolidate excel");
			if (!userDetails.getCompanyCode().equals("C0028") && weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().isEmpty()) {
				tmpResBean = weeklyPerformanceService.getCheckReviewed(weeklyPerformanceBeanObj.getYear(), weeklyPerformanceBeanObj.getWeek());
				objWeeklyPerformance.setIsDatewise(false);
			} else {
				tmpResBean.setIsReviewed(false);
				objWeeklyPerformance.setIsDatewise(true);
			}

			objWeeklyPerformances = weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(objWeeklyPerformances.getFromDate());
			weeklyPerformanceBeanObj.setToDate(objWeeklyPerformances.getToDate());
			WeeklyPerformanceResultBean wprResultBean = new WeeklyPerformanceResultBean();
			List<SelectivityBean> obSubSlotList = new ArrayList<>();

			Map voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
			String fileName = "ConsolidatedWeeklyPerformanceOpr-" + weeklyPerformanceBeanObj.getWeek() + ".xls";
			if (objWeeklyPerformance.getIsDatewise() != null && objWeeklyPerformance.getIsDatewise() == false && tmpResBean.getIsReviewed() == true
					&& (tmpResBean.getTpFlag().equals(weeklyPerformanceBeanObj.getTpFlag()))) {
				weeklyPerformanceBeanObj.setTpFlag(tmpResBean.getTpFlag());
				wprResultBean = weeklyPerformanceService.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
				obSubSlotList = weeklyPerformanceService.getReviewedSubslotList(weeklyPerformanceBeanObj.getWeek(), weeklyPerformanceBeanObj.getYear());
				excellExport1(wprResultBean.getlWeeklyPerformanceBean(), wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances,
						weeklyPerformanceBeanObj.getSelectedDate(), weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName, wprResultBean.getVoyageList(),
						tmpResBean, voyAmount, obSubSlotList);
			} else {
				tmpResBean.setIsReviewed(false);
				String obVoyList = "";
				wprResultBean = weeklyPerformanceService.getWeeklyPerformancePendingWprList1(weeklyPerformanceBeanObj, 1);
				excellExport1(wprResultBean.getlWeeklyPerformanceBean(), wprResultBean.getTpWeeklyPerformanceBean(), ConfigurationProps.exportFilesPath, objWeeklyPerformances,
						weeklyPerformanceBeanObj.getSelectedDate(), weeklyPerformanceBeanObj.getCompanyCode(), weeklyPerformanceBeanObj, fileName, wprResultBean.getVoyageList(),
						tmpResBean, voyAmount, obSubSlotList);
				for (int i = 0; i < wprResultBean.getlWeeklyPerformanceBean().size(); i++) {
					obVoyList = obVoyList.isEmpty() ? wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID()
							: obVoyList + "," + wprResultBean.getlWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				for (int i = 0; i < wprResultBean.getTpWeeklyPerformanceBean().size(); i++) {
					obVoyList = obVoyList.isEmpty() ? wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID()
							: obVoyList + "," + wprResultBean.getTpWeeklyPerformanceBean().get(i).getVOYAGE_ID();
				}
				obSubSlotList = weeklyPerformanceService.getSubslotList(obVoyList);
			}

			String tpVoyList = "";

			objWeeklyPerformance.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error", e);
			
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0202","","CONSOLIDATED EXPORT EXCEL(Operations)");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);
		return objWeeklyPerformance;
	}

	public void excellExport1(List<WeeklyPerformanceBean> ob, List<WeeklyPerformanceBean> tp, String filePath, WeeklyPerformanceBean weeklyPerformanceBeanObj, String weekDate,
			String companyCode, WeeklyPerformanceBean weeklyPerformanceBeanReqObj, String fileName, String voyageStr, WeeklyPerformanceResultBean resBeanReviewed, Map voyAmount,
			List<SelectivityBean> obSubSlotList2) {
		FileInputStream fileInputStream = null;

		try {
			String obVoyList = "";
			String allVoyList = "";
			for (int i = 0; i < ob.size(); i++) {
				allVoyList = allVoyList.isEmpty() ? ob.get(i).getVOYAGE_ID() : allVoyList + "," + ob.get(i).getVOYAGE_ID();
				obVoyList = obVoyList.isEmpty() ? ob.get(i).getVOYAGE_ID() : obVoyList + "," + ob.get(i).getVOYAGE_ID();
			}
			for (int i = 0; i < tp.size(); i++) {
				allVoyList = allVoyList.isEmpty() ? tp.get(i).getVOYAGE_ID() : allVoyList + "," + tp.get(i).getVOYAGE_ID();
			}

			List<SelectivityBean> obSubSlotList = new ArrayList<>();
			if (resBeanReviewed.getIsReviewed()) {
				obSubSlotList2 = weeklyPerformanceService.getReviewedSubslotList(weeklyPerformanceBeanReqObj.getWeek(), weeklyPerformanceBeanReqObj.getYear());
			} else {
				obSubSlotList = weeklyPerformanceService.getSubslotList(allVoyList);
			}
			List<Map<String, Object>> provDetails = weeklyPerformanceService.getProvDetailsBreakUp(allVoyList);

			Map dirUtiLeg = weeklyPerformanceService.getDirectionUtilization_leg_wise();

			Map wgtDirUtiLeg = weeklyPerformanceService.getWgtDirectionUtilization_leg_wise();

			List<Map<String, Object>> utilzBreakupDtl = weeklyPerformanceService.getutilizationBreakup(obVoyList);

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			/*
			 * XSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style1.setFillForegroundColor(new XSSFColor(new java.awt.Color(64, 249, 249)));
			my_style1.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font2 = workbook.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Weekly Performance");

			// set main header
			setExcelMainHeader1(excelSheet, my_style, weeklyPerformanceBeanObj, my_style1, obSubSlotList);

			// setExcelMainHeader1(excelSheet, my_style1);
			// set header
			setExcelHeader1(excelSheet, my_style1, obSubSlotList);

			// set Data
			setExcelRows1(workbook, excelSheet, obSubSlotList, ob, tp, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7, voyAmount,dirUtiLeg, wgtDirUtiLeg, resBeanReviewed,
					weeklyPerformanceBeanReqObj);

			writeExcel1(workbook, filePath, fileName);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	public void setExcelMainHeader1(XSSFSheet excelSheet, XSSFCellStyle my_style, WeeklyPerformanceBean objWeeklyPerformanceBean, XSSFCellStyle my_style1,
			List<SelectivityBean> subSlotList) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 9 + subSlotList.size()));// last
																							// column
																							// (0-based)

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("WEEKLY PERFORMANCE REPORT WEEK #" + objWeeklyPerformanceBean.getWeek());
		cell.setCellStyle(my_style);
		Row row1 = excelSheet.createRow((short) 2);
		excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 9 + subSlotList.size()));

		Cell cel2 = row1.createCell((short) 0);
		cel2.setCellValue("Voyages Completed between " + objWeeklyPerformanceBean.getFromDate() + " to " + objWeeklyPerformanceBean.getToDate());
		cel2.setCellStyle(my_style1);
	}

	public void setExcelHeader1(XSSFSheet excelSheet, XSSFCellStyle my_style1, List<SelectivityBean> subSlotList) {
		try {

			Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			Row row2 = excelSheet.createRow((short) 4);
			row2.setHeight((short) 350);
			Row row3 = excelSheet.createRow((short) 5);
			row3.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SECTOR");
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 0, (short) 0));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VOYAGE");
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 1, (short) 1));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORT ROTATION");
			excelSheet.setColumnWidth(2, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 2, (short) 2));

			int colCount = 3;

			cell1 = row1.createCell((short) colCount);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R/V DAYS");
			excelSheet.setColumnWidth(2, (short) ((30 * 15) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount, (short) colCount + 1));

			Cell cell2 = row3.createCell((short) colCount);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("PROFORMA");

			cell2 = row3.createCell((short) colCount + 1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("PERFORMED");

			cell1 = row1.createCell((short) colCount + 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total TEUS");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount + 2, (short) colCount + 2));

			cell1 = row1.createCell((short) colCount + 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("REVENUE");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount + 3, (short) colCount + 3));

			cell1 = row1.createCell((short) colCount + 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("COST");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount + 4, (short) colCount + 4));

			cell1 = row1.createCell((short) colCount + 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("P&L");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount + 5, (short) colCount + 5));

			cell1 = row1.createCell((short) colCount + 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Utilization");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 3, colCount + 6, (short) colCount + 13));

			cell1 = row2.createCell((short) colCount + 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("EB %");
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount + 6, (short) colCount + 7));

			cell1 = row2.createCell((short) colCount + 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WB %");
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount + 8, (short) colCount + 9));

			cell1 = row2.createCell((short) colCount + 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NB %");
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount + 10, (short) colCount + 11));

			cell1 = row2.createCell((short) colCount + 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SB %");
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount + 12, (short) colCount + 13));

			cell1 = row3.createCell((short) colCount + 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");

			cell1 = row3.createCell((short) colCount + 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");

			cell1 = row3.createCell((short) colCount + 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");

			cell1 = row3.createCell((short) colCount + 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");

			cell1 = row3.createCell((short) colCount + 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");

			cell1 = row3.createCell((short) colCount + 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");

			cell1 = row3.createCell((short) colCount + 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");

			cell1 = row3.createCell((short) colCount + 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows1(XSSFWorkbook workbook, XSSFSheet excelSheet, List<SelectivityBean> subslotList, List<WeeklyPerformanceBean> objWeeklyPerformance,
			List<WeeklyPerformanceBean> TPdetails, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6,
			XSSFCellStyle my_style7,Map voyAmount, Map dirUti, Map wgtDirUtiLeg, WeeklyPerformanceResultBean resBeanReviewed, WeeklyPerformanceBean weeklyPerformanceBeanReqObj) {
		// TODO Auto-generated method stub
		int record = 6, sno = 1;
		String companyCodeXl = "", thirdParty = "";

		XSSFCellStyle tmp_my_style2 = workbook.createCellStyle();
		tmp_my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		tmp_my_style2.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style2.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		XSSFCellStyle tmp_my_style3 = workbook.createCellStyle();
		tmp_my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		tmp_my_style3.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style3.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font fonts = workbook.createFont();

		fonts.setFontName("Arial");
		fonts.setFontHeight((short) 200);
		fonts.setColor(HSSFColor.RED.index);
		fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
		// font3.setfonts
		fonts.setFontHeightInPoints((short) 12);
		tmp_my_style3.setFont(fonts);

		/**
		 * Style For Focus on differentiate Income or Expenses
		 */
		XSSFCellStyle tmp_my_style4 = workbook.createCellStyle();
		tmp_my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		tmp_my_style4.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font2 = workbook.createFont();

		font2.setFontName("Arial");
		font2.setFontHeight((short) 200);
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font2.setFontHeightInPoints((short) 10);
		tmp_my_style4.setFont(font2);

		/**
		 * Style For Focus on differentiate Income or Expenses
		 */
		XSSFCellStyle tmp_my_style5 = workbook.createCellStyle();
		tmp_my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		tmp_my_style5.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style5.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font3 = workbook.createFont();

		font3.setFontName("Arial");
		font3.setFontHeight((short) 200);
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font3.setFontHeightInPoints((short) 10);
		tmp_my_style5.setFont(font3);

		XSSFCellStyle tmp_my_style6 = workbook.createCellStyle();
		tmp_my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		tmp_my_style6.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style6.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font6 = workbook.createFont();

		font6.setFontName("Arial");
		font6.setFontHeight((short) 200);
		font6.setColor(HSSFColor.BLACK.index);
		font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
		// font3.setfonts
		font6.setFontHeightInPoints((short) 12);
		tmp_my_style6.setFont(font6);

		XSSFCellStyle tmp_my_style7 = workbook.createCellStyle();
		tmp_my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		tmp_my_style7.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style7.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font7 = workbook.createFont();

		font7.setFontName("Arial");
		font7.setFontHeight((short) 200);
		font7.setColor(HSSFColor.BLACK.index);
		font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
		// font3.setfonts
		font7.setFontHeightInPoints((short) 10);
		tmp_my_style7.setFont(font7);

		XSSFCellStyle tmp_my_style5_prov_amt = workbook.createCellStyle();
		tmp_my_style5_prov_amt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		tmp_my_style5_prov_amt.setFillForegroundColor(IndexedColors.CORNFLOWER_BLUE.getIndex());
		tmp_my_style5_prov_amt.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font3provamt = workbook.createFont();

		font3provamt.setFontName("Arial");
		font3provamt.setFontHeight((short) 200);
		font3provamt.setColor(HSSFColor.BLACK.index);
		font3provamt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font3provamt.setFontHeightInPoints((short) 10);
		tmp_my_style5_prov_amt.setFont(font3provamt);
		try {
			int j = 5;
			int teusTotalCellPosition = 5;
			double performa = 0;
			double performed = 0;
			double teus = 0;
			double teus1 = 0;
			double teus2 = 0;
			double revenue = 0;
			double cost = 0;
			double pl = 0;
			double revenue1 = 0;
			double revenue2 = 0;
			double cost1 = 0;
			double cost2 = 0;
			double pl1 = 0;
			double pl2 = 0;
			double provAmount = 0;
			double provcost = 0;
			double totRevAmount = 0;
			double totRevAmountTotal = 0;
			double performaTotal = 0;
			double performedTotal = 0;
			double teusTotal = 0;
			double revenueTotal = 0;
			double costTotal = 0;
			double plTotal = 0;
			double provAmountTotal = 0;
			double provcostTotal = 0;
			double totCostAmount = 0, totCostAmountTotal = 0;
			DecimalFormat df = new DecimalFormat("##.00");
			int indexValue = 0;
			DataFormat df1 = workbook.createDataFormat();
			// my_style7.setDataFormat(df1.getFormat("$#,#0"));
			excelSheet.addMergedRegion(new CellRangeAddress(record, (short) record, 0, (short) 10));

			if (objWeeklyPerformance != null && objWeeklyPerformance.size() > 0) {
				Row row3 = excelSheet.createRow((short) record++);
				Cell cell2 = row3.createCell((short) 0);
				cell2.setCellStyle(my_style3);
				cell2.setCellValue("MARSALINER, Dubai");
				performa = 0;
				performed = 0;
				teus = 0;
				revenue = 0;
				cost = 0;
				pl = 0;
				for (WeeklyPerformanceBean objWeeklyPerformances : objWeeklyPerformance) {

					Row row2 = excelSheet.createRow((short) record++);
					Cell cell1 = row2.createCell((short) 0);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style2);
					} else {
						cell1.setCellStyle(my_style4);
					}
					cell1.setCellValue(objWeeklyPerformances.getSECTOR_ID());

					cell1 = row2.createCell((short) 1);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style4);
					} else {
						cell1.setCellStyle(my_style4);
					}
					cell1.setCellValue(objWeeklyPerformances.getVOYAGE_ID());

					cell1 = row2.createCell((short) 2);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style4);
					} else {
						cell1.setCellStyle(my_style4);
					}
					cell1.setCellValue(objWeeklyPerformances.getPORT_ROTATION());

					int colCount = 3;
					int slotTotalTeus = 0;

					for (int k = 0; k < subslotList.size(); k++) {
						cell1 = row2.createCell((short) colCount);
						if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
							cell1.setCellStyle(tmp_my_style5);
						} else {
							cell1.setCellStyle(my_style5);
						}
						int val = 0;
						if (resBeanReviewed.getIsReviewed()) {
							val = weeklyPerformanceService.getReviewedSubslotTeus(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getId(),
									weeklyPerformanceBeanReqObj.getWeek(), weeklyPerformanceBeanReqObj.getYear());
						} else {
							val = weeklyPerformanceService.getSubslotTeus(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getId());
						}
						System.out.println("Voyage-" + objWeeklyPerformances.getVOYAGE_ID() + "-Subslot-" + subslotList.get(k).getId() + "-Val-" + val);
						cell1.setCellValue(val);
						slotTotalTeus = val + slotTotalTeus;
						// colCount++;
					}
					String amt = (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());		
					cell1 = row2.createCell((short) colCount);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style5);
					} else {
						cell1.setCellStyle(my_style5);
					}
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPROFORMA()));
					performa = performa + Double.parseDouble(objWeeklyPerformances.getPROFORMA());
					performaTotal += Double.parseDouble(objWeeklyPerformances.getPROFORMA());

					cell1 = row2.createCell((short) colCount + 1);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style5);
					} else {
						cell1.setCellStyle(my_style5);
					}
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPERFORMED()));
					performed = performed + Double.parseDouble(objWeeklyPerformances.getPERFORMED());
					performedTotal = performedTotal + Double.parseDouble(objWeeklyPerformances.getPERFORMED());

					cell1 = row2.createCell((short) colCount + 2);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style5);
					} else {
						cell1.setCellStyle(my_style5);
					}
					cell1.setCellValue(Double.parseDouble(slotTotalTeus + ""));
					teus = teus + Double.parseDouble(slotTotalTeus + "");
					teusTotal = teusTotal + Double.parseDouble(slotTotalTeus + "");
					teusTotalCellPosition = colCount;

					cell1 = row2.createCell((short) colCount + 3);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style5);
					} else {
						cell1.setCellStyle(my_style5);
					}
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getRevenue()));
					revenue = revenue + Double.parseDouble(objWeeklyPerformances.getRevenue());
					revenueTotal = revenueTotal + Double.parseDouble(objWeeklyPerformances.getRevenue());

					cell1 = row2.createCell((short) colCount + 4);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style5);
					} else {
						cell1.setCellStyle(my_style5);
					}
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getCost()));
					System.out.println(objWeeklyPerformances.getCost());
					cost = cost + Double.parseDouble(objWeeklyPerformances.getCost());
					costTotal = costTotal + Double.parseDouble(objWeeklyPerformances.getCost());

					cell1 = row2.createCell((short) colCount + 5);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style5);
					} else {
						cell1.setCellStyle(my_style5);
					}
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					if (resBeanReviewed.getIsReviewed()) {
						cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss()));
						System.out.println(pl);
						pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()));
						System.out.println(pl);
						plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()));

					} else {
						cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + Double.parseDouble((amt == null || amt.isEmpty()) ? "0.0" : amt)
								- (objWeeklyPerformances.getProvisionalCost()));
						pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + (Double.parseDouble((amt == null || amt.isEmpty()) ? "0.0" : amt))
								- (objWeeklyPerformances.getProvisionalCost()));
						plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + (Double.parseDouble(amt == null || amt.isEmpty() ? "0.0" : amt))
								- (objWeeklyPerformances.getProvisionalCost()));
					}

					cell1 = row2.createCell((short) colCount + 6);
					amt = "0";
					amt = (String) dirUti.get(objWeeklyPerformances.getVOYAGE_ID());
					String wgtUti = (String) wgtDirUtiLeg.get(objWeeklyPerformances.getVOYAGE_ID());

					if ((amt == null || amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty())) {
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 7);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 8);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 9);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 10);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

					} else if ((amt == null || amt.isEmpty()) && (wgtUti != null && !wgtUti.isEmpty())) {
						String all[] = wgtUti.split("-");
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 7);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[0]) + "%");

						cell1 = row2.createCell((short) colCount + 8);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 9);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1]) + "%");

						cell1 = row2.createCell((short) colCount + 10);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2]) + "%");

						cell1 = row2.createCell((short) colCount + 12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3]) + "%");
					} else if ((amt != null && !amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty())) {
						String all[] = amt.split("-");
						cell1.setCellValue(Double.parseDouble(all[0]) + "%");

						cell1 = row2.createCell((short) colCount + 7);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 8);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1]) + "%");

						cell1 = row2.createCell((short) colCount + 9);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 10);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2]) + "%");

						cell1 = row2.createCell((short) colCount + 11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3]) + "%");

						cell1 = row2.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");
					} else if (amt != null && !amt.isEmpty() && wgtUti != null && !wgtUti.isEmpty()) {
						String all[] = amt.split("-");
						String allwgt[] = wgtUti.split("-");
						cell1.setCellValue(Double.parseDouble(all[0]) + "%");

						cell1 = row2.createCell((short) colCount + 7);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[0]) + "%");

						cell1 = row2.createCell((short) colCount + 8);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1]) + "%");

						cell1 = row2.createCell((short) colCount + 9);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[1]) + "%");

						cell1 = row2.createCell((short) colCount + 10);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2]) + "%");

						cell1 = row2.createCell((short) colCount + 11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[2]) + "%");

						cell1 = row2.createCell((short) colCount + 12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3]) + "%");

						cell1 = row2.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[3]) + "%");
					}

					j = j + 1;

				}
				indexValue = record++;
				Row row5 = excelSheet.createRow((short) indexValue);
				excelSheet.addMergedRegion(new CellRangeAddress(indexValue, (short) indexValue, 0, (short) 4));
				Cell cell3 = row5.createCell((short) 0);
				cell3.setCellStyle(my_style7);
				cell3.setCellValue("OWN & JV SERVICES TOTAL");

				cell3 = row5.createCell((short) teusTotalCellPosition + 2);
				cell3.setCellStyle(my_style7);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(teus);

				cell3 = row5.createCell((short) teusTotalCellPosition + 3);
				cell3.setCellStyle(my_style7);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(revenue);

				cell3 = row5.createCell((short) teusTotalCellPosition + 4);
				cell3.setCellStyle(my_style7);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(cost);

				cell3 = row5.createCell((short) teusTotalCellPosition + 5);
				cell3.setCellStyle(my_style7);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(pl);

			}

			if (TPdetails != null && TPdetails.size() > 0) {

				excelSheet.addMergedRegion(new CellRangeAddress(record, (short) record, 0, (short) 10));
				Row row4 = excelSheet.createRow((short) record++);
				Cell cell0 = row4.createCell((short) 0);
				cell0.setCellStyle(my_style3);
				cell0.setCellValue(" 3rd Party");
				teus2 = 0;
				revenue1 = 0;
				cost1 = 0;
				provcost = 0;
				pl1 = 0;
				provAmount = 0;
				totRevAmount = 0;
				totCostAmount = 0;
				Map voyAmountPOL = weeklyPerformanceService.getProvFrtInvAmtPOLWise();
				
				String tpService = "";int tprowindex=0;
				double tp_sub_teus=0,tp_sub_rev=0,tp_sub_cost=0,tp_sub_p_l=0;
				for (WeeklyPerformanceBean objWeeklyPerformances : TPdetails) {
					int slotTotalTeus = 0;
					
					String amt = "";
					if(weeklyPerformanceBeanReqObj.getTpFlag()!=null && weeklyPerformanceBeanReqObj.getTpFlag().equals("P")){
						amt =  (String) voyAmountPOL.get(objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence());
					}else{
						amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
					}
					if( (tprowindex==0 || tpService.equalsIgnoreCase( objWeeklyPerformances.getSECTOR_ID())) && tprowindex!= TPdetails.size()-1 ) {
						for (int k = 0; k < subslotList.size(); k++) {
							int val = 0;
							if (resBeanReviewed.getIsReviewed()) {
								val = weeklyPerformanceService.getSubslotTeusByPol(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getId(),
										weeklyPerformanceBeanReqObj.getWeek(), weeklyPerformanceBeanReqObj.getYear());
							} else {
								val = weeklyPerformanceService.getSubslotTeus(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getId());
							}
							slotTotalTeus = val + slotTotalTeus;
						}
						
						tpService = objWeeklyPerformances.getSECTOR_ID();
						tp_sub_teus=tp_sub_teus+slotTotalTeus;
						tp_sub_rev=tp_sub_rev+Double.parseDouble(objWeeklyPerformances.getRevenue());
						tp_sub_cost=tp_sub_cost+Double.parseDouble(objWeeklyPerformances.getCost());
						tp_sub_p_l=tp_sub_p_l+  (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + (Double.parseDouble((amt == null || amt.isEmpty()) ? "0.0" : amt))
								- (objWeeklyPerformances.getProvisionalCost()));
					}else if(tprowindex!=0 && !tpService.equalsIgnoreCase( objWeeklyPerformances.getSECTOR_ID()) ) {
						Row row2 = excelSheet.createRow((short) record++);
						excelSheet.addMergedRegion(new CellRangeAddress(record, (short) record, 0, (short) 4));

						Cell cell1 = row2.createCell((short) 0);
						if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
							cell1.setCellStyle(tmp_my_style2);
						} else {
							cell1.setCellStyle(my_style4);
						}
						cell1.setCellValue(tpService);
						int colCount = 3;
						cell1 = row2.createCell((short) colCount + 2);
						if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
							cell1.setCellStyle(tmp_my_style5);
						} else {
							cell1.setCellStyle(my_style5);
						}

						cell1.setCellValue(tp_sub_teus);
						teus1 = teus1 + tp_sub_teus;
						teusTotal = teusTotal + tp_sub_teus;
						
						cell1 = row2.createCell((short) colCount + 3);
						if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
							cell1.setCellStyle(tmp_my_style5);
						} else {
							cell1.setCellStyle(my_style5);
						}
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(tp_sub_rev);
						revenue1 = revenue1 + tp_sub_rev;
						revenueTotal = revenueTotal + tp_sub_rev;

						cell1 = row2.createCell((short) colCount + 4);
							cell1.setCellStyle(my_style5);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(tp_sub_cost);
						cost1 = cost1 + tp_sub_cost;
						costTotal = costTotal + tp_sub_cost;

						cell1 = row2.createCell((short) colCount + 5);
						cell1.setCellStyle(my_style5);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(tp_sub_p_l);
						
						pl1 = pl1 + (tp_sub_p_l);
						plTotal = plTotal + (tp_sub_p_l);

						
						cell1 = row2.createCell((short) colCount + 6);
						amt = "0";

							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 7);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 8);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 9);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 10);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 11);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 12);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 13);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							slotTotalTeus = 0;
							for (int k = 0; k < subslotList.size(); k++) {
								int val = 0;
								if (resBeanReviewed.getIsReviewed()) {
									val = weeklyPerformanceService.getSubslotTeusByPol(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getId(),
											weeklyPerformanceBeanReqObj.getWeek(), weeklyPerformanceBeanReqObj.getYear());
								} else {
									val = weeklyPerformanceService.getSubslotTeus(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getId());
								}
								slotTotalTeus = val + slotTotalTeus;
							}
							
							
							if(weeklyPerformanceBeanReqObj.getTpFlag()!=null && weeklyPerformanceBeanReqObj.getTpFlag().equals("P")){
								amt =  (String) voyAmountPOL.get(objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence());
							}else{
								amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
							}
							tpService = objWeeklyPerformances.getSECTOR_ID();
							tp_sub_teus=0;
							tp_sub_rev=0;
							tp_sub_cost=0;
							tp_sub_p_l=0;
							tp_sub_teus=slotTotalTeus;
							tp_sub_rev=Double.parseDouble(objWeeklyPerformances.getRevenue());
							tp_sub_cost=Double.parseDouble(objWeeklyPerformances.getCost());
							tp_sub_p_l= (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + (Double.parseDouble((amt == null || amt.isEmpty()) ? "0.0" : amt))
									- (objWeeklyPerformances.getProvisionalCost()));
						// }
						j = j + 1;
					}else if( tprowindex== TPdetails.size()-1 && tpService.equalsIgnoreCase( objWeeklyPerformances.getSECTOR_ID()) ){
						for (int k = 0; k < subslotList.size(); k++) {
							int val = 0;
							if (resBeanReviewed.getIsReviewed()) {
								val = weeklyPerformanceService.getSubslotTeusByPol(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getId(),
										weeklyPerformanceBeanReqObj.getWeek(), weeklyPerformanceBeanReqObj.getYear());
							} else {
								val = weeklyPerformanceService.getSubslotTeus(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getId());
							}
							slotTotalTeus = val + slotTotalTeus;
						}
						
						if(weeklyPerformanceBeanReqObj.getTpFlag()!=null && weeklyPerformanceBeanReqObj.getTpFlag().equals("P")){
							amt =  (String) voyAmountPOL.get(objWeeklyPerformances.getVOYAGE_ID()+"-"+objWeeklyPerformances.getPORT_ROTATION()+"-"+objWeeklyPerformances.getPortSequence());
						}else{
							amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
						}
						tpService = objWeeklyPerformances.getSECTOR_ID();
						tp_sub_teus = tp_sub_teus+slotTotalTeus;
						tp_sub_rev=tp_sub_rev+Double.parseDouble(objWeeklyPerformances.getRevenue());
						tp_sub_cost=tp_sub_cost+Double.parseDouble(objWeeklyPerformances.getCost());
						tp_sub_p_l=tp_sub_p_l+  (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + (Double.parseDouble((amt == null || amt.isEmpty()) ? "0.0" : amt))
								- (objWeeklyPerformances.getProvisionalCost()));
						
						
						Row row2 = excelSheet.createRow((short) record++);
						excelSheet.addMergedRegion(new CellRangeAddress(record, (short) record, 0, (short) 4));

						Cell cell1 = row2.createCell((short) 0);
						if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
							cell1.setCellStyle(tmp_my_style2);
						} else {
							cell1.setCellStyle(my_style4);
						}
						cell1.setCellValue(tpService);
						int colCount = 3;
						cell1 = row2.createCell((short) colCount + 2);
						if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
							cell1.setCellStyle(tmp_my_style5);
						} else {
							cell1.setCellStyle(my_style5);
						}

						cell1.setCellValue(Double.parseDouble(slotTotalTeus + ""));
						teus1 = teus1 + Double.parseDouble(slotTotalTeus + "");
						teusTotal = teusTotal + Double.parseDouble(slotTotalTeus + "");
						
						cell1 = row2.createCell((short) colCount + 3);
						if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
							cell1.setCellStyle(tmp_my_style5);
						} else {
							cell1.setCellStyle(my_style5);
						}
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(tp_sub_rev);
						revenue1 = revenue1 + tp_sub_rev;
						revenueTotal = revenueTotal + tp_sub_rev;

						cell1 = row2.createCell((short) colCount + 4);
							cell1.setCellStyle(my_style5);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(tp_sub_cost);
						cost1 = cost1 + tp_sub_cost;
						costTotal = costTotal + tp_sub_cost;

						cell1 = row2.createCell((short) colCount + 5);
						cell1.setCellStyle(my_style5);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(tp_sub_p_l);
						
						pl1 = pl1 + (tp_sub_p_l);
						plTotal = plTotal + (tp_sub_p_l);

						
						cell1 = row2.createCell((short) colCount + 6);
						amt = "0";

							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 7);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 8);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 9);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 10);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 11);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 12);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");

							cell1 = row2.createCell((short) colCount + 13);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble("0.0") + "%");
						
					}
					tprowindex++;
					String voyage = "";
				}
				indexValue = record++;
				Row row5 = excelSheet.createRow((short) indexValue);
				excelSheet.addMergedRegion(new CellRangeAddress(indexValue, (short) indexValue, 0, (short) 4));
				Cell cell3 = row5.createCell((short) 0);
				cell3.setCellStyle(my_style7);
				cell3.setCellValue("3RD PARTY SERVICES TOTAL");

				cell3 = row5.createCell((short) teusTotalCellPosition + 2);
				cell3.setCellStyle(my_style7);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(teus1);

				cell3 = row5.createCell((short) teusTotalCellPosition + 3);
				cell3.setCellStyle(my_style7);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(revenue1);

				cell3 = row5.createCell((short) teusTotalCellPosition + 4);
				cell3.setCellStyle(my_style7);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(cost1);

				cell3 = row5.createCell((short) teusTotalCellPosition + 5);
				cell3.setCellStyle(my_style7);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(pl1);

				indexValue = record++;
				Row row61 = excelSheet.createRow((short) indexValue);
				excelSheet.addMergedRegion(new CellRangeAddress(indexValue, (short) indexValue, 0, (short) 4));
				Cell cell31 = row61.createCell((short) 0);
				cell31.setCellStyle(my_style7);
				cell31.setCellValue("MARSALINER, DUBAI TOTAL");

				cell31 = row61.createCell((short) teusTotalCellPosition + 2);
				cell31.setCellStyle(my_style7);
				cell31.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell31.setCellValue(teus + teus1);

				cell31 = row61.createCell((short) teusTotalCellPosition + 3);
				cell31.setCellStyle(my_style7);
				cell31.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell31.setCellValue(revenue + revenue1);

				cell31 = row61.createCell((short) teusTotalCellPosition + 4);
				cell31.setCellStyle(my_style7);
				cell31.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell31.setCellValue(cost + cost1);

				cell31 = row61.createCell((short) teusTotalCellPosition + 5);
				cell31.setCellStyle(my_style7);
				cell31.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell31.setCellValue(pl + pl1);

			}

			List<WeeklyPerformanceBean> iwsData = weeklyPerformanceService.getIWSWPRData(weeklyPerformanceBeanReqObj.getWeek(), weeklyPerformanceBeanReqObj.getYear());
			excelSheet.addMergedRegion(new CellRangeAddress(record, (short) record, 0, (short) 10));
			if (iwsData != null && iwsData.size() > 0) {

				Row row4 = excelSheet.createRow((short) record++);
				Cell cell0 = row4.createCell((short) 0);
				cell0.setCellStyle(my_style3);
				cell0.setCellValue("IWS, Dubai");
				performa = 0;
				performed = 0;
				teus2 = 0;
				revenue2 = 0;
				cost2 = 0;
				provcost = 0;
				pl2 = 0;
				provAmount = 0;
				totRevAmount = 0;
				totCostAmount = 0;
				for (WeeklyPerformanceBean objWeeklyPerformances : iwsData) {

					Row row2 = excelSheet.createRow((short) record++);
					Cell cell1 = row2.createCell((short) 0);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style2);
					} else {
						cell1.setCellStyle(my_style4);
					}
					cell1.setCellValue(objWeeklyPerformances.getSECTOR_ID());

					cell1 = row2.createCell((short) 1);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style4);
					} else {
						cell1.setCellStyle(my_style4);
					}
					cell1.setCellValue(objWeeklyPerformances.getVoyageId());

					cell1 = row2.createCell((short) 2);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style4);
					} else {
						cell1.setCellStyle(my_style4);
					}
					cell1.setCellValue(objWeeklyPerformances.getPortRotation());

					int colCount = 3;
					int slotTotalTeus = 0;
					String amt = "0";
					cell1 = row2.createCell((short) colCount);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style5);
					} else {
						cell1.setCellStyle(my_style5);
					}
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPROFORMA()));
					performa = performa + Double.parseDouble(objWeeklyPerformances.getPROFORMA());
					performaTotal += Double.parseDouble(objWeeklyPerformances.getPROFORMA());

					cell1 = row2.createCell((short) colCount + 1);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style5);
					} else {
						cell1.setCellStyle(my_style5);
					}
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPERFORMED()));
					performed = performed + Double.parseDouble(objWeeklyPerformances.getPERFORMED());
					performedTotal = performedTotal + Double.parseDouble(objWeeklyPerformances.getPERFORMED());

					cell1 = row2.createCell((short) colCount + 2);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style5);
					} else {
						cell1.setCellStyle(my_style5);
					}
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getSlotTues()));
					teus2 = teus2 + Double.parseDouble(objWeeklyPerformances.getSlotTues());
					teusTotal = teusTotal + Double.parseDouble(objWeeklyPerformances.getSlotTues());
					teusTotalCellPosition = colCount;

					cell1 = row2.createCell((short) colCount + 3);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style5);
					} else {
						cell1.setCellStyle(my_style5);
					}
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getRevenue()));
					revenue2 = revenue2 + Double.parseDouble(objWeeklyPerformances.getRevenue());
					revenueTotal = revenueTotal + Double.parseDouble(objWeeklyPerformances.getRevenue());

					cell1 = row2.createCell((short) colCount + 4);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style5);
					} else {
						cell1.setCellStyle(my_style5);
					}
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getCost()));
					cost2 = cost2 + Double.parseDouble(objWeeklyPerformances.getCost());
					costTotal = costTotal + Double.parseDouble(objWeeklyPerformances.getCost());

					cell1 = row2.createCell((short) colCount + 5);
					if (objWeeklyPerformances.getCompletionFlag() != null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")) {
						cell1.setCellStyle(tmp_my_style5);
					} else {
						cell1.setCellStyle(my_style5);
					}
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					if (resBeanReviewed.getIsReviewed()) {
						cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss()));
						pl2 = pl2 + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()));
						plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()));

					} else {
						cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + Double.parseDouble((amt == null || amt.isEmpty()) ? "0.0" : amt)
								- (objWeeklyPerformances.getProvisionalCost()));
						pl2 = pl2 + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + (Double.parseDouble((amt == null || amt.isEmpty()) ? "0.0" : amt))
								- (objWeeklyPerformances.getProvisionalCost()));
						plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + (Double.parseDouble(amt == null || amt.isEmpty() ? "0.0" : amt))
								- (objWeeklyPerformances.getProvisionalCost()));
					}

					cell1 = row2.createCell((short) colCount + 6);
					amt = "0";
					amt = (String) dirUti.get(objWeeklyPerformances.getVOYAGE_ID());
					String wgtUti = (String) wgtDirUtiLeg.get(objWeeklyPerformances.getVOYAGE_ID());

					if ((amt == null || amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty())) {
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 7);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 8);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 9);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 10);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

					} else if ((amt == null || amt.isEmpty()) && (wgtUti != null && !wgtUti.isEmpty())) {
						String all[] = wgtUti.split("-");
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 7);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[0]) + "%");

						cell1 = row2.createCell((short) colCount + 8);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 9);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1]) + "%");

						cell1 = row2.createCell((short) colCount + 10);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2]) + "%");

						cell1 = row2.createCell((short) colCount + 12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3]) + "%");
					} else if ((amt != null && !amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty())) {
						String all[] = amt.split("-");
						cell1.setCellValue(Double.parseDouble(all[0]) + "%");

						cell1 = row2.createCell((short) colCount + 7);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 8);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1]) + "%");

						cell1 = row2.createCell((short) colCount + 9);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 10);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2]) + "%");

						cell1 = row2.createCell((short) colCount + 11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");

						cell1 = row2.createCell((short) colCount + 12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3]) + "%");

						cell1 = row2.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0") + "%");
					} else if (amt != null && !amt.isEmpty() && wgtUti != null && !wgtUti.isEmpty()) {
						String all[] = amt.split("-");
						String allwgt[] = wgtUti.split("-");
						cell1.setCellValue(Double.parseDouble(all[0]) + "%");

						cell1 = row2.createCell((short) colCount + 7);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[0]) + "%");

						cell1 = row2.createCell((short) colCount + 8);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1]) + "%");

						cell1 = row2.createCell((short) colCount + 9);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[1]) + "%");

						cell1 = row2.createCell((short) colCount + 10);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2]) + "%");

						cell1 = row2.createCell((short) colCount + 11);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[2]) + "%");

						cell1 = row2.createCell((short) colCount + 12);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3]) + "%");

						cell1 = row2.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[3]) + "%");

					}
					j = j + 1;
				}
				indexValue = record++;
				Row row51 = excelSheet.createRow((short) indexValue);
				excelSheet.addMergedRegion(new CellRangeAddress(indexValue, (short) indexValue, 0, (short) 4));
				Cell cell4 = row51.createCell((short) 0);
				cell4.setCellStyle(my_style7);
				cell4.setCellValue("OWN & JV SERVICES TOTAL");

				cell4 = row51.createCell((short) teusTotalCellPosition + 2);
				cell4.setCellStyle(my_style7);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(teus2);

				cell4 = row51.createCell((short) teusTotalCellPosition + 3);
				cell4.setCellStyle(my_style7);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(revenue2);

				cell4 = row51.createCell((short) teusTotalCellPosition + 4);
				cell4.setCellStyle(my_style7);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(cost2);

				cell4 = row51.createCell((short) teusTotalCellPosition + 5);
				cell4.setCellStyle(my_style7);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(pl2);

				Row row611 = excelSheet.createRow((short) indexValue + 1);
				excelSheet.addMergedRegion(new CellRangeAddress(indexValue + 1, (short) indexValue + 1, 0, (short) 4));
				Cell cell311 = row611.createCell((short) 0);
				cell311.setCellStyle(my_style7);
				cell311.setCellValue("IWS, DUBAI TOTAL");

				cell311 = row611.createCell((short) teusTotalCellPosition + 2);
				cell311.setCellStyle(my_style7);
				cell311.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell311.setCellValue(teus2);

				cell311 = row611.createCell((short) teusTotalCellPosition + 3);
				cell311.setCellStyle(my_style7);
				cell311.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell311.setCellValue(revenue2);

				cell311 = row611.createCell((short) teusTotalCellPosition + 4);
				cell311.setCellStyle(my_style7);
				cell311.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell311.setCellValue(cost2);

				cell311 = row611.createCell((short) teusTotalCellPosition + 5);
				cell311.setCellStyle(my_style7);
				cell311.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell311.setCellValue(pl2);

				Row row7 = excelSheet.createRow((short) indexValue + 2);
				excelSheet.addMergedRegion(new CellRangeAddress(indexValue + 2, (short) indexValue + 2, 0, (short) 4));
				Cell cell3111 = row7.createCell((short) 0);
				cell3111.setCellStyle(my_style7);
				cell3111.setCellValue("Grand Total");

				cell3111 = row7.createCell((short) teusTotalCellPosition + 2);
				cell3111.setCellStyle(my_style7);
				cell3111.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3111.setCellValue(teus + teus1 + teus2);

				cell3111 = row7.createCell((short) teusTotalCellPosition + 3);
				cell3111.setCellStyle(my_style7);
				cell3111.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3111.setCellValue(revenue + revenue1 + revenue2);

				cell3111 = row7.createCell((short) teusTotalCellPosition + 4);
				cell3111.setCellStyle(my_style7);
				cell3111.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3111.setCellValue(cost + cost1 + cost2);

				cell3111 = row7.createCell((short) teusTotalCellPosition + 5);
				cell3111.setCellStyle(my_style7);
				cell3111.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3111.setCellValue(pl + pl1 + pl2);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void writeExcel1(XSSFWorkbook myWorkBook, String filePath, String fileName) {
		String l_str_file_out = filePath + "/" + fileName;
		FileOutputStream fileOut = null;
		System.out.println("filepath =" + l_str_file_out);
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
	
	
	//Controller Change
	@RequestMapping(value = "/viewReport", method = RequestMethod.POST)
	public @ResponseBody FreightManifestResultBean generateFreightManifestReport(@RequestBody FreightManifestBean freightManifestBean)
			throws CustomException {
		ArrayList conList = new ArrayList();
		ArrayList loadingList = new ArrayList();
		ArrayList slotList = new ArrayList();
		ArrayList portList = new ArrayList();
		FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
		try {
			// System.out.println("freightManifestBean=" +
			// freightManifestBean.getVesselId());

			System.out.println("POL::::" + freightManifestBean.getPolList());
			String pol = "";
			String pod = "", whrCon = "";
			if (freightManifestBean.getPolList().size() > 0) {

				if (freightManifestBean.getPolList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPolList().size(); i++) {
						String polArr[] = freightManifestBean.getPolList().get(i).split("-");
						if (i == 0) {
							pol += "'" + polArr[1] + "'";
						} else {
							pol += ",'" + polArr[1] + "'";
						}
					}
				} else {

					pol = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPolList()).replace(",", "','");
					pol = "'" + pol + "'";

				}

			}

			if (freightManifestBean.getPodList().size() > 0) {
				if (freightManifestBean.getPodList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPodList().size(); i++) {
						String podArr[] = freightManifestBean.getPodList().get(i).split("-");
						if (i == 0) {
							pod += "'" + podArr[1] + "'";
						} else {
							pod += ",'" + podArr[1] + "'";
						}
					}
				} else {

					pod = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPodList()).replace(",", "','");
					pod = "'" + pod + "'";

				}

			}
			freightManifestBean.setPol(pol);
			freightManifestBean.setPod(pod);
			conList = (ArrayList) freightManifestService.getContainersType();
			freightManifestReportBean.setContainerList(conList);
			System.out.println("Container list=" + conList);

			//freightManifestReportBean.setDynamicConList1(freightManifestService.getContainerListNew(freightManifestBean));
			 loadingList = (ArrayList) freightManifestService.getContainerList(freightManifestBean);
			freightManifestReportBean.setDynamicConList(loadingList);
 
			int i = loadingList.size(); // Method to get slot list slotList =
//			slotList = (ArrayList) freightManifestService.getSlotList(freightManifestBean);

//			freightManifestReportBean.setSlotList(slotList);
//			freightManifestReportBean.setLoadingList(slotList);
			System.out.println("loading List=" + slotList);
			portList = (ArrayList) freightManifestService.getPortList(freightManifestBean, freightManifestReportBean);
			freightManifestReportBean.setPortList(portList);
			freightManifestReportBean.setLgeneralinvoiceDetail(freightManifestService.getGeneralInvoiceDetails(freightManifestBean));
			freightManifestReportBean.setGeneralInvAmount(freightManifestService.getGeneralInvoiceAmt(freightManifestBean));
			freightManifestReportBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return freightManifestReportBean;

	}

	public void excellExportWPRLikePendingWpr(List<WeeklyPerformanceBean> ob,List<WeeklyPerformanceBean> tp, String filePath, WeeklyPerformanceBean weeklyPerformanceBeanObj, String weekDate,
			String companyCode, WeeklyPerformanceBean weeklyPerformanceBeanReqObj, String fileName,String voyageStr,WeeklyPerformanceResultBean resBeanReviewed) {
		FileInputStream fileInputStream = null;

		try {
			List<SelectivityBean> obSubSlotList = new ArrayList<>(); 
			
		     obSubSlotList = weeklyPerformanceService.getSubslotList(voyageStr);
			
//			List<SelectivityBean> tpSubSlotList = weeklyPerformanceService.getSubslotList(obVoyList);
//			Map  voyAmount = unbilledFreightAmountByVoyage(obVoyList);
		    String obVoyList = "";
		    for(int i=0;i<ob.size();i++){
					obVoyList = obVoyList.isEmpty()? ob.get(i).getVOYAGE_ID() : obVoyList+","+ob.get(i).getVOYAGE_ID();
			}
		     
			Map  voyAmount = weeklyPerformanceService.getProvFrtInvAmt();
			
			Map  dirUtiLeg = weeklyPerformanceService.getDirectionUtilization_leg_wise();
			
			Map  wgtDirUtiLeg = weeklyPerformanceService.getWgtDirectionUtilization_leg_wise();
			List<Map<String,Object>> provDetails = weeklyPerformanceService.getProvDetailsBreakUp(obVoyList);
			List<Map<String,Object>>  utilzBreakupDtl = weeklyPerformanceService.getutilizationBreakup(obVoyList);
			
//			Map  voyAmountPOL = weeklyPerformanceService.getProvFrtInvAmtPOLWise();
			// Blank workbook
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			/*
			 * XSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style1.setFillForegroundColor(new XSSFColor(new java.awt.Color(64, 249, 249)));
			my_style1.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font2 = workbook.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Weekly Performance");
			XSSFSheet Provisional_Details_sheet = workbook.createSheet("Provisional Details");
			XSSFSheet utiAllDetaSheet = workbook.createSheet("Utilization_Allocation details");
			
			// set main header
			setExcelMainHeader(excelSheet, my_style, weeklyPerformanceBeanObj, my_style1,obSubSlotList);
			setExcelMainHeaderProvDetails(Provisional_Details_sheet, my_style, weeklyPerformanceBeanObj, my_style1);
			setExcelMainHeaderUtilizeDetails(utiAllDetaSheet, my_style, weeklyPerformanceBeanObj, my_style1);
			// setExcelMainHeader1(excelSheet, my_style1);
			// set header
			setExcelHeaderWPRLikePendingWpr(excelSheet, my_style1,obSubSlotList);
			setExcelHeaderProvDetails(Provisional_Details_sheet, my_style1);
			setExcelHeaderUtilizeDetails(utiAllDetaSheet, my_style1);

			// set Data
			setExcelRowsWPRLikePendingWpr(workbook, excelSheet, obSubSlotList,ob,tp, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7,voyAmount,dirUtiLeg,wgtDirUtiLeg,resBeanReviewed ,weeklyPerformanceBeanReqObj);
			setExcelRowsProvDetails(workbook, Provisional_Details_sheet,provDetails, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7);
			setExcelRowsUtilizeDetails(workbook, utiAllDetaSheet,utilzBreakupDtl, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7);

			//Provisional_Details_sheet.autoSizeColumn(3);
			
			for (int i = 0; i < 40; i++) {
				excelSheet.autoSizeColumn(i);
			}
			
			for (int i = 0; i < 40; i++) {
				Provisional_Details_sheet.autoSizeColumn(i);
			}
			
			for (int i = 0; i < 40; i++) {
				utiAllDetaSheet.autoSizeColumn(i);
			}

			writeExcel(workbook, filePath, fileName);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}
	
	public void setExcelHeaderWPRLikePendingWpr(XSSFSheet excelSheet, XSSFCellStyle my_style1,List<SelectivityBean> subSlotList) {
		try {

			Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			Row row2 = excelSheet.createRow((short) 4);
			row2.setHeight((short) 350);
			Row row3 = excelSheet.createRow((short) 5);
			row2.setHeight((short) 350);
			// int columWidth[] = { 30, 30, 50, 30, 30, 30, 30, 30, 30 };

			/*
			 * for (int i = 0; i < 10; i++) { // excelSheet.setColumnWidth(i,
			 * columWidth[i]); excelSheet.autoSizeColumn(i); }
			 */

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sl #");
			
			cell1 = row2.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 0, (short) 0));
			// excelSheet.setColumnWidth((short) 15,(short) ((30 * 15) /
			// ((double) 1 / 20)));
			/*
			 * cell = row1.createCell((short) 2); cell.setCellStyle(style);
			 * cell.setCellValue("ETD"); sheet1.setColumnWidth( (short) 8,
			 * (short) ((30 * 8) / ((double) 1 / 20))); cell =
			 * row1.createCell((short) 3);
			 */

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SECTOR");
			
			cell1 = row2.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 1, (short) 1));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL");
			
			cell1 = row2.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 2, (short) 2));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VOYAGE");
			
			cell1 = row2.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 3, (short) 3));

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORT ROTATION");
			
			cell1 = row2.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 4, (short) 4));
			
		    cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Completion Date");
			
			cell1 = row2.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 5, (short) 5));

			int colCount = 6;
			for(int i =0 ;i<subSlotList.size();i++){
				cell1 = row1.createCell((short) colCount);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue(subSlotList.get(i).getText());
				
				cell1 = row2.createCell((short) colCount);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("");
				
				cell1 = row3.createCell((short) colCount);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("");
				
				excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount, (short) colCount));
				colCount++;
			}
			
			cell1 = row1.createCell((short) colCount);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total TEUS");
			
			cell1 = row2.createCell((short) colCount);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount, (short) colCount));
			
			cell1 = row1.createCell((short) colCount+1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R/V DAYS");
			
			cell1 = row2.createCell((short) colCount+1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) colCount+2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row2.createCell((short) colCount+2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
//			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 10) / ((double) 1 / 20)));  pending
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+1, (short) colCount+2));

			Cell cell2 = row3.createCell((short) colCount+1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("PROFORMA");
//			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 5) / ((double) 1 / 20)));
			//excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+1, (short) colCount+1));

		 	cell2 = row3.createCell((short) colCount+2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("PERFORMED");
//			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 6) / ((double) 1 / 20)));
		//	excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+1, (short) colCount+1));

			cell1 = row1.createCell((short) colCount+3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("REVENUE");
			
			cell1 = row2.createCell((short) colCount+3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+3, (short) colCount+3));

			cell1 = row1.createCell((short) colCount+4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("COST");
			
			cell1 = row2.createCell((short) colCount+4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+4, (short) colCount+4));

			cell1 = row1.createCell((short) colCount+5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Provisional Revenue");
			
			cell1 = row2.createCell((short) colCount+5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+5, (short) colCount+5));
			
			cell1 = row1.createCell((short) colCount+6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Provisional Cost");
			
			cell1 = row2.createCell((short) colCount+6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+6, (short) colCount+6));
			
			cell1 = row1.createCell((short) colCount+7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total Revenue");
			
			cell1 = row2.createCell((short) colCount+7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+7, (short) colCount+7));
			
			
			cell1 = row1.createCell((short) colCount+8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total Cost");
			
			cell1 = row2.createCell((short) colCount+8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+8, (short) colCount+8));
			
			cell1 = row1.createCell((short) colCount+9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("P&L");
			
			cell1 = row2.createCell((short) colCount+9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+9, (short) colCount+9));
			
			cell1 = row1.createCell((short) colCount+10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Current P&L");
			
			cell1 = row2.createCell((short) colCount+10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+10, (short) colCount+10));
			
			cell1 = row1.createCell((short) colCount+11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Diff P&L");
			
			cell1 = row2.createCell((short) colCount+11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) colCount+11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, colCount+11, (short) colCount+11));

			cell1 = row1.createCell((short) colCount+12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Utilization");
			
			cell1 = row1.createCell((short) colCount+19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
//			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 10) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 3, colCount+12, (short) colCount+19));
			
			cell1 = row2.createCell((short) colCount+12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("EB");
			
			cell1 = row2.createCell((short) colCount+13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+12, (short) colCount+13));
			
			cell1 = row2.createCell((short) colCount+14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WB");
			
			cell1 = row2.createCell((short) colCount+15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+14, (short) colCount+15));
			
			cell1 = row2.createCell((short) colCount+16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NB");
			
			cell1 = row2.createCell((short) colCount+17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+16, (short) colCount+17));
			
			cell1 = row2.createCell((short) colCount+18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SB");
			
			cell1 = row2.createCell((short) colCount+19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, colCount+18, (short) colCount+19));
			
			cell1 = row3.createCell((short) colCount+12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			
			cell1 = row3.createCell((short) colCount+13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");
			
			cell1 = row3.createCell((short) colCount+14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			
			cell1 = row3.createCell((short) colCount+15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");
			
			cell1 = row3.createCell((short) colCount+16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			
			cell1 = row3.createCell((short) colCount+17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");
			
			cell1 = row3.createCell((short) colCount+18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			
			cell1 = row3.createCell((short) colCount+19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WT");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRowsWPRLikePendingWpr(XSSFWorkbook workbook, XSSFSheet excelSheet,List<SelectivityBean> subslotList, List<WeeklyPerformanceBean> objWeeklyPerformance,List<WeeklyPerformanceBean> TPdetails, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7,Map voyAmount,Map dirUti,Map wgtDirUtiLeg, WeeklyPerformanceResultBean resBeanReviewed ,WeeklyPerformanceBean weeklyPerformanceBeanReqObj) {
		// TODO Auto-generated method stub
		int record = 6, sno = 1;
//		String companyCodeXl = "",thirdParty="";


		XSSFCellStyle tmp_my_style2 = workbook.createCellStyle();
		tmp_my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		tmp_my_style2.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style2.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		XSSFCellStyle tmp_my_style3 = workbook.createCellStyle();
		tmp_my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		tmp_my_style3.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style3.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font fonts = workbook.createFont();

		fonts.setFontName("Arial");
		fonts.setFontHeight((short) 200);
		fonts.setColor(HSSFColor.RED.index);
		fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
		// font3.setfonts
		fonts.setFontHeightInPoints((short) 12);
		tmp_my_style3.setFont(fonts);

		/**
		 * Style For Focus on differentiate Income or Expenses
		 */
		XSSFCellStyle tmp_my_style4 = workbook.createCellStyle();
		tmp_my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		tmp_my_style4.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font2 = workbook.createFont();

		font2.setFontName("Arial");
		font2.setFontHeight((short) 200);
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font2.setFontHeightInPoints((short) 10);
		tmp_my_style4.setFont(font2);

		/**
		 * Style For Focus on differentiate Income or Expenses
		 */
		XSSFCellStyle tmp_my_style5 = workbook.createCellStyle();
		tmp_my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		tmp_my_style5.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style5.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font3 = workbook.createFont();

		font3.setFontName("Arial");
		font3.setFontHeight((short) 200);
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font3.setFontHeightInPoints((short) 10);
		tmp_my_style5.setFont(font3);
		
		XSSFCellStyle tmp_my_style6 = workbook.createCellStyle();
		tmp_my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		tmp_my_style6.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style6.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font6 = workbook.createFont();

		font6.setFontName("Arial");
		font6.setFontHeight((short) 200);
		font6.setColor(HSSFColor.BLACK.index);
		font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
		// font3.setfonts
		font6.setFontHeightInPoints((short) 12);
		tmp_my_style6.setFont(font6);

		XSSFCellStyle tmp_my_style7 = workbook.createCellStyle();
		tmp_my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		tmp_my_style7.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		tmp_my_style7.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font7 = workbook.createFont();

		font7.setFontName("Arial");
		font7.setFontHeight((short) 200);
		font7.setColor(HSSFColor.BLACK.index);
		font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
		// font3.setfonts
		font7.setFontHeightInPoints((short) 10);
		tmp_my_style7.setFont(font7);
		
		XSSFCellStyle tmp_my_style5_prov_amt = workbook.createCellStyle();
		tmp_my_style5_prov_amt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setBorderRight(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setBorderTop(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		tmp_my_style5_prov_amt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		tmp_my_style5_prov_amt.setFillForegroundColor(IndexedColors.CORNFLOWER_BLUE .getIndex());
		tmp_my_style5_prov_amt.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font3provamt = workbook.createFont();

		font3provamt.setFontName("Arial");
		font3provamt.setFontHeight((short) 200);
		font3provamt.setColor(HSSFColor.BLACK.index);
		font3provamt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font3provamt.setFontHeightInPoints((short) 10);
		tmp_my_style5_prov_amt.setFont(font3provamt);
		try {
			int j = 5;
			int teusTotalCellPosition=5;
			double performa = 0;
			double performed = 0;
			double teus = 0;
			double revenue = 0;
			double cost = 0;
			double pl = 0;
			double provAmount = 0;
			double provcost = 0;
			double totRevAmount = 0;
			double totRevAmountTotal = 0;
			double performaTotal = 0;
			double performedTotal = 0;
			double teusTotal = 0;
			double revenueTotal = 0;
			double costTotal = 0;
			double plTotal = 0;
			double provAmountTotal = 0;
			double provcostTotal = 0;
			double totCostAmount=0,totCostAmountTotal=0;
			DecimalFormat df = new DecimalFormat("##.00");
			int indexValue = 0;
			DataFormat df1 = workbook.createDataFormat();
			// my_style7.setDataFormat(df1.getFormat("$#,#0"));
			excelSheet.addMergedRegion(new CellRangeAddress(record, (short) record, 0, (short) 10));
			
			if(objWeeklyPerformance!=null && objWeeklyPerformance.size()>0){
			Row row3 = excelSheet.createRow((short) record++);
			Cell cell2 = row3.createCell((short) 0);
			cell2.setCellStyle(my_style3);
			cell2.setCellValue("Marsa Ocean - Own");
			performa = 0;
			performed = 0;
			teus = 0;
			revenue = 0;
			cost = 0;
			pl = 0;
			for(WeeklyPerformanceBean objWeeklyPerformances : objWeeklyPerformance){
				
				Row row2 = excelSheet.createRow((short) record++);
				Cell cell1 = row2.createCell((short) 0);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style2);
				}else{
					cell1.setCellStyle(my_style2);					
				}
				cell1.setCellValue(sno++);

				cell1 = row2.createCell((short) 1);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getSECTOR_ID());

				cell1 = row2.createCell((short) 2);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getVesselName());

				cell1 = row2.createCell((short) 3);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getVOYAGE_ID());

				cell1 = row2.createCell((short) 4);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getPORT_ROTATION());
				
				cell1 = row2.createCell((short) 5);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getCOMPLETION_DATE());

				int colCount = 6;
				int slotTotalTeus = 0;
				for(int k=0;k<subslotList.size();k++){
					cell1 = row2.createCell((short) colCount);
					if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
						cell1.setCellStyle(tmp_my_style5);
					}else{
						cell1.setCellStyle(my_style5);					
					}
					int val = 0; 
			
						val = weeklyPerformanceService.getReviewedSubslotTeusPendingWpr(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getText(),weeklyPerformanceBeanReqObj.getWeek(),weeklyPerformanceBeanReqObj.getYear()) ;						
				
					System.out.println("Voyage-"+objWeeklyPerformances.getVOYAGE_ID()+"-Subslot-"+subslotList.get(k).getId()+"-Val-"+val);
					cell1.setCellValue(val);
					slotTotalTeus = val+slotTotalTeus;
					colCount++;
				}
				
				cell1 = row2.createCell((short) colCount);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
//				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getTEUS()));
//				teus = teus + Double.parseDouble(objWeeklyPerformances.getTEUS());
//				teusTotal = teusTotal + Double.parseDouble(objWeeklyPerformances.getTEUS());
				cell1.setCellValue(Double.parseDouble(slotTotalTeus+""));
				teus = teus + Double.parseDouble(slotTotalTeus+"");
				teusTotal = teusTotal + Double.parseDouble(slotTotalTeus+"");
				teusTotalCellPosition= colCount;
				
				cell1 = row2.createCell((short) colCount+1);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPROFORMA()));
				performa = performa + Double.parseDouble(objWeeklyPerformances.getPROFORMA());
				performaTotal += Double.parseDouble(objWeeklyPerformances.getPROFORMA());

				cell1 = row2.createCell((short) colCount+2);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPERFORMED()));
				performed = performed + Double.parseDouble(objWeeklyPerformances.getPERFORMED());
				performedTotal = performedTotal + Double.parseDouble(objWeeklyPerformances.getPERFORMED());
				
				cell1 = row2.createCell((short) colCount+3);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getRevenue()));
				revenue = revenue + Double.parseDouble(objWeeklyPerformances.getRevenue());
				revenueTotal = revenueTotal + Double.parseDouble(objWeeklyPerformances.getRevenue());

				cell1 = row2.createCell((short) colCount+4);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getCost()));
				cost = cost + Double.parseDouble(objWeeklyPerformances.getCost());
				costTotal = costTotal + Double.parseDouble(objWeeklyPerformances.getCost());

				cell1 = row2.createCell((short) colCount+5);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5_prov_amt);
				}else{
					cell1.setCellStyle(tmp_my_style5_prov_amt);					
				}
				String amt =  "0";
				//if(resBeanReviewed.getIsReviewed()){
					amt = objWeeklyPerformances.getProvisionalRevenue()+"";
			/*	}else{
					amt = (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());					
				}*/
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
				provAmount = provAmount + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
				provAmountTotal = provAmountTotal + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
				
				cell1 = row2.createCell((short) colCount+6);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				String prvcst =  "0";
				if(resBeanReviewed.getIsReviewed()){
					prvcst = objWeeklyPerformances.getProvisionalCost()+"";
				}else{
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(objWeeklyPerformances.getProvisionalCost());
				provcost = provcost + Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst); 
				provcostTotal = provcostTotal +  Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst);

				
				
				cell1 = row2.createCell((short) colCount+7);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				totRevAmount = totRevAmount + ((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				totRevAmountTotal = totRevAmountTotal + ((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				
				
				
				cell1 = row2.createCell((short) colCount+8);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(objWeeklyPerformances.getCost())+ (Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst)) ));
				totCostAmount = totCostAmount + (Double.parseDouble( objWeeklyPerformances.getCost()) +Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst) );
				totCostAmountTotal = totCostAmountTotal + (Double.parseDouble(objWeeklyPerformances.getCost())+Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst));
				
				
				
				cell1 = row2.createCell((short) colCount+9);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				
				
					/*cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss())   );
					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())   );
					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())  );
					*/

					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt) - (objWeeklyPerformances.getProvisionalCost()) );
					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );
					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble(amt==null || amt.isEmpty() ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );
					
					cell1 = row2.createCell((short) colCount+10);
					if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
						cell1.setCellStyle(tmp_my_style5);
					}else{
						cell1.setCellStyle(my_style5);					
					}
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getActualPl()));
					
					
					cell1 = row2.createCell((short) colCount+11);
					cell1.setCellStyle(my_style5);	
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getActualPl())-(Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt) - (objWeeklyPerformances.getProvisionalCost()) ) );
					
					cell1 = row2.createCell((short) colCount+12);
					amt =  "0";
					amt = (String) dirUti.get(objWeeklyPerformances.getVOYAGE_ID());
					String wgtUti = (String) wgtDirUtiLeg.get(objWeeklyPerformances.getVOYAGE_ID());
					
					
					if ( (amt == null || amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty()) ) {
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+18);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+19);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
					} else if( (amt == null || amt.isEmpty()) && (wgtUti != null && !wgtUti.isEmpty()) ) {
						String all[]=wgtUti.split("-");
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[0])+"%");
						
						cell1 = row2.createCell((short) colCount+14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1])+"%");
						
						cell1 = row2.createCell((short) colCount+16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2])+"%");
						
						cell1 = row2.createCell((short) colCount+18);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+19);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3])+"%");
					} else if( (amt != null && !amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty()) ) {
						String all[]=amt.split("-");
						cell1.setCellValue(Double.parseDouble(all[0])+"%");
						
						cell1 = row2.createCell((short) colCount+13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1])+"%");
						
						cell1 = row2.createCell((short) colCount+15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2])+"%");
						
						cell1 = row2.createCell((short) colCount+17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
						
						cell1 = row2.createCell((short) colCount+18);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3])+"%");
						
						cell1 = row2.createCell((short) colCount+19);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
					} else if( amt != null && !amt.isEmpty() && wgtUti != null && !wgtUti.isEmpty() ) {
						String all[] = amt.split("-");
						String allwgt[] = wgtUti.split("-");
						cell1.setCellValue(Double.parseDouble(all[0])+"%");
						
						cell1 = row2.createCell((short) colCount+13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[0])+"%");
						
						cell1 = row2.createCell((short) colCount+14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1])+"%");
						
						cell1 = row2.createCell((short) colCount+15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[1])+"%");
						
						cell1 = row2.createCell((short) colCount+16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2])+"%");
						
						cell1 = row2.createCell((short) colCount+17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[2])+"%");
						
						cell1 = row2.createCell((short) colCount+18);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3])+"%");
						
						cell1 = row2.createCell((short) colCount+19);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[3])+"%");
					}
				
					
					
				j = j + 1;
				
			}
			indexValue = record++;
			Row row5 = excelSheet.createRow((short) indexValue);
//			excelSheet.addMergedRegion(new CellRangeAddress(indexValue, (short) indexValue, 0, (short) 5));
			Cell cell3 = row5.createCell((short) 5);
			cell3.setCellStyle(my_style7);
			cell3.setCellValue("Total");
			
			cell3 = row5.createCell((short) teusTotalCellPosition);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(teus);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+1);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(performa);
			
    		cell3 = row5.createCell((short) teusTotalCellPosition+2);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(performed);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+3);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(revenue);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+4);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(cost);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+5);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(provAmount);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+6);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(provcost);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+7);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(totRevAmount);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+8);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(totCostAmount);
			
			cell3 = row5.createCell((short) teusTotalCellPosition+9);
			cell3.setCellStyle(my_style7);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(pl);
			
			}
			if(TPdetails!=null && TPdetails.size()>0){
			
			excelSheet.addMergedRegion(new CellRangeAddress(record, (short) record, 0, (short) 10));
			Row row4 = excelSheet.createRow((short) record++);
			Cell cell0 = row4.createCell((short) 0);
			cell0.setCellStyle(my_style3);
			cell0.setCellValue(" Third Party");
			performa = 0;
			performed = 0;
			teus = 0;
			revenue = 0;
			cost = 0;
			provcost = 0;
			pl = 0;
			provAmount=0;
			totRevAmount = 0;
			totCostAmount = 0;
			Map  voyAmountPOL = weeklyPerformanceService.getProvFrtInvAmtPOLWise();

			for(WeeklyPerformanceBean objWeeklyPerformances : TPdetails){
//				excelSheet.addMergedRegion(new CellRangeAddress(j, (short) j, 0, (short) 4));
//				excelSheet.addMergedRegion(new CellRangeAddress(j, (short) j, 0, (short) 10));
//				
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style2);
				}else{
					cell1.setCellStyle(my_style2);					
				}
				cell1.setCellValue(sno++);

				cell1 = row1.createCell((short) 1);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getSECTOR_ID());

				cell1 = row1.createCell((short) 2);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getVesselName());

				cell1 = row1.createCell((short) 3);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getVOYAGE_ID());

				cell1 = row1.createCell((short) 4);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getPORT_ROTATION());
				
			   cell1 = row1.createCell((short) 5);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style4);
				}else{
					cell1.setCellStyle(my_style4);					
				}
				cell1.setCellValue(objWeeklyPerformances.getCOMPLETION_DATE());

				int colCount = 6;
				int slotTotalTeus = 0;
				for(int k=0;k<subslotList.size();k++){
					cell1 = row1.createCell((short) colCount);
					if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
						cell1.setCellStyle(tmp_my_style5);
					}else{
						cell1.setCellStyle(my_style5);					
					}
					
					int val = 0; 
					
						
							val = weeklyPerformanceService.getReviewedSubslotTeusPendingWpr(objWeeklyPerformances.getVOYAGE_ID(), subslotList.get(k).getText(),weeklyPerformanceBeanReqObj.getWeek(),weeklyPerformanceBeanReqObj.getYear()) ;						
					
				
					
					System.out.println("Voyage-"+objWeeklyPerformances.getVOYAGE_ID()+"-Subslot-"+subslotList.get(k).getId()+"-Val-"+val);
					cell1.setCellValue(val);
					slotTotalTeus = val+slotTotalTeus;
					colCount++;
				}
				
				cell1 = row1.createCell((short) colCount);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getTEUS()));
//				teus = teus + Double.parseDouble(objWeeklyPerformances.getTEUS());
//				teusTotal = teusTotal + Double.parseDouble(objWeeklyPerformances.getTEUS());
				cell1.setCellValue(Double.parseDouble(slotTotalTeus+""));
				teus = teus + Double.parseDouble(slotTotalTeus+"");
				teusTotal = teusTotal + Double.parseDouble(slotTotalTeus+"");
				teusTotalCellPosition= colCount;
				
				cell1 = row1.createCell((short) colCount+1);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPROFORMA()));
				performa = performa + Double.parseDouble(objWeeklyPerformances.getPROFORMA());
				performaTotal += Double.parseDouble(objWeeklyPerformances.getPROFORMA());

				cell1 = row1.createCell((short) colCount+2);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getPERFORMED()));
				performed = performed + Double.parseDouble(objWeeklyPerformances.getPERFORMED());
				performedTotal = performedTotal + Double.parseDouble(objWeeklyPerformances.getPERFORMED());

				cell1 = row1.createCell((short) colCount+3);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getRevenue()));
				revenue = revenue + Double.parseDouble(objWeeklyPerformances.getRevenue());
				revenueTotal = revenueTotal + Double.parseDouble(objWeeklyPerformances.getRevenue());

				cell1 = row1.createCell((short) colCount+4);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getCost()));
				cost = cost + Double.parseDouble(objWeeklyPerformances.getCost());
				costTotal = costTotal + Double.parseDouble(objWeeklyPerformances.getCost());

				cell1 = row1.createCell((short) colCount+5);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5_prov_amt);
				}else{
					cell1.setCellStyle(tmp_my_style5_prov_amt);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				
				String amt = "",voyage="";
				
						amt = objWeeklyPerformances.getProvisionalRevenue()+"";
					
			
//				String amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
				cell1.setCellValue(Double.parseDouble(amt==null ? "0" : amt));
				provAmount = provAmount + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
				provAmountTotal = provAmountTotal + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
						
				cell1 = row1.createCell((short) colCount+6);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				String prvcst =  "0";
			
					prvcst = objWeeklyPerformances.getProvisionalCost()+"";
				
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(objWeeklyPerformances.getProvisionalCost());
				provcost = provcost +Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst); 
				provcostTotal = provcostTotal +  Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst);
				
				cell1 = row1.createCell((short) colCount+7);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				totRevAmount = totRevAmount + ((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				totRevAmountTotal = totRevAmountTotal + ((Double.parseDouble(objWeeklyPerformances.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) ));
				
				
				cell1 = row1.createCell((short) colCount+8);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(objWeeklyPerformances.getCost())+ (Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst)) ));
				totCostAmount = totCostAmount + (Double.parseDouble( objWeeklyPerformances.getCost()) +Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst) );
				totCostAmountTotal = totCostAmountTotal + (Double.parseDouble( objWeeklyPerformances.getCost()) +Double.parseDouble((prvcst==null || prvcst.isEmpty()) ? "0.0" : prvcst) );
				
				cell1 = row1.createCell((short) colCount+9);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				if(resBeanReviewed.getIsReviewed()){
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss())   );
					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())   );
					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())  );

				}else{
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt) - (objWeeklyPerformances.getProvisionalCost()) );
					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );
					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble(amt==null || amt.isEmpty() ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );

				}
				
				cell1 = row1.createCell((short) colCount+10);
				if(objWeeklyPerformances.getCompletionFlag()!=null && objWeeklyPerformances.getCompletionFlag().equalsIgnoreCase("C")){
					cell1.setCellStyle(tmp_my_style5);
				}else{
					cell1.setCellStyle(my_style5);					
				}
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				if(resBeanReviewed.getIsReviewed()){
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getActualPl())   );
//					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())   );
//					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss())  );

//				}else{
//					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getProfitLoss()) );
//					pl = pl + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );
//					plTotal = plTotal + (Double.parseDouble(objWeeklyPerformances.getProfitLoss()) +(Double.parseDouble(amt==null || amt.isEmpty() ? "0.0" : amt)) - (objWeeklyPerformances.getProvisionalCost())  );
//				}
				
					cell1 = row1.createCell((short) colCount+11);
					cell1.setCellStyle(my_style5);	
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(objWeeklyPerformances.getActualPl())-(Double.parseDouble(objWeeklyPerformances.getProfitLoss()) + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt) - (objWeeklyPerformances.getProvisionalCost())  )   );
					
				amt = "";voyage="";
				if(!objWeeklyPerformances.getVOYAGE_ID().equals(voyage)){
					voyage = objWeeklyPerformances.getVOYAGE_ID();
//					if(resBeanReviewed.getIsReviewed()){
//						amt = objWeeklyPerformances.getProvisionalRevenue()+"";
//					}else{
					cell1 = row1.createCell((short) colCount+12);

					amt = (String) dirUti.get(objWeeklyPerformances.getVOYAGE_ID());
					String wgtUti = (String) wgtDirUtiLeg.get(objWeeklyPerformances.getVOYAGE_ID());

					if ((amt == null || amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty())) {
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 18);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 19);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

					} else if ((amt == null || amt.isEmpty()) && (wgtUti != null && !wgtUti.isEmpty())) {
						String all[] = wgtUti.split("-");
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[0])+"%");

						cell1 = row1.createCell((short) colCount + 14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1])+"%");

						cell1 = row1.createCell((short) colCount + 16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2])+"%");

						cell1 = row1.createCell((short) colCount + 18);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 19);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3]));
					} else if ((amt != null && !amt.isEmpty()) && (wgtUti == null || wgtUti.isEmpty())) {
						String all[] = amt.split("-");
						cell1.setCellValue(Double.parseDouble(all[0])+"%");

						cell1 = row1.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1])+"%");

						cell1 = row1.createCell((short) colCount + 15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2])+"%");

						cell1 = row1.createCell((short) colCount + 17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");

						cell1 = row1.createCell((short) colCount + 18);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3])+"%");

						cell1 = row1.createCell((short) colCount + 19);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble("0.0")+"%");
					} else if (amt != null && !amt.isEmpty() && wgtUti != null && !wgtUti.isEmpty()) {
						String all[] = amt.split("-");
						String allwgt[] = wgtUti.split("-");
						cell1.setCellValue(Double.parseDouble(all[0])+"%");

						cell1 = row1.createCell((short) colCount + 13);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[0])+"%");

						cell1 = row1.createCell((short) colCount + 14);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[1])+"%");

						cell1 = row1.createCell((short) colCount + 15);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[1])+"%");

						cell1 = row1.createCell((short) colCount + 16);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[2])+"%");

						cell1 = row1.createCell((short) colCount + 17);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[2])+"%");

						cell1 = row1.createCell((short) colCount + 18);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(all[3])+"%");

						cell1 = row1.createCell((short) colCount + 19);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(allwgt[3])+"%");
					}
				
//						amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
//					}
				}
//				String amt =  (String) voyAmount.get(objWeeklyPerformances.getVOYAGE_ID());
//				cell1.setCellValue(Double.parseDouble(amt==null ? "0" : amt));
				
				
			}
			 indexValue = record++;
			Row row51 = excelSheet.createRow((short) indexValue);
//			excelSheet.addMergedRegion(new CellRangeAddress(indexValue, (short) indexValue, 0, (short) 5));
			Cell cell33 = row51.createCell((short) 5);
			cell33.setCellStyle(my_style7);
			cell33.setCellValue("Total");
			
			cell33 = row51.createCell((short) teusTotalCellPosition);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(teus);
			
		    cell33 = row51.createCell((short) teusTotalCellPosition+1);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(performa);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+2);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(performed);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+3);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(revenue);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+4);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(cost);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+5);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(provAmount);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+6);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(provcost);
			
			
			cell33 = row51.createCell((short) teusTotalCellPosition+7);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(totRevAmount);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+8);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(totCostAmount);
			
			cell33 = row51.createCell((short) teusTotalCellPosition+9);
			cell33.setCellStyle(my_style7);
			cell33.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell33.setCellValue(pl);

			}
			Row row6 = excelSheet.createRow((short) indexValue + 1);
//			excelSheet.addMergedRegion(new CellRangeAddress(indexValue + 1, (short) indexValue + 1, 0, (short) 5));
			Cell cell4 = row6.createCell((short) 5);
			cell4.setCellStyle(my_style7);
			cell4.setCellValue("Grand Total");
			
			cell4 = row6.createCell((short) teusTotalCellPosition);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(teusTotal);
			
		 	cell4 = row6.createCell((short) teusTotalCellPosition+1);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(performaTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+2);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(performedTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+3);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(revenueTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+4);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(costTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+5);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(provAmountTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+6);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(provcostTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+7);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(totRevAmountTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+8);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(totCostAmountTotal);
			
			cell4 = row6.createCell((short) teusTotalCellPosition+9);
			cell4.setCellStyle(my_style7);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(plTotal);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@RequestMapping(value = "/checkPendingWPRClosed", method = RequestMethod.GET)
	public @ResponseBody Boolean checkWPRClosed(@RequestParam String voyageId) {
		
		boolean isPendingWPRClosed = false;
		
		try {
			
			isPendingWPRClosed = weeklyPerformanceService.checkWPRClosed(voyageId);
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return isPendingWPRClosed;
	}
	
	@RequestMapping(value = "/checkPendingWPRUnlocked", method = RequestMethod.GET)
	public @ResponseBody Boolean checkWPRUnlocked(@RequestParam String voyageId) {
		
		boolean isPendingWPRUnlocked = false;
		
		try {
			
			isPendingWPRUnlocked = weeklyPerformanceService.checkWPRUnlocked(voyageId);
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return isPendingWPRUnlocked;
	}
	
	/**
	 * Cost proforma breakup for a single voyage, shown in the info popup next to
	 * the COST column. Returns the per-head Actual / Proforma / Variance rows plus
	 * the total actual cost.
	 */
	@RequestMapping("/voyagecostdetail")
	public @ResponseBody WeeklyPerformanceResultBean getVoyageCostDetail(@RequestParam("voyage") String voyage) throws CustomException {
		WeeklyPerformanceResultBean resultBean = new WeeklyPerformanceResultBean();
		try {
			List<WprCostDtlBean> costDtlList = weeklyPerformanceService.getVoyageCostDetail(voyage);
			resultBean.setCostDtlList(costDtlList);
			resultBean.setCostTotal(getCostingSummaryTotal(costDtlList));
			resultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			throw new CustomException();
		}
		return resultBean;
	}

	/**
	 * The total actual cost is the "Total Operating Cost" row that
	 * voyage_costing_summary already stores; it sums only the money cost heads, so
	 * summing every row here would double count it (and pull in non-money metrics
	 * such as R/V Days).
	 */
	private double getCostingSummaryTotal(List<WprCostDtlBean> costDtlList) {
		if (costDtlList == null) {
			return 0.0;
		}
		for (WprCostDtlBean costDtlBean : costDtlList) {
			if (costDtlBean.getCostType() != null && costDtlBean.getCostType().trim().equalsIgnoreCase("Total Operating Cost")) {
				return costDtlBean.getActual();
			}
		}
		return 0.0;
	}

	/**
	 * A zero COST means the voyage has not been costed by the system yet, so fall
	 * back to the total actual cost from voyage_costing_summary and flag the row so
	 * the UI can mark the substituted value.
	 */
	private void applyProformaCostWhenZero(List<WeeklyPerformanceBean> weeklyPerformanceBeanList) {
		if (weeklyPerformanceBeanList == null) {
			return;
		}
		for (WeeklyPerformanceBean weeklyPerformanceBean : weeklyPerformanceBeanList) {
			String cost = weeklyPerformanceBean.getCost();
			double costValue = 0.0;
			if (cost != null && !cost.trim().isEmpty()) {
				try {
					costValue = Double.parseDouble(cost.trim());
				} catch (NumberFormatException e) {
					costValue = 0.0;
				}
			}
			if (costValue != 0.0) {
				continue;
			}
			try {
				double total = getCostingSummaryTotal(weeklyPerformanceService.getVoyageCostDetail(weeklyPerformanceBean.getVOYAGE_ID()));
				if (total != 0.0) {
					weeklyPerformanceBean.setCost(String.valueOf(total));
					weeklyPerformanceBean.setCostFromProforma(true);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	/**
	 * Attaches the voyage_costing_summary breakup as an Excel cell comment on the
	 * COST cell, mirroring the on-screen info popup. Silently does nothing when the
	 * voyage has no costing summary.
	 */
	private void attachCostBreakupComment(XSSFSheet excelSheet, Cell costCell, String voyage) {
		if (excelSheet == null || costCell == null || voyage == null || voyage.trim().isEmpty()) {
			return;
		}
		try {
			List<WprCostDtlBean> costDtlList = weeklyPerformanceService.getVoyageCostDetail(voyage);
			if (costDtlList == null || costDtlList.isEmpty()) {
				return;
			}
			DecimalFormat costFormat = new DecimalFormat("#,##0.00");
			StringBuilder commentText = new StringBuilder();
			commentText.append("Cost Breakup - ").append(voyage).append("\n");
			commentText.append("Cost Type | Actual | Proforma | Variance | Remarks\n");
			for (WprCostDtlBean costDtlBean : costDtlList) {
				commentText.append(costDtlBean.getCostType()).append(" | ")
						.append(costFormat.format(costDtlBean.getActual())).append(" | ")
						.append(costFormat.format(costDtlBean.getProforma())).append(" | ")
						.append(costFormat.format(costDtlBean.getVariance()));
				String remarks = costDtlBean.getRemarks();
				if (remarks != null && !remarks.trim().isEmpty()) {
					commentText.append(" | ").append(remarks.trim());
				}
				commentText.append("\n");
			}
			XSSFDrawing drawing = excelSheet.createDrawingPatriarch();
			XSSFClientAnchor anchor = new XSSFClientAnchor();
			int colIndex = costCell.getColumnIndex();
			int rowIndex = costCell.getRowIndex();
			anchor.setCol1(colIndex + 1);
			anchor.setCol2(colIndex + 7);
			anchor.setRow1(rowIndex);
			// keep the comment box a sensible height regardless of head count
			anchor.setRow2(rowIndex + Math.min(costDtlList.size() + 2, 22));
			XSSFComment comment = drawing.createCellComment(anchor);
			comment.setString(new XSSFRichTextString(commentText.toString()));
			costCell.setCellComment(comment);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Cost split for every voyage on the WPR view, in one call. Charter / Bunker / EWRI are the
	 * same GL postings that make up the COST column, so the screen's four columns add back to it
	 * and the Charter / Bunker popups show exactly the lines behind those two figures.
	 */
	@RequestMapping(value = "/getWprCostSplit", method = RequestMethod.POST)
	public @ResponseBody WeeklyPerformanceResultBean getWprCostSplit(@RequestBody List<String> voyages)
			throws CustomException {
		WeeklyPerformanceResultBean resultBean = new WeeklyPerformanceResultBean();
		try {
			resultBean.setCostSplitList(weeklyPerformanceService.getWprCostSplit(voyages));
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return resultBean;
	}


	/** The days-times-daily-rate lines behind a voyage's charter cost, for the WPR view's Charter popup. */
	@RequestMapping(value = "/getCharterHireSplit", method = RequestMethod.GET)
	public @ResponseBody WeeklyPerformanceResultBean getCharterHireSplit(@RequestParam("voyage") String voyage)
			throws CustomException {
		WeeklyPerformanceResultBean resultBean = new WeeklyPerformanceResultBean();
		try {
			resultBean.setCharterSplitList(weeklyPerformanceService.getCharterHireSplit(voyage));
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return resultBean;
	}


	/**
	 * TEU and tonnage utilization for every voyage on the WPR view, in one call - the same two
	 * figures the export carries, so screen and Excel agree. Voyages with nothing on record are
	 * simply absent from the list and the screen shows a dash.
	 */
	@RequestMapping(value = "/getWprUtilization", method = RequestMethod.POST)
	public @ResponseBody WeeklyPerformanceResultBean getWprUtilization(@RequestBody List<String> voyages)
			throws CustomException {
		WeeklyPerformanceResultBean resultBean = new WeeklyPerformanceResultBean();
		try {
			StringBuilder voyageList = new StringBuilder();
			for (String voyage : voyages) {
				if (voyage != null && !voyage.trim().isEmpty()) {
					if (voyageList.length() > 0) {
						voyageList.append(',');
					}
					voyageList.append(voyage.trim());
				}
			}
			resultBean.setUtilizationList(weeklyPerformanceService.getVoyageUtilization(voyageList.toString()));
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return resultBean;
	}


	/**
	 * The MT-times-price-per-MT lines behind a voyage's posted bunker cost, plus the voyage's
	 * bunker per fuel grade as Voyage Costing works it out, for the WPR view's Bunker popup.
	 */
	@RequestMapping(value = "/getBunkerCostSplit", method = RequestMethod.GET)
	public @ResponseBody WeeklyPerformanceResultBean getBunkerCostSplit(@RequestParam("voyage") String voyage)
			throws CustomException {
		WeeklyPerformanceResultBean resultBean = new WeeklyPerformanceResultBean();
		try {
			resultBean.setBunkerSplitList(weeklyPerformanceService.getBunkerCostSplit(voyage));
			resultBean.setBunkerVoyageList(weeklyPerformanceService.getBunkerVoyageCosting(voyage));
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return resultBean;
	}


	/**
	 * The PIN / voucher lines behind a voyage's Port Cost, with the port call each belongs to, for
	 * the WPR view's Port Cost popup. They are the same postings GET_WPR_COST_SPLIT leaves over once
	 * charter, bunker and war risk are taken out, so they add up to the column.
	 */
	@RequestMapping(value = "/getPortCostSplit", method = RequestMethod.GET)
	public @ResponseBody WeeklyPerformanceResultBean getPortCostSplit(@RequestParam("voyage") String voyage)
			throws CustomException {
		WeeklyPerformanceResultBean resultBean = new WeeklyPerformanceResultBean();
		try {
			resultBean.setPortCostList(weeklyPerformanceService.getPortCostSplit(voyage));
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return resultBean;
	}


	/**
	 * The IMR cycle of every voyage on the WPR view, in one call - the Cycle column, worked out the
	 * same way as the export's. Voyages in no cycle come back with a null cycle.
	 */
	@RequestMapping(value = "/getWprCycle", method = RequestMethod.POST)
	public @ResponseBody WeeklyPerformanceResultBean getWprCycle(@RequestBody List<String> voyages)
			throws CustomException {
		WeeklyPerformanceResultBean resultBean = new WeeklyPerformanceResultBean();
		try {
			resultBean.setCycleList(weeklyPerformanceService.getVoyageCycle(voyages));
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return resultBean;
	}

}
