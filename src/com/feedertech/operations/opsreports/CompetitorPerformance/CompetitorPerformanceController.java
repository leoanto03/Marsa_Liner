package com.feedertech.operations.opsreports.CompetitorPerformance;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/competitorPerformanceCtrl")
public class CompetitorPerformanceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CompetitorPerformanceController.class);

	@Autowired
	CompetitorPerformanceService competitorPerformanceService;

	@RequestMapping("/list")
	public @ResponseBody CompetitorPerformanceResultBean getCompetitorPerformanceList(@RequestParam("limit") int limit,
			@RequestParam("offset") int offset) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		if (offset < 5000) {
			try {
				objCompetitorPerformanceResultBean
						.setlCompetitorPerformanceBean(competitorPerformanceService.getCompetitorPerformanceList(limit, offset));
				objCompetitorPerformanceResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objCompetitorPerformanceResultBean;
	}

	@RequestMapping("/getDetails")
	public @ResponseBody CompetitorPerformanceResultBean getDetails(@RequestBody String mmrId) throws CustomException {

		CompetitorPerformanceResultBean competitorPerformanceResultBean = new CompetitorPerformanceResultBean();

		try {
			competitorPerformanceResultBean.setObjCompetitorPerformanceBean(competitorPerformanceService.getDetails(mmrId));
			competitorPerformanceResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return competitorPerformanceResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean delete(@RequestBody String mmrId) throws CustomException {
		boolean delete = false;
		try {
			competitorPerformanceService.delete(mmrId);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}

	@RequestMapping("/getPort")
	public @ResponseBody CompetitorPerformanceResultBean getPort() throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		try {
			objCompetitorPerformanceResultBean = competitorPerformanceService.getPort();
			objCompetitorPerformanceResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCompetitorPerformanceResultBean;
	}

	@RequestMapping("/bulkDelete")
	public @ResponseBody boolean bulkDelete(@RequestBody CompetitorPerformanceBean objCompetitorPerformanceBean) throws CustomException {
		boolean delete = false;
		try {
			System.out.println("test");
			competitorPerformanceService.bulkDelete(objCompetitorPerformanceBean);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}

	@RequestMapping(value = "/uploadfile", method = RequestMethod.POST)
	public @ResponseBody CompetitorPerformanceResultBean uploadFile(MultipartFile file, String fromMonth, String fromYear, String pol, String pod)
			throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		String msg = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {

					msg = competitorPerformanceService.uploadFile(file, fromMonth, fromYear, pol, pod);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objCompetitorPerformanceResultBean.setSuccess(true);
						objCompetitorPerformanceResultBean.setMessage(msg);
					} else {
						objCompetitorPerformanceResultBean.setSuccess(false);
						objCompetitorPerformanceResultBean.setMessage(msg);
					}

				} else {
					objCompetitorPerformanceResultBean.setSuccess(false);
					objCompetitorPerformanceResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objCompetitorPerformanceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompetitorPerformanceResultBean;
	}

	@RequestMapping(value = "/uploadFileFormat1", method = RequestMethod.POST)
	public @ResponseBody CompetitorPerformanceResultBean uploadFileFormat1(MultipartFile file, String fromMonth, String fromYear, String pol,
			String pod) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		String msg = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {

					msg = competitorPerformanceService.uploadFileFormat1(file, fromMonth, fromYear, pol, pod);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objCompetitorPerformanceResultBean.setSuccess(true);
						objCompetitorPerformanceResultBean.setMessage(msg);
					} else {
						objCompetitorPerformanceResultBean.setSuccess(false);
						objCompetitorPerformanceResultBean.setMessage(msg);
					}

				} else {
					objCompetitorPerformanceResultBean.setSuccess(false);
					objCompetitorPerformanceResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objCompetitorPerformanceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompetitorPerformanceResultBean;
	}

	@RequestMapping(value = "/uploadFileFormat2", method = RequestMethod.POST)
	public @ResponseBody CompetitorPerformanceResultBean uploadFileFormat2(MultipartFile file, String fromMonth, String fromYear, String pol,
			String pod) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		String msg = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {

					msg = competitorPerformanceService.uploadFileFormat2(file, fromMonth, fromYear, pol, pod);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objCompetitorPerformanceResultBean.setSuccess(true);
						objCompetitorPerformanceResultBean.setMessage(msg);
					} else {
						objCompetitorPerformanceResultBean.setSuccess(false);
						objCompetitorPerformanceResultBean.setMessage(msg);
					}

				} else {
					objCompetitorPerformanceResultBean.setSuccess(false);
					objCompetitorPerformanceResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objCompetitorPerformanceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompetitorPerformanceResultBean;
	}

	@RequestMapping(value = "/uploadFileFormat3", method = RequestMethod.POST)
	public @ResponseBody CompetitorPerformanceResultBean uploadFileFormat3(MultipartFile file, String fromMonth, String fromYear, String pol,
			String pod) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		String msg = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {

					msg = competitorPerformanceService.uploadFileFormat3(file, fromMonth, fromYear, pol, pod);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objCompetitorPerformanceResultBean.setSuccess(true);
						objCompetitorPerformanceResultBean.setMessage(msg);
					} else {
						objCompetitorPerformanceResultBean.setSuccess(false);
						objCompetitorPerformanceResultBean.setMessage(msg);
					}

				} else {
					objCompetitorPerformanceResultBean.setSuccess(false);
					objCompetitorPerformanceResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objCompetitorPerformanceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompetitorPerformanceResultBean;
	}

	@RequestMapping(value = "/uploadFileFormat4", method = RequestMethod.POST)
	public @ResponseBody CompetitorPerformanceResultBean uploadFileFormat4(MultipartFile file, String fromMonth, String fromYear, String pol,
			String pod) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		String msg = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {

					msg = competitorPerformanceService.uploadFileFormat4(file, fromMonth, fromYear, pol, pod);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objCompetitorPerformanceResultBean.setSuccess(true);
						objCompetitorPerformanceResultBean.setMessage(msg);
					} else {
						objCompetitorPerformanceResultBean.setSuccess(false);
						objCompetitorPerformanceResultBean.setMessage(msg);
					}

				} else {
					objCompetitorPerformanceResultBean.setSuccess(false);
					objCompetitorPerformanceResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objCompetitorPerformanceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompetitorPerformanceResultBean;
	}
	
	@RequestMapping(value = "/uploadFileFormat5", method = RequestMethod.POST)
	public @ResponseBody CompetitorPerformanceResultBean uploadFileFormat5(MultipartFile file,  String fromYear, String pol,
			String pod) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		String msg = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {

					msg = competitorPerformanceService.uploadFileFormat5(file,   fromYear, pol, pod);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objCompetitorPerformanceResultBean.setSuccess(true);
						objCompetitorPerformanceResultBean.setMessage(msg);
					} else {
						objCompetitorPerformanceResultBean.setSuccess(false);
						objCompetitorPerformanceResultBean.setMessage(msg);
					}

				} else {
					objCompetitorPerformanceResultBean.setSuccess(false);
					objCompetitorPerformanceResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objCompetitorPerformanceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompetitorPerformanceResultBean;
	}
	
	@RequestMapping(value = "/uploadFileFormat6", method = RequestMethod.POST)
	public @ResponseBody CompetitorPerformanceResultBean uploadFileFormat6(MultipartFile file, String fromMonth, String fromYear, String pol,
			String pod) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		String msg = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {

					msg = competitorPerformanceService.uploadFileFormat6(file, fromMonth, fromYear, pol, pod);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objCompetitorPerformanceResultBean.setSuccess(true);
						objCompetitorPerformanceResultBean.setMessage(msg);
					} else {
						objCompetitorPerformanceResultBean.setSuccess(false);
						objCompetitorPerformanceResultBean.setMessage(msg);
					}

				} else {
					objCompetitorPerformanceResultBean.setSuccess(false);
					objCompetitorPerformanceResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objCompetitorPerformanceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompetitorPerformanceResultBean;
	}
	
	@RequestMapping(value = "/cmnRptUpload", method = RequestMethod.POST)
	public @ResponseBody CompetitorPerformanceResultBean cmnRptUpload(MultipartFile file, String fromMonth, String fromYear, String pol,
			String pod) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		String msg = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {

					msg = competitorPerformanceService.cmnRptUpload(file, fromMonth, fromYear, pol, pod);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objCompetitorPerformanceResultBean.setSuccess(true);
						objCompetitorPerformanceResultBean.setMessage(msg);
					} else {
						objCompetitorPerformanceResultBean.setSuccess(false);
						objCompetitorPerformanceResultBean.setMessage(msg);
					}

				} else {
					objCompetitorPerformanceResultBean.setSuccess(false);
					objCompetitorPerformanceResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objCompetitorPerformanceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompetitorPerformanceResultBean;
	}
	
	@RequestMapping(value = "/milahaService", method = RequestMethod.POST)
	public @ResponseBody CompetitorPerformanceResultBean milahaService(MultipartFile file, String fromMonth, String fromYear, String pol,
			String pod) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		String msg = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {

					msg = competitorPerformanceService.milahaService(file, fromMonth, fromYear, pol, pod);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objCompetitorPerformanceResultBean.setSuccess(true);
						objCompetitorPerformanceResultBean.setMessage(msg);
					} else {
						objCompetitorPerformanceResultBean.setSuccess(false);
						objCompetitorPerformanceResultBean.setMessage(msg);
					}

				} else {
					objCompetitorPerformanceResultBean.setSuccess(false);
					objCompetitorPerformanceResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objCompetitorPerformanceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompetitorPerformanceResultBean;
	}
	
	
	@RequestMapping(value = "/galexServiceUpload", method = RequestMethod.POST)
	public @ResponseBody CompetitorPerformanceResultBean galexServiceUpload(MultipartFile file, String fromMonth, String fromYear, String pol,
			String pod) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		String msg = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {

					msg = competitorPerformanceService.galexServiceUpload(file, fromMonth, fromYear, pol, pod);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objCompetitorPerformanceResultBean.setSuccess(true);
						objCompetitorPerformanceResultBean.setMessage(msg);
					} else {
						objCompetitorPerformanceResultBean.setSuccess(false);
						objCompetitorPerformanceResultBean.setMessage(msg);
					}

				} else {
					objCompetitorPerformanceResultBean.setSuccess(false);
					objCompetitorPerformanceResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objCompetitorPerformanceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompetitorPerformanceResultBean;
	}
	
	@RequestMapping(value = "/kat", method = RequestMethod.POST)
	public @ResponseBody CompetitorPerformanceResultBean katUpload(MultipartFile file, String fromMonth, String fromYear, String pol,
			String pod) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		String msg = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {

					msg = competitorPerformanceService.kctUpload(file, fromMonth, fromYear, pol, pod);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objCompetitorPerformanceResultBean.setSuccess(true);
						objCompetitorPerformanceResultBean.setMessage(msg);
					} else {
						objCompetitorPerformanceResultBean.setSuccess(false);
						objCompetitorPerformanceResultBean.setMessage(msg);
					}

				} else {
					objCompetitorPerformanceResultBean.setSuccess(false);
					objCompetitorPerformanceResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objCompetitorPerformanceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompetitorPerformanceResultBean;
	}
	
	@RequestMapping(value = "/kpct", method = RequestMethod.POST)
	public @ResponseBody CompetitorPerformanceResultBean kpctUpload(MultipartFile file, String fromMonth, String fromYear, String pol,
			String pod) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		String msg = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {

					msg = competitorPerformanceService.kpctUpload(file, fromMonth, fromYear, pol, pod);
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						objCompetitorPerformanceResultBean.setSuccess(true);
						objCompetitorPerformanceResultBean.setMessage(msg);
					} else {
						objCompetitorPerformanceResultBean.setSuccess(false);
						objCompetitorPerformanceResultBean.setMessage(msg);
					}

				} else {
					objCompetitorPerformanceResultBean.setSuccess(false);
					objCompetitorPerformanceResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objCompetitorPerformanceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompetitorPerformanceResultBean;
	}

	@RequestMapping("/generateCompetitorReport")
	public @ResponseBody CompetitorPerformanceResultBean generateCompetitorReport(@RequestBody CompetitorPerformanceBean objCompetitorPerformanceBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		try {
			competitorPerformanceService.generateCompetitorReport(objCompetitorPerformanceBean, ConfigurationProps.exportFilesPath);
			objCompetitorPerformanceResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCompetitorPerformanceResultBean;

	}

	@RequestMapping("/generateCompReportFLS")
	public @ResponseBody CompetitorPerformanceResultBean generateCompReportFLS(@RequestBody CompetitorPerformanceBean objCompetitorPerformanceBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		try {

			competitorPerformanceService.generateCompReportFLS(objCompetitorPerformanceBean, ConfigurationProps.exportFilesPath);
			objCompetitorPerformanceResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCompetitorPerformanceResultBean;

	}
	
	@RequestMapping("/generateCompReport")
	public @ResponseBody CompetitorPerformanceResultBean generateCompReport(@RequestBody CompetitorPerformanceBean objCompetitorPerformanceBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		CompetitorPerformanceResultBean objCompetitorPerformanceResultBean = new CompetitorPerformanceResultBean();
		try {

			competitorPerformanceService.generateCompReport(objCompetitorPerformanceBean, ConfigurationProps.exportFilesPath);
			objCompetitorPerformanceResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCompetitorPerformanceResultBean;

	}

}
