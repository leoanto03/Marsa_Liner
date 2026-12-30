package com.feedertech.operations.opsreports.GFSVesselCargoIncidentSummary;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@RestController
@RequestMapping(value = "app/gfsVesCargoInciSummary")
public class GFSVesselCargoIncidentSummaryController {

	@Autowired
    private GFSVesselCargoIncidentSummaryService gFSVesselCargoIncidentSummaryService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
    @RequestMapping("/customerList")
    public @ResponseBody List<String> getCustomerList() {
    	List<String> custList = new ArrayList<>();
        try {
        	custList = gFSVesselCargoIncidentSummaryService.getCustomerList();
        } catch (Exception e) {
            e.printStackTrace();
        }
		return custList;
    }
    
	@RequestMapping("/list")
	public @ResponseBody GFSVesselCargoIncidentSummaryResultBean getSummaryList(@RequestParam("limit") int limit,@RequestParam("offset") int offset)  {
	    GFSVesselCargoIncidentSummaryResultBean resultBean = new GFSVesselCargoIncidentSummaryResultBean();
	    try {
	        resultBean.setDataList(gFSVesselCargoIncidentSummaryService.getList(limit, offset));
	        resultBean.setSuccess(true);
	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setSuccess(false);
	    } finally {
			try {
				auditLogDao.auditLogForInsertList(new Object(), "F3845", "", "List");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	    return resultBean;
	}
 
	@RequestMapping("/save")
	public @ResponseBody GFSVesselCargoIncidentSummaryResultBean save(@RequestBody GFSVesselCargoIncidentSummaryBean bean) {
	    GFSVesselCargoIncidentSummaryResultBean result = new GFSVesselCargoIncidentSummaryResultBean();
	    try {
	    	result = gFSVesselCargoIncidentSummaryService.save(bean);
	    } catch (Exception e) {
	        e.printStackTrace();
	        result.setSuccess(false);
	        result.setMessage("Error saving cargo incident.");
	    }
	    return result;
	}
	
	@RequestMapping("/editSummary")
    public @ResponseBody GFSVesselCargoIncidentSummaryResultBean getBySlNo(@RequestParam("slno") int slno) {
        GFSVesselCargoIncidentSummaryResultBean result = new GFSVesselCargoIncidentSummaryResultBean();
        try {
            GFSVesselCargoIncidentSummaryBean bean = gFSVesselCargoIncidentSummaryService.getBySlNo(slno);
            if (bean != null) {
                result.setGfsVesCarInc(bean);
                result.setSuccess(true);
            } else {
                result.setSuccess(false);
                result.setMessage("No record found for slno: " + slno);
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.setSuccess(false);
            result.setMessage("Error retrieving cargo incident by slno.");
        }
        return result;
    }
	
    @RequestMapping("/update")
    public @ResponseBody GFSVesselCargoIncidentSummaryResultBean update(@RequestBody GFSVesselCargoIncidentSummaryBean bean) {
        GFSVesselCargoIncidentSummaryResultBean result = new GFSVesselCargoIncidentSummaryResultBean();
        try {
            boolean isUpdated = gFSVesselCargoIncidentSummaryService.update(bean);
            result.setSuccess(isUpdated);
        } catch (Exception e) {
            e.printStackTrace();
            result.setSuccess(false);
            result.setMessage("Error updating cargo incident.");
        }
        return result;
    }

    @RequestMapping("/delete")
    public @ResponseBody GFSVesselCargoIncidentSummaryResultBean delete(@RequestParam("slno") int slno) {
        GFSVesselCargoIncidentSummaryResultBean result = new GFSVesselCargoIncidentSummaryResultBean();
        try {
            boolean isDeleted = gFSVesselCargoIncidentSummaryService.delete(slno);
            result.setSuccess(isDeleted);
        } catch (Exception e) {
            e.printStackTrace();
            result.setSuccess(false);
            result.setMessage("Error deleting cargo incident.");
        }
        return result;
    }
    
    @RequestMapping(value = "/exportExcel")
	public @ResponseBody GFSVesselCargoIncidentSummaryResultBean exportToExcel(@RequestBody GFSVesselCargoIncidentSummaryFilterBean filter) {
    	GFSVesselCargoIncidentSummaryResultBean rBean = new GFSVesselCargoIncidentSummaryResultBean();
	    try {
	    	rBean = gFSVesselCargoIncidentSummaryService.excelExport(filter, ConfigurationProps.exportFilesPath, "Gfs_Vessel_Cargo_Incident_Summay");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return rBean;
	}
    
    @RequestMapping("/uploadfile")
	public @ResponseBody GFSVesselCargoIncidentSummaryResultBean uploadFile(MultipartFile file) throws CustomException {
    	GFSVesselCargoIncidentSummaryResultBean rBean = new GFSVesselCargoIncidentSummaryResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = gFSVesselCargoIncidentSummaryService.uploadFile(file);

					if (message.contains("uploaded successfully!")) {
						rBean.setSuccess(true);
					} else {
						rBean.setSuccess(false);
					}

					rBean.setMessage(message);
				} else {
					rBean.setSuccess(false);
					message = "Not a valid file format";
					rBean.setMessage(message);
				}

			} else {
				rBean.setMessage("Not a valid file Content");
				rBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			rBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
		}
		return rBean;
	}
    
    @RequestMapping("/saveuploadfile")
	public @ResponseBody GFSVesselCargoIncidentSummaryResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("slno") int slno, HttpServletRequest request) throws CustomException {
    	GFSVesselCargoIncidentSummaryResultBean rBean= new GFSVesselCargoIncidentSummaryResultBean();
		String claim_id = "";
		String filepath = "";
		try {
			
			filepath = ConfigurationProps.cargoIncFilesPath + slno;

			// replace special characters if any present....
			String fileName = FileNameUtil.sanitize(file.getOriginalFilename());
			String cleanedFileName = fileName.replaceAll("[^a-zA-Z0-9.\\-_]", "");

			String path = filepath + "/" + cleanedFileName;

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			gFSVesselCargoIncidentSummaryService.insertFiles(slno, cleanedFileName,filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
    
}
