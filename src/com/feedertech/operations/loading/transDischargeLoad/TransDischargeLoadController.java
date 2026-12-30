package com.feedertech.operations.loading.transDischargeLoad;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;
import com.feedertech.operations.loading.transSummary.TransSummaryBean;
import com.feedertech.operations.loading.transSummary.TransSummaryResultBean;
import com.feedertech.operations.loading.transhipmentLoadingSummary.TransshipmentLoadingSummaryResultBean;

@RestController
@RequestMapping(value = "app/transDisLoad")
public class TransDischargeLoadController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransDischargeLoadController.class);
	@Autowired
	private TransDischargeLoadService objTransDischargeLoadService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/uploadfile")
	public @ResponseBody TransDischargeLoadResultBean uploadfile(MultipartFile file, HttpServletRequest request) throws CustomException {
		TransDischargeLoadResultBean objTransDischargeLoadResultBean = new TransDischargeLoadResultBean();
		try {
			String msg = "Not a valid file format";
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {

					objTransDischargeLoadResultBean = objTransDischargeLoadService.uploadfile(file);
					if (TransModuleMailFormat.checkData(objTransDischargeLoadResultBean.getMessage()).equalsIgnoreCase("File uploaded successfully") || !TransModuleMailFormat.checkData(objTransDischargeLoadResultBean.getCode()).isEmpty()) {
						objTransDischargeLoadResultBean.setSuccess(true);						 						
					}  else {
						objTransDischargeLoadResultBean.setSuccess(false);
						 
					}

				} else {
					objTransDischargeLoadResultBean.setSuccess(false);
					objTransDischargeLoadResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objTransDischargeLoadResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objTransDischargeLoadResultBean;
	}

//customerlogin
	@RequestMapping("/uploadfileNew")
	public @ResponseBody TransDischargeLoadResultBean uploadfileNew(MultipartFile file, HttpServletRequest request) throws CustomException {
		TransDischargeLoadResultBean objTransDischargeLoadResultBean = new TransDischargeLoadResultBean();
		try {
			String msg = "Not a valid file format";
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {

					objTransDischargeLoadResultBean = objTransDischargeLoadService.uploadfileNew(file);
					if (TransModuleMailFormat.checkData(objTransDischargeLoadResultBean.getMessage()).equalsIgnoreCase("File uploaded successfully") || !TransModuleMailFormat.checkData(objTransDischargeLoadResultBean.getCode()).isEmpty()) {
						objTransDischargeLoadResultBean.setSuccess(true);						 						
					}  else {
						objTransDischargeLoadResultBean.setSuccess(false);
						 
					}

				} else {
					objTransDischargeLoadResultBean.setSuccess(false);
					objTransDischargeLoadResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objTransDischargeLoadResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objTransDischargeLoadResultBean;
	}

	
	@RequestMapping("/list")
	public @ResponseBody TransDischargeLoadResultBean getQuotationList(@RequestBody TransDischargeLoadBean bean) {
		TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();
		System.out.println(new Date());
		try {

			transDischargeLoadResultBean.setTransDischargeLoadDtlBean(objTransDischargeLoadService.getDischargeData(bean));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3456", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		System.out.println(new Date());
		return transDischargeLoadResultBean;
	}
	
	@RequestMapping("/listNew")
	public @ResponseBody TransDischargeLoadResultBean listNew(@RequestBody TransDischargeLoadBean bean) {
		TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();
		System.out.println(new Date());
		try {

			transDischargeLoadResultBean.setTransDischargeLoadDtlBean(objTransDischargeLoadService.getDischargeDataNew(bean));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return transDischargeLoadResultBean;
	}
	
		
	@RequestMapping("/insert")
	public @ResponseBody TransDischargeLoadResultBean insertUploadedData(@RequestBody TransDischargeLoadResultBean rBean) {
		TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();
		System.out.println(new Date());
		try {
			String msg=objTransDischargeLoadService.insertUploadedData(rBean);
			
			if (msg.equalsIgnoreCase("File uploaded successfully")) {
				transDischargeLoadResultBean.setSuccess(true);
				transDischargeLoadResultBean.setMessage(msg);
			} else {
				transDischargeLoadResultBean.setSuccess(false);
				transDischargeLoadResultBean.setMessage(msg);
			}

 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return transDischargeLoadResultBean;
	}

	//customerlogin
	@RequestMapping("/insertNew")
	public @ResponseBody TransDischargeLoadResultBean insertUploadedDataNew(@RequestBody TransDischargeLoadResultBean rBean) {
		TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();
		System.out.println(new Date());
		try {
			String msg=objTransDischargeLoadService.insertUploadedDataNew(rBean);
			
			if (msg.equalsIgnoreCase("File uploaded successfully")) {
				transDischargeLoadResultBean.setSuccess(true);
				transDischargeLoadResultBean.setMessage(msg);
			} else {
				transDischargeLoadResultBean.setSuccess(false);
				transDischargeLoadResultBean.setMessage(msg);
			}

 
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return transDischargeLoadResultBean;
	}

	
	@RequestMapping("/assignCyfo")
	public @ResponseBody TransSummaryResultBean assignCYfo(@RequestBody TransSummaryResultBean bean) {
		TransSummaryResultBean transSummaryResultBean = new TransSummaryResultBean();
		System.out.println(new Date());
		try {

			transSummaryResultBean = objTransDischargeLoadService.assignCYfo(bean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return transSummaryResultBean;
	}

	@RequestMapping("/assignFifo")
	public @ResponseBody TransSummaryResultBean assignFifo(@RequestBody TransSummaryResultBean bean) {
		TransSummaryResultBean transSummaryResultBean = new TransSummaryResultBean();
		System.out.println(new Date());
		try {

			transSummaryResultBean = objTransDischargeLoadService.assignFifo(bean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return transSummaryResultBean;
	}

	@RequestMapping("/rotation")
	public @ResponseBody TransDischargeLoadResultBean getDisRotationNo(@RequestBody String voyage) {
		TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();
		System.out.println(new Date());
		try {

			transDischargeLoadResultBean.setlCommonUtilityBean(objTransDischargeLoadService.getDisRotationNo(voyage));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return transDischargeLoadResultBean;
	}

	@RequestMapping("/reportDesign")
	public @ResponseBody TransDischargeLoadResultBean reportDesign() throws CustomException {
		TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();

		try {
			transDischargeLoadResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "TransDischargeLoad.xml"));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transDischargeLoadResultBean;
	}

	@RequestMapping("/bulkDelete")
	public @ResponseBody TransDischargeLoadResultBean bulkDelete(@RequestBody TransDischargeLoadResultBean bean) {
		TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();
		System.out.println(new Date());
		try {
			String msg = objTransDischargeLoadService.bulkDelete(bean.getTransDischargeLoadDtlBean());
			transDischargeLoadResultBean.setMessage(msg);

			if (msg.equals("Data Deleted Successfully")) {
				transDischargeLoadResultBean.setSuccess(true);
			} else {
				transDischargeLoadResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			transDischargeLoadResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return transDischargeLoadResultBean;
	}

	@RequestMapping("/exportExcel")
	public @ResponseBody TransshipmentLoadingSummaryResultBean exportCSV(@RequestBody TransSummaryBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();
		try {

			String sFileName = objTransDischargeLoadService.generateExcel(bean, ConfigurationProps.exportFilesPath);
			objBean.setFileName(ConfigurationProps.exportFilesPath + "/" + sFileName);
			objBean.setSuccess(true);
			// objBean.setFileName(sFileName);
		} catch (Exception e) {
			//LOGGER.error("Error in getDischargeTxtFile", e);
			throw new CustomException();
		}
		return objBean;

	}

	//Container Movement
			@RequestMapping("/contMoveUploadfile")
			public @ResponseBody TransDischargeLoadResultBean contMoveUploadfile(MultipartFile file, HttpServletRequest request) throws CustomException {
				TransDischargeLoadResultBean objTransDischargeLoadResultBean = new TransDischargeLoadResultBean();
				try {
					String msg = "Not a valid file format";
					if (!file.isEmpty()) {
						String fileName = file.getOriginalFilename();
						if (fileName.toLowerCase().endsWith("txt")) {

							objTransDischargeLoadResultBean = objTransDischargeLoadService.contMoveUploadfile(file);
							if (TransModuleMailFormat.checkData(objTransDischargeLoadResultBean.getMessage()).equalsIgnoreCase("File uploaded successfully") || !TransModuleMailFormat.checkData(objTransDischargeLoadResultBean.getCode()).isEmpty()) {
								objTransDischargeLoadResultBean.setSuccess(true);						 						
							}  else {
								objTransDischargeLoadResultBean.setSuccess(false);
								 
							}

						} else {
							objTransDischargeLoadResultBean.setSuccess(false);
							objTransDischargeLoadResultBean.setMessage("Not a valid file format");
							System.out.println("Not a valid file format");
						}

					} else {
						objTransDischargeLoadResultBean.setSuccess(false);
					}

				} catch (Exception e) {
					e.printStackTrace();
				}
				return objTransDischargeLoadResultBean;
			}
			
			
			@RequestMapping("/contMovereportDesign")
			public @ResponseBody TransDischargeLoadResultBean contMovereportDesign() throws CustomException {
				TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();

				try {
					transDischargeLoadResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "containermoves.xml"));
				} catch (Exception e) {
					//LOGGER.error("Error", e);
					throw new CustomException();
				}

				return transDischargeLoadResultBean;
			}
			
			
			@RequestMapping("/getContainerMoves")
			public @ResponseBody TransDischargeLoadResultBean getContainerMoves(@RequestBody ContainerMovesBean bean) throws CustomException {
				TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();

				try {
					transDischargeLoadResultBean.setContainerMovesBean(objTransDischargeLoadService.getContainerMoves(bean));
				} catch (Exception e) {
					e.printStackTrace();
					//LOGGER.error("Error", e);
					throw new CustomException();
				} finally {
					try {
						Object beanLog = new Object();
						auditLogDao.auditLogForInsertList(new Object(), "F3595", "", "List");
					} catch (Exception e) {
						// TODO: handle exception
						e.printStackTrace();
					}
				}

				return transDischargeLoadResultBean;
			}
			@RequestMapping(value = "/excel", method = RequestMethod.POST)
			public @ResponseBody ContainerMovesBean ExportExcel(@RequestBody ContainerMovesBean reffbean) throws Exception {
			// TODO Auto-generated method stub
			try {

			List<ContainerMovesBean> list=objTransDischargeLoadService.getContainerMoves(reffbean);
			if (list.size() == 0) {
				ContainerMovesBean bean=new ContainerMovesBean();
			list.add(bean);
			}
			if (list.size() > 0) {
			String fileName = ConfigurationProps.exportFilesPath + "/ContainerMoves.xls";
			System.out.println(fileName);
			WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
			//workbook.createSheet("Report", 0);
			WritableSheet excelSheet = workbook.createSheet("Report", 0);
			workbook.write();
			workbook.close();
			try (OutputStream os = new FileOutputStream(fileName)) {
			List<String> headers = Arrays.asList("CONTAINER NO","AGENT CODE","LINE","SIZE","ACTIVITY TYPE","ROTATION","VESSEL","VOYAGE" , "POD" ,"FPOD", "WEIGHT");
			Context context = new Context();
			context.putVar("subLedger", list);
			SimpleExporter exporter = new SimpleExporter();

			exporter.gridExport(headers,list,"container_no,agent_code,line,size,activity_type,rotation,vessel,voyage,pod,fpod,weight", os);
			
			} catch (Exception e) {
			}
			}
			} catch (DataAccessException e) {
			e.printStackTrace();
			} catch (IOException e1) {
			e1.printStackTrace();
			} catch (WriteException e1) {
			e1.printStackTrace();
			}
			return reffbean;

			}
			
			
			@RequestMapping("/getContainerlist")
			public @ResponseBody TransDischargeLoadResultBean getContainer(@RequestBody TransDischargeLoadBean bean) {
				TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();
				System.out.println(new Date());
				try {

					transDischargeLoadResultBean.setTransDischargeLoadDtlBean(objTransDischargeLoadService.getContainer(bean));
					transDischargeLoadResultBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
					//LOGGER.error("Error", e);
				} finally {
					try {
						Object beanLog = new Object();
						auditLogDao.auditLogForInsertList(new Object(), "F3671", "", "List");
					} catch (Exception e) {
						// TODO: handle exception
						e.printStackTrace();
					}
				}
				System.out.println(new Date());
				return transDischargeLoadResultBean;
			}
			
			@RequestMapping("/reportDesign1")
			public @ResponseBody TransDischargeLoadResultBean reportDesign1() throws CustomException {
				TransDischargeLoadResultBean transDischargeLoadResultBean = new TransDischargeLoadResultBean();

				try {
					transDischargeLoadResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "findContainer.xml"));
				} catch (Exception e) {
					//LOGGER.error("Error", e);
					throw new CustomException();
				}

				return transDischargeLoadResultBean;
			}
			
			@RequestMapping("/linetypelist")
			public @ResponseBody List<SelectivityBean> getSurcharges() throws CustomException {
				List<SelectivityBean> TransDischargeLoadResultBean = new ArrayList<>();
				try {
					TransDischargeLoadResultBean=objTransDischargeLoadService.getSurcharges();
					//((SelectivityBean) TransDischargeLoadResultBean).setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
					//LOGGER.error("Error", e);
					throw new CustomException();

				}
				return TransDischargeLoadResultBean;
			}
			
			@RequestMapping("/shipmentTermlist")
			public @ResponseBody List<SelectivityBean> getshipmentTermlist() throws CustomException {
				List<SelectivityBean> TransDischargeLoadResultBean = new ArrayList<>();
				try {
					TransDischargeLoadResultBean=objTransDischargeLoadService.getshipmentTermlist();
					//((SelectivityBean) TransDischargeLoadResultBean).setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
					//LOGGER.error("Error", e);
					throw new CustomException();

				}
				return TransDischargeLoadResultBean;
			}
			
			@RequestMapping("/cntrMoveFpodList")
			public @ResponseBody List<SelectivityBean> cntrMoveFpodList() throws CustomException {
				List<SelectivityBean> TransDischargeLoadResultBean = new ArrayList<>();
				try {
					TransDischargeLoadResultBean=objTransDischargeLoadService.getFpodList();
					//((SelectivityBean) TransDischargeLoadResultBean).setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
					//LOGGER.error("Error", e);
					throw new CustomException();

				}
				return TransDischargeLoadResultBean;
			}
			
			// excel
			@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
			public @ResponseBody TransDischargeLoadResultBean exportExcel(@RequestBody ContainerMovesBean bean, HttpServletRequest request,
					HttpServletResponse response) throws CustomException {
				TransDischargeLoadResultBean TransDischargeLoadResultBean = new TransDischargeLoadResultBean();
				try {
					objTransDischargeLoadService.excellexport(bean, ConfigurationProps.exportFilesPath, null);
					TransDischargeLoadResultBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
				return TransDischargeLoadResultBean;
			}
			
}
