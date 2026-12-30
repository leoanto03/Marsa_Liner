package com.feedertech.master.territorySales;

import java.io.File;
import java.io.FileOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;



@RestController
@RequestMapping(value = "app/territorySales")
public class TerritorySalesController {
	private final static Logger LOGGER = LoggerFactory.getLogger(TerritorySalesController.class);

	@Autowired
	TerritorySalesService territoySalesService;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@RequestMapping("/list")
	public @ResponseBody TerritorySalesResultBean getList(@RequestBody TerritorySalesBean bean) throws CustomException {
		TerritorySalesResultBean resultBean = new TerritorySalesResultBean();

		try {
			resultBean = territoySalesService.getList(bean);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	//customerBasedOnTerri
	
	
	//Add Method
	@RequestMapping(value = "/save" ,method = RequestMethod.POST)
	public TerritorySalesBean save(@RequestBody TerritorySalesBean bean) {
		TerritorySalesBean objTerritorySalesBean = new TerritorySalesBean();
		try {
			objTerritorySalesBean = territoySalesService.insert(bean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return objTerritorySalesBean;

	}
	
	
	//Edit Method
			@RequestMapping(value="/edit") 
			public @ResponseBody  TerritorySalesBean getEdit(@RequestParam("code") String no) {
			
				TerritorySalesBean bean = new TerritorySalesBean();
				try {
					bean = territoySalesService.edit(no);
				}catch(Exception e) {
					e.printStackTrace();
				}

				return bean;
			}
			
			
			//Update Method
			@RequestMapping(value = "/update" ,method = RequestMethod.POST)
			public  TerritorySalesBean update(@RequestBody TerritorySalesBean bean) {
				TerritorySalesBean bean1 = new TerritorySalesBean();
				try {
					bean1 = territoySalesService.update(bean);
					
				} catch (Exception e) {
					e.printStackTrace();
				} 
				return bean1;
			}
			//Delete Method
			@RequestMapping(value="/delete") 
			public TerritorySalesBean delete(@RequestParam("code") String no)
				{
				TerritorySalesBean bean = new TerritorySalesBean();
					return bean = territoySalesService.delete(no);
				}
			
			
			@RequestMapping(value = "/insertFilesNew" ,method = RequestMethod.POST)
			public  TerritoryRevenueBean insertFilesNew(@RequestParam String code, @RequestParam String filename, @RequestParam String filepath, @RequestParam String pol,@RequestParam String seq,@RequestParam String fromDate,@RequestParam String toDate,@RequestParam String month) {
				TerritoryRevenueBean bean1 = new TerritoryRevenueBean();
				try {
					bean1 = territoySalesService.insertFilesNew(code,filename,filepath,pol, seq, fromDate, toDate, month);
					
				} catch (Exception e) {
					e.printStackTrace();
				} 
				return bean1;
			}
	
	
			@RequestMapping(value = "/ExportExcel",method = RequestMethod.POST)
			public @ResponseBody TerritorySalesBean getExcelReportExportList(@RequestBody TerritorySalesBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {
				TerritorySalesBean rsbean = new TerritorySalesBean();
		 		try {
		 			 territoySalesService.ExportExcel( bean,ConfigurationProps.exportFilesPath);

		 		} catch (Exception e) {
					//System.out.println(e);
				}
				return rsbean;
			}
			 
			/// Territory Summary export Excel
			@RequestMapping(value = "/TerritorySummaryexportExcel",method = RequestMethod.POST)
			public @ResponseBody TerritorySalesBean getExcelReportExportListSummary(@RequestBody TerritorySalesBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {	
				TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();
				try {
					TerritorySummaryReport.setTerritorySummaryList(territoySalesService.TerritorySummaryexportExcel(bean,ConfigurationProps.exportFilesPath));
					TerritorySummaryReport.setIsSuccess(true);
				} catch (Exception e) {
					LOGGER.error("Error", e);
					throw new CustomException();
				}
			  //System.out.println(TerritorySummaryReport);
				return TerritorySummaryReport;
				
			}
	
	
	        /// Location Summary export Excel
			@RequestMapping(value = "/LocationSummaryexportExcel",method = RequestMethod.POST)
			public @ResponseBody TerritorySalesBean getLocationSummaryExportExcel(@RequestBody TerritorySalesBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {	
				TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();
				try {
					TerritorySummaryReport.setTerritorySummaryList(territoySalesService.LocationExportExcel(bean,ConfigurationProps.exportFilesPath));
					TerritorySummaryReport.setIsSuccess(true);
				} catch (Exception e) {
					LOGGER.error("Error", e);
					throw new CustomException();
				}
			  //System.out.println(TerritorySummaryReport);
				return TerritorySummaryReport;
				
			}
			
			
			@RequestMapping(value = "/CountryTerritorySummaryexportExcel",method = RequestMethod.POST)
			public @ResponseBody TerritorySalesBean getCountryTerritorySummaryexportExcel(@RequestBody TerritorySalesBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {	
				TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();
				try {
					TerritorySummaryReport.setTerritorySummaryList(territoySalesService.CountryTerritorySummaryExportExcel(bean,ConfigurationProps.exportFilesPath));
					TerritorySummaryReport.setIsSuccess(true);
				} catch (Exception e) {
					LOGGER.error("Error", e);
					throw new CustomException();
				}
			  //System.out.println(TerritorySummaryReport);
				return TerritorySummaryReport;
				
			}
			
			/// CountryToRegionSummaryexportExcel
			@RequestMapping(value = "/CountryToRegionSummaryexportExcel",method = RequestMethod.POST)
			public @ResponseBody TerritorySalesBean getCountryToRegionSummaryexportExcel(@RequestBody TerritorySalesBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {	
				TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();
				try {
					TerritorySummaryReport.setTerritorySummaryList(territoySalesService.CountryToRegionSummaryexportExcel(bean,ConfigurationProps.exportFilesPath));
					TerritorySummaryReport.setIsSuccess(true);
				} catch (Exception e) {
					LOGGER.error("Error", e);
					throw new CustomException();
				}
			  //System.out.println(TerritorySummaryReport);
				return TerritorySummaryReport;
				
			}
			
			
			/// RegionToRegionSummaryexportExcel
			@RequestMapping(value = "/RegionToRegionexportExcel",method = RequestMethod.POST)
			public @ResponseBody TerritorySalesBean getRegionToRegionexportExcel(@RequestBody TerritorySalesBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {	
				TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();
				try {
					TerritorySummaryReport.setTerritorySummaryList(territoySalesService.RegionToRegionexportExcelService(bean,ConfigurationProps.exportFilesPath));
					TerritorySummaryReport.setIsSuccess(true);
				} catch (Exception e) {
					LOGGER.error("Error", e);
					throw new CustomException();
				}
			  //System.out.println(TerritorySummaryReport);
				return TerritorySummaryReport;
				
			}
			
			
	
	
	
	@RequestMapping(value = "/territoryList")
	public List<SelectivityBean> territoryList(@RequestParam("region") String region) {
		List<SelectivityBean> territoryList = new ArrayList<SelectivityBean>();
		try {
			territoryList = territoySalesService.territoryList(region);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return territoryList;

	}
	
	@RequestMapping("/getTerritoryPortCodePair")
	public @ResponseBody CommonUtilityResultBean getTerritoryPortCodePair(@RequestBody TerritorySalesBean tsbean) throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try { 
			commonUtilityResultBean.setResMap(territoySalesService.getTerritoryPortCodePair(tsbean));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}
	
	
	@RequestMapping("/getTerritoryPortCode")
	public @ResponseBody CommonUtilityResultBean getTerritoryPortCode(@RequestParam("id") String no) throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try { 
			commonUtilityResultBean.setCommonUtilityBean(territoySalesService.getTerritoryPortCode(no));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}
	
	@RequestMapping("/summaryList")
	public @ResponseBody TerritorySalesResultBean summaryList(@RequestBody TerritorySalesBean bean) throws CustomException {
		TerritorySalesResultBean resultBean = new TerritorySalesResultBean();

		try {
			resultBean = territoySalesService.getSummaryList(bean);
 
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/getTerritorySummaryReport")
	public @ResponseBody TerritorySalesBean getTerritorSummaryReport(@RequestBody TerritorySalesBean bean) throws CustomException {
		// //System.out.println(new Date());
		TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();

		try {
			TerritorySummaryReport.setTerritorySummaryList(territoySalesService.getTerritorSummaryReport(bean));
			TerritorySummaryReport.setIsSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
	  //System.out.println(TerritorySummaryReport);
		return TerritorySummaryReport;
	}
	
	@RequestMapping("/getLocationSummaryReport")
	public @ResponseBody TerritorySalesBean getLocationSummaryReport(@RequestBody TerritorySalesBean bean) throws CustomException {

		TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();

		try {
			TerritorySummaryReport.setTerritorySummaryList(territoySalesService.getLocationSummaryReport(bean));
			TerritorySummaryReport.setIsSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		// //System.out.println(new Date());
		return TerritorySummaryReport;
	}
	
	
	@RequestMapping("/getCountryTerritorySummaryReport")
	public @ResponseBody TerritorySalesBean getCountryTerritorySummaryReport(@RequestBody TerritorySalesBean bean) throws CustomException {
		// //System.out.println(new Date());
		TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();

		try {
			TerritorySummaryReport.setTerritorySummaryList(territoySalesService.getCountryTerritorySummaryReport(bean));
			TerritorySummaryReport.setIsSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		// //System.out.println(new Date());
		return TerritorySummaryReport;
	}
	
	
	@RequestMapping("/getCountryToRegionSummaryReport")
	public @ResponseBody TerritorySalesBean getCountryToRegionSummaryReport(@RequestBody TerritorySalesBean bean) throws CustomException {
		// //System.out.println(new Date());
		TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();

		try {
			TerritorySummaryReport.setTerritorySummaryList(territoySalesService.getCountryToRegionSummaryReport(bean));
			TerritorySummaryReport.setIsSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		// //System.out.println(new Date());
		return TerritorySummaryReport;
	}
	
	
	@RequestMapping("/getRegionToRegionSummaryReport")
	public @ResponseBody TerritorySalesBean getRegionToRegionSummaryReport(@RequestBody TerritorySalesBean bean) throws CustomException {
		// //System.out.println(new Date());
		TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();

		try {
			TerritorySummaryReport.setTerritorySummaryList(territoySalesService.getRegionToRegionSummaryReport(bean));
			TerritorySummaryReport.setIsSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		// //System.out.println(new Date());
		return TerritorySummaryReport;
	}
	
	
	@RequestMapping("/getTerritorySummaryReport1")
	public @ResponseBody CommonUtilityResultBean getTerritorSummaryReport1(@RequestBody TerritorySalesBean bean) throws CustomException {
		// //System.out.println(new Date());
		TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		try { 
			commonUtilityResultBean.setResMap(territoySalesService.getTerritorSummaryReport1(bean));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}
	
	
	
	//for revenue
	@RequestMapping("/uploadfile")
	public @ResponseBody TerritorySalesResultBean uploadFile(MultipartFile file,String fromDate,String toDate, String revMonth) throws CustomException {
		TerritorySalesResultBean resultBean = new TerritorySalesResultBean();
		TerritoryRevenueBean revbean = new TerritoryRevenueBean();
		
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
						
				
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {

					resultBean = territoySalesService.uploadFile(file,fromDate,toDate);
					
					//System.out.println(resultBean.getTerritoryRevenueBean().getPol());
					String pol=resultBean.getTerritoryRevenueBean().getPol();
					
					//System.out.println(resultBean.getTerritoryRevenueBean().getLocalNo());
					String seq=resultBean.getTerritoryRevenueBean().getLocalNo();
					
					String code = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_CODE_Upload , String.class);

					//code = "FR" + code;
					String filepath = ConfigurationProps.exportFilesPath+"/"+code;
					String path = filepath+"/"+ file.getOriginalFilename();

					File checkfile = new File(filepath);
					if (!checkfile.exists())
						checkfile.mkdir();

					File convFile = new File(path);

					FileOutputStream fos = new FileOutputStream(convFile);
					fos.write(file.getBytes());
					fos.close();
					
					int count = territoySalesService.getFileUploadCount(fromDate, toDate, pol);
					if (count > 0) {
						
						revbean.setCount(count);
						revbean.setCode(code);
						revbean.setSeq(seq);
						revbean.setFromDate(fromDate);
						revbean.setToDate(toDate);
						revbean.setPol(pol);
						revbean.setFileName(file.getOriginalFilename());
						revbean.setFilePath(filepath);
						resultBean.setTerritoryRevenueBean(revbean);
						revbean.setRevMonth(revMonth);
						resultBean.setSuccess(true);
						return resultBean;
					}else {
						territoySalesService.insertFiles(code, file.getOriginalFilename(),filepath,pol,seq,fromDate,toDate,revMonth);
					}
				} else {
					resultBean.setSuccess(false);
					resultBean.setMessage("Not a valid file format");
					//System.out.println("Not a valid file format");
				}

			} else {
				resultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value="/viewlist") 
	public @ResponseBody  TerritoryRevenueBean getTerritoryOutlookRevView(@RequestBody TerritoryRevenueBean bean) {
	
		try {
			bean = territoySalesService.getTerritoryOutlookRevView(bean);
		}catch(Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
	
	@RequestMapping(value = "/updateTerrRevOutlook" ,method = RequestMethod.POST)
	public  TerritoryRevenueBean updateRevOutlook(@RequestBody TerritoryRevenueBean bean) {
		TerritoryRevenueBean bean1 = new TerritoryRevenueBean();
		try {
			bean1 = territoySalesService.updateRevOutlook(bean);
			
		} catch (Exception e) {
			e.printStackTrace();
		} 
		return bean1;
	}
	
	@RequestMapping("/filelist")
	public  @ResponseBody List<TerritoryRevenueBean> getFileList() {
		TerritorySalesResultBean resultBean = new TerritorySalesResultBean();

	//System.out.println("Get all list...");
	List<TerritoryRevenueBean> slotpurchaselist = new ArrayList<>();
	try {
		slotpurchaselist = territoySalesService.getFileList();
	} catch (Exception e) {
		e.printStackTrace();
	}

	return slotpurchaselist;
}
	
	@RequestMapping("/filelist1")
	public  @ResponseBody List<TerritoryRevenueBean> getFileList1(@RequestBody TerritoryRevenueBean bean) {
		TerritorySalesResultBean resultBean = new TerritorySalesResultBean();

	//System.out.println("Get all list...");
	List<TerritoryRevenueBean> slotpurchaselist = new ArrayList<>();
	try {
		slotpurchaselist = territoySalesService.getFileList1(bean);
	} catch (Exception e) {
		e.printStackTrace();
	}

	return slotpurchaselist;
}
	
	
/***********************ALLOCATION*******************************/	
	@RequestMapping("/getlist")
	public @ResponseBody TerritorySalesResultBean getTerritoryAllocationList(@RequestBody TerritorySalesBean bean) throws CustomException {
		TerritorySalesResultBean resultBean = new TerritorySalesResultBean();

		try {
			resultBean = territoySalesService.getTerritoryAllocationList( bean);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/getTerritorycodePair")
	public @ResponseBody TerritorySalesResultBean getTerritorycodePair(@RequestBody TerritorySalesBean bean) throws CustomException {
		TerritorySalesResultBean resultBean = new TerritorySalesResultBean();

		try {
			resultBean = territoySalesService.getTerritorycodePair(bean);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	
	
		@RequestMapping(value="/viewOutlook") 
		public @ResponseBody  TerritorySalesBean viewOutlook(@RequestBody TerritorySalesBean bean) {
		
			try {
				bean = territoySalesService.viewOutlook(bean);
			}catch(Exception e) {
				e.printStackTrace();
			}

			return bean;
		}
		
		@RequestMapping(value="/getCount") 
		public @ResponseBody  TerritorySalesBean getCount(@RequestBody TerritorySalesBean bean) {
		
			try {
				bean = territoySalesService.getCount(bean);
			}catch(Exception e) {
				e.printStackTrace();
			}

			return bean;
		}
		
		
		@RequestMapping(value="/getterritoryList") 
		public @ResponseBody  TerritorySalesBean getterritoryActList(@RequestBody TerritorySalesBean bean) {
		
			try {
				bean = territoySalesService.getterritoryActList(bean);
			}catch(Exception e) {
				e.printStackTrace();
			}

			return bean;
		}
		
		
		@RequestMapping(value="/territoryList1") 
		public @ResponseBody  LocalDtlBean territoryList1(@RequestParam("id") String pol) {
		
			LocalDtlBean TerritorySummaryReport = new LocalDtlBean();

			try {
				
				TerritorySummaryReport.setTerritoryList(territoySalesService.territoryList1(pol));
			}catch(Exception e) {
				e.printStackTrace();
			}

			return TerritorySummaryReport;
		}
		
		@RequestMapping(value="/territoryListCountry") 
		public @ResponseBody  LocalDtlBean territoryListCountry(@RequestParam("id") String Countrycode) {
		
			LocalDtlBean TerritorySummaryReport = new LocalDtlBean();

			try {
				
				TerritorySummaryReport.setTerritoryList(territoySalesService.territoryListCountry(Countrycode));
			}catch(Exception e) {
				e.printStackTrace();
			}

			return TerritorySummaryReport;
		}
		
		
		
		//Add Method
		@RequestMapping(value = "/saveTerritory" ,method = RequestMethod.POST)
		public TerritorySalesBean saveTerritory(@RequestBody TerritorySalesBean bean) {
			TerritorySalesBean objTerritorySalesBean = new TerritorySalesBean();
			try {
				objTerritorySalesBean = territoySalesService.saveTerritory(bean);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
			return objTerritorySalesBean;

		}
		
		@RequestMapping(value = "/updatepreplanTerritory" ,method = RequestMethod.POST)
		public TerritorySalesBean updatepreplanTerritory(@RequestBody TerritorySalesBean bean) {
			TerritorySalesBean objTerritorySalesBean = new TerritorySalesBean();
			try {
				objTerritorySalesBean = territoySalesService.updatepreplanTerritory(bean);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
			return objTerritorySalesBean;

		}
		
		
		@RequestMapping(value="/editTerritory") 
		public @ResponseBody  TerritorySalesBean getEditAllocation(@RequestParam("taCode") String taCode) {
		
			TerritorySalesBean bean = new TerritorySalesBean();
			try {
				bean = territoySalesService.editAllocation(taCode);
			}catch(Exception e) {
				e.printStackTrace();
			}

			return bean;
		}
		
		@RequestMapping(value="/getTerritoryDetails") 
		public @ResponseBody  TerritorySalesBean getTerritoryDetails(@RequestParam("taCode") String taCode,@RequestParam("Territory_code") String Territory_code) {
		
			TerritorySalesBean bean = new TerritorySalesBean();
			try {
				bean = territoySalesService.getTerritoryDetails(taCode,Territory_code);
			}catch(Exception e) {
				e.printStackTrace();
			}

			return bean;
		}
		
		@RequestMapping(value="/preplanviewTerritoryDetails") 
		public @ResponseBody  TerritorySalesBean preplanviewTerritoryDetails(@RequestParam("taCode") String taCode,@RequestParam("Territory_code") String Territory_code) {
		
			TerritorySalesBean bean = new TerritorySalesBean();
			try {
				bean = territoySalesService.preplanviewTerritoryDetails(taCode,Territory_code);
			}catch(Exception e) {
				e.printStackTrace();
			}

			return bean;
		}
		
		@RequestMapping(value="/getTerritory_Allocation_code") 
		public @ResponseBody TerritorySalesBean getTerritory_Allocation_code(@RequestParam("Territory_code") String Territory_code) {
		  
			TerritorySalesBean bean = new TerritorySalesBean();

		    try {
		    	bean = territoySalesService.getTerritory_Allocation_code(Territory_code);
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return bean;
		}

		
		
		@RequestMapping(value="/viewTerritory") 
		public @ResponseBody  TerritorySalesBean getViewAllocation(@RequestParam("taCode") String taCode) {
		
			TerritorySalesBean bean = new TerritorySalesBean();
			try {
				bean = territoySalesService.viewAllocation(taCode);
			}catch(Exception e) {
				e.printStackTrace();
			}

			return bean;
		}
		
		
		//Update Method
		@RequestMapping(value = "/updateTerritory" ,method = RequestMethod.POST)
		public  TerritorySalesBean updateAllocation(@RequestBody TerritorySalesBean bean) {
			TerritorySalesBean bean1 = new TerritorySalesBean();
			try {
				bean1 = territoySalesService.updateAllocation(bean);
				
			} catch (Exception e) {
				e.printStackTrace();
			} 
			return bean1;
		}
		
	
		@RequestMapping("/getTerritoryAllocationReport")
		public @ResponseBody TerritorySalesBean getTerritoryAllocationReport(@RequestBody TerritorySalesBean bean) throws CustomException {

			TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();

			try {
				TerritorySummaryReport.setTerrAllocationReport(territoySalesService.getTerritoryAllocationReport(bean));
				TerritorySummaryReport.setIsSuccess(true);
			} catch (Exception e) {
				LOGGER.error("Error", e);
				throw new CustomException();
			}
			// //System.out.println(new Date());
			return TerritorySummaryReport;
		}
		
		@RequestMapping("/getTerritoryAllocationAllReport")
		public @ResponseBody  TerritorySalesBean getTerritoryAllocationAllReport(@RequestBody TerritorySalesBean bean) {
		
			try {
				bean = territoySalesService.getTerritoryAllocationAllReport(bean);
			}catch(Exception e) {
				e.printStackTrace();
			}

			return bean;
		}
	
		@RequestMapping(value="/territory") 
		public @ResponseBody  TerritorySalesBean territory(@RequestParam("pol") String pol,@RequestParam("terrcode") String terrcode) {
		  TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();
           try {
			  TerritorySummaryReport.setTerritory(territoySalesService.territory(pol,terrcode));
			}catch(Exception e) {
				e.printStackTrace();
			}

			return TerritorySummaryReport;
		}
		
		
	   @RequestMapping("/getTerritoryWiseReport")
		public @ResponseBody  TerritorySalesBean getTerritoryWiseReport(@RequestBody TerritorySalesBean bean) {
		
			try {
				bean = territoySalesService.getTerritoryWiseReport(bean);
			}catch(Exception e) {
				e.printStackTrace();
			}

			return bean;
		}
		
	   @RequestMapping("/getTerritoryWiseReport1")
		public @ResponseBody  TerritorySalesBean getTerritoryWiseReport1(@RequestBody TerritorySalesBean bean) {
		
			try {
				bean = territoySalesService.getTerritoryWiseReport1(bean);
			}catch(Exception e) {
				e.printStackTrace();
			}

			return bean;
		}
		
		@RequestMapping(value = "/getTerritoryExportExcel",method = RequestMethod.POST)
		public @ResponseBody TerritorySalesBean getTerritoryExportExcel(@RequestBody TerritorySalesBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {	
			TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();
			try {
				TerritorySummaryReport.setTerrAllocationReport(territoySalesService.getTerritoryExportExcel(bean,ConfigurationProps.exportFilesPath));
				TerritorySummaryReport.setIsSuccess(true);
			} catch (Exception e) {
				LOGGER.error("Error", e);
				throw new CustomException();
			}
		  //System.out.println(TerritorySummaryReport);
			return TerritorySummaryReport;
			
		}
		
		@RequestMapping(value = "/getTerritoryWiseExportExcel",method = RequestMethod.POST)
		public @ResponseBody TerritorySalesBean getTerritoryWiseExportExcel(@RequestBody TerritorySalesBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {	
			TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();
			try {
				TerritorySummaryReport=	(territoySalesService.getTerritoryWiseExportExcel(bean,ConfigurationProps.exportFilesPath));
				TerritorySummaryReport.setIsSuccess(true);
			} catch (Exception e) {
				LOGGER.error("Error", e);
				throw new CustomException();
			}
		  //System.out.println(TerritorySummaryReport);
			return TerritorySummaryReport;
			
		}
		
		
		@RequestMapping(value = "/getTerritoryAllExportExcel",method = RequestMethod.POST)
		public @ResponseBody TerritorySalesBean getTerritoryAllExportExcel(@RequestBody TerritorySalesBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {	
			TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();
			try {
				TerritorySummaryReport=territoySalesService.getTerritoryAllExportExcel(bean,ConfigurationProps.exportFilesPath);
				TerritorySummaryReport.setIsSuccess(true);
			} catch (Exception e) {
				LOGGER.error("Error", e);
				throw new CustomException();
			}
		  //System.out.println(TerritorySummaryReport);
			return TerritorySummaryReport;
			
		}
		/******************************************************/
		
		@RequestMapping("/getLocationSummaryReport2")
		public @ResponseBody TerritorySalesBean getLocationSummaryReport2(@RequestBody TerritorySalesBean bean) throws CustomException {

			TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();

			try {
				TerritorySummaryReport.setTerritorySummaryList(territoySalesService.getLocationSummaryReport2(bean));
				TerritorySummaryReport.setIsSuccess(true);
			} catch (Exception e) {
				LOGGER.error("Error", e);
				throw new CustomException();
			}
			// //System.out.println(new Date());
			return TerritorySummaryReport;
		}
		
		
		   /// Location Summary - II export Excel
					@RequestMapping(value = "/LocationSummaryexportExcel2",method = RequestMethod.POST)
					public @ResponseBody TerritorySalesBean getLocationSummaryExportExcel2(@RequestBody TerritorySalesBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {	
						TerritorySalesBean TerritorySummaryReport = new TerritorySalesBean();
						try {
							TerritorySummaryReport.setTerritorySummaryList(territoySalesService.LocationExportExcel2(bean,ConfigurationProps.exportFilesPath));
							TerritorySummaryReport.setIsSuccess(true);
						} catch (Exception e) {
							LOGGER.error("Error", e);
							throw new CustomException();
						}
					  //System.out.println(TerritorySummaryReport);
						return TerritorySummaryReport;
						
					}
			
					@RequestMapping(value = "/deleteTerritoryAllocation")
					public @ResponseBody TerritorySalesBean deleteTerritory(@RequestParam("taCode") String taCode) throws CustomException {
						boolean isDeleted = false;
						
						TerritorySalesBean objAgentMaster = new TerritorySalesBean();
							objAgentMaster = territoySalesService.deleteTerritory(taCode);
							return objAgentMaster;
					
					}
					
					
					
					@RequestMapping(value = "/TerritorySummaryexportExcelNew",method = RequestMethod.POST)
					public @ResponseBody TerritorySalesResultBean getTerritorySummaryexportExcelNew(@RequestBody TerritorySalesBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {	
						TerritorySalesResultBean TerritorySummaryReport = new TerritorySalesResultBean();
						
						try {
							TerritorySummaryReport.setTerritorySummaryIList(territoySalesService.getTerritorySummaryexportExcelNew(bean,ConfigurationProps.exportFilesPath));
							TerritorySummaryReport.setSuccess(true);
						} catch (Exception e) {
							LOGGER.error("Error", e);
							throw new CustomException();
						}
					  //System.out.println(TerritorySummaryReport);
						return TerritorySummaryReport;
						
					}
					
					
					//Added 28/11/2023
					
					@RequestMapping(value = "/requestSave" ,method = RequestMethod.POST)
					public @ResponseBody TerritorySalesBean requestSave(@RequestBody TerritorySalesBean bean) {
						TerritorySalesBean rtbean = new TerritorySalesBean();
						try {
							rtbean = territoySalesService.requestSave(bean);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} 
						return rtbean;

					}
					
					@RequestMapping(value = "/getRequestVerify" ,method = RequestMethod.POST)
					public @ResponseBody TerritorySalesBean getRequestVerify(@RequestBody TerritorySalesBean bean) {
						TerritorySalesBean rtbean = new TerritorySalesBean();
						try {
							rtbean = territoySalesService.getRequestVerify(bean);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} 
						return rtbean;

					}
					
					@RequestMapping(value = "/getRequestDetails" ,method = RequestMethod.POST)
					public @ResponseBody TerritorySalesBean getRequestDetails(@RequestBody TerritorySalesBean bean) {
						TerritorySalesBean rtbean = new TerritorySalesBean();
						try {
							rtbean = territoySalesService.getRequestDetails(bean);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} 
						return rtbean;

					}
					
					@RequestMapping(value = "/approve" ,method = RequestMethod.POST)
					public @ResponseBody TerritorySalesBean approve(@RequestBody TerritorySalesBean bean) {
						TerritorySalesBean rtbean = new TerritorySalesBean();
						try {
							rtbean = territoySalesService.approve(bean);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} 
						return rtbean;

					}
					
					@RequestMapping(value = "/editCheck" ,method = RequestMethod.POST)
					public @ResponseBody TerritorySalesBean editCheck(@RequestParam("tsCode") String tsCode) {
						TerritorySalesBean rtbean = new TerritorySalesBean();
						try {
							rtbean = territoySalesService.editCheck(tsCode);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} 
						return rtbean;

					}
					
					
					@RequestMapping(value = "/importExcel",method = RequestMethod.POST)
					public @ResponseBody TerritorySalesBean getImportExcel(@RequestBody TerritorySalesBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {
						TerritorySalesBean rsbean = new TerritorySalesBean();
				 		try {
				 			 territoySalesService.getImportExcel( bean,ConfigurationProps.exportFilesPath);
				 			rsbean.setIsSuccess(true);

				 		} catch (Exception e) {
							//System.out.println(e);
						}
						return rsbean;
					}
					
					
					@RequestMapping(value = "/editImportExcel",method = RequestMethod.POST)
					public @ResponseBody TerritorySalesBean editImportExcel(@RequestBody TerritorySalesBean bean, HttpServletRequest request,HttpServletResponse response) throws Exception {
						TerritorySalesBean rsbean = new TerritorySalesBean();
				 		try {
				 			 territoySalesService.editImportExcel( bean,ConfigurationProps.exportFilesPath);
				 			rsbean.setIsSuccess(true);

				 		} catch (Exception e) {
							//System.out.println(e);
						}
						return rsbean;
					}
					
					
					
					@RequestMapping("/uploadfileNew")
					public @ResponseBody CommonUtilityResultBean uploadfileNew(MultipartFile file) throws CustomException {
						CommonUtilityResultBean resultBean = new CommonUtilityResultBean();
						try {
							if (!file.isEmpty()) {
								String fileName = file.getOriginalFilename();
								long fileSizeby = file.getSize();
								 long fileSizeMB = fileSizeby / (1024 * 1024);
								if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
										if(fileSizeMB<=10) {
									resultBean = territoySalesService.uploadFileNew(file);
								}else {
									resultBean.setSuccess(false);
									resultBean.setMessage("File size should be less then 10 MB");
									//System.out.println("File size should be less then 10 MB");
								}
								} else {
									resultBean.setSuccess(false);
									resultBean.setMessage("Not a valid file format");
									//System.out.println("Not a valid file format");
								}

							} else {
								resultBean.setSuccess(false);
							}
						} catch (Exception e) {
							e.printStackTrace();
						}
						return resultBean;
					}
					
}
