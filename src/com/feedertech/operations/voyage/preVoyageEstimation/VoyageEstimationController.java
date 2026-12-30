package com.feedertech.operations.voyage.preVoyageEstimation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping("/voyage/voyageEstimation")
public class VoyageEstimationController {

	@Autowired
	AuditLogDAO auditLogDao;
	@Autowired
    private VoyageEstimationService voyageEstimationService;
	
	
	
	@RequestMapping(value = "/list", method = RequestMethod.GET)
	public @ResponseBody VoyageEstimationResultBean getList() throws CustomException {

		VoyageEstimationResultBean resultBean = new VoyageEstimationResultBean();

	    try {
	        resultBean = voyageEstimationService.getList(new VoyageEstimationResultBean());
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return resultBean;
	}
	
	
	@RequestMapping(value = "/save", method = RequestMethod.POST)
    public VoyageEstimationResultBean saveEstimation(@RequestBody VoyageEstimationResultBean resultBean) {
		VoyageEstimationResultBean finalResponse = new VoyageEstimationResultBean();
        try {
        	boolean isSaved = false;
        	String vesselCode = resultBean.getHeader().getVesselCode();
            String voyageNo   = resultBean.getHeader().getVoyageNo();
            // Validation: Ensure vessel and voyage aren't empty
            if (vesselCode == null || voyageNo == null) {
                finalResponse.setSuccess(false);
                finalResponse.setMessage("Vessel Code and Voyage Number are required.");
                return finalResponse;
            }
            
    		Boolean isExists = voyageEstimationService.isExist(vesselCode, voyageNo);

    		
    		if (isExists) {
    		    finalResponse.setSuccess(false);
    		    finalResponse.setMessage("This Vessel & Voyage already exists.");
    		    return finalResponse;
    		}

            isSaved = voyageEstimationService.saveVoyEstimation(resultBean);
    
            finalResponse.setSuccess(isSaved);
            finalResponse.setMessage(isSaved ? "Saved Successfully" : "Failed to Save Data");
            
        } catch (Exception e) {
            e.printStackTrace();
            finalResponse.setSuccess(false);
            finalResponse.setMessage("Server Error: " + e.getMessage());
        }
        return finalResponse;
    }
	
	@RequestMapping(value = "/edit")
	public @ResponseBody VoyageEstimationResultBean getEditData(@RequestParam("id") String voyageEstId) {
	    VoyageEstimationResultBean resultBean = new VoyageEstimationResultBean();
	    try {

	    	resultBean = voyageEstimationService.getEditData(voyageEstId);
	    } catch (Exception e) {
	        resultBean.setSuccess(false);
	        resultBean.setMessage("Error fetching estimation: " + e.getMessage());
	    }
	    return resultBean;
	}
	
	@RequestMapping(value = "/delete")
	public @ResponseBody VoyageEstimationResultBean getDeleteData(@RequestParam("id") String voyageEstId) {
	    VoyageEstimationResultBean resultBean = new VoyageEstimationResultBean();
	    try {

	    	resultBean = voyageEstimationService.getDeleteData(voyageEstId);
	    } catch (Exception e) {
	        resultBean.setSuccess(false);
	        resultBean.setMessage("Error fetching estimation: " + e.getMessage());
	    }
	    return resultBean;
	}

	/* Copies the saved forecast into the next version of its voyage - "MRVI-2603 (n)". */
	@RequestMapping(value = "/duplicate", method = RequestMethod.POST)
	public @ResponseBody VoyageEstimationResultBean duplicateVoyEstimation(@RequestParam("id") String voyageEstId) {
	    VoyageEstimationResultBean resultBean = new VoyageEstimationResultBean();
	    try {
	        VoyageEstimationHeaderBean copy = voyageEstimationService.duplicateVoyEstimation(voyageEstId);
	        resultBean.setHeader(copy);
	        resultBean.setSuccess(true);
	        resultBean.setMessage("Version (" + copy.getVersionNo() + ") created.");
	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setSuccess(false);
	        resultBean.setMessage(e.getMessage());
	    }
	    return resultBean;
	}

	/* Bunker tab: Voyage Costing's bunker consumption rows (stage, date, received, ROB) and leg distances. */
	@RequestMapping(value = "/rvcBunker", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> getRvcBunker(@RequestParam("voyage") String voyage) {
	    Map<String, Object> result = new HashMap<>();
	    try {
	        result = voyageEstimationService.getRvcBunker(voyage);
	    } catch (Exception e) {
	        e.printStackTrace();
	        result.put("success", false);
	        result.put("message", e.getMessage());
	    }
	    return result;
	}

	/* Management Review Status / Remarks typed on the list page - body {id, mgmtReviewStatus, mgmtRemarks}. */
	@RequestMapping(value = "/mgmtReview", method = RequestMethod.POST)
	public @ResponseBody VoyageEstimationResultBean saveMgmtReview(@RequestBody VoyageEstimationHeaderBean review) {
	    VoyageEstimationResultBean resultBean = new VoyageEstimationResultBean();
	    try {
	        voyageEstimationService.saveMgmtReview(review.getVoyageEstId(),
	                review.getMgmtReviewStatus(), review.getMgmtRemarks());
	        resultBean.setSuccess(true);
	        resultBean.setMessage("Review saved.");
	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setSuccess(false);
	        resultBean.setMessage(e.getMessage());
	    }
	    return resultBean;
	}

	/* The filtered list in the sheet layout - body = estimate ids in screen order; message = file name under filePath/. */
	@RequestMapping(value = "/exportList", method = RequestMethod.POST)
	public @ResponseBody VoyageEstimationResultBean exportList(@RequestBody List<String> estimateIds) {
	    VoyageEstimationResultBean resultBean = new VoyageEstimationResultBean();
	    try {
	        resultBean.setMessage(voyageEstimationService.exportList(estimateIds));
	        resultBean.setSuccess(true);
	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setSuccess(false);
	        resultBean.setMessage("Export failed: " + e.getMessage());
	    }
	    return resultBean;
	}

	/* Marks this version as the voyage's Final - Performance Tracker / Agent Forecast read it. */
	@RequestMapping(value = "/finalize", method = RequestMethod.POST)
	public @ResponseBody VoyageEstimationResultBean finalizeVoyEstimation(@RequestParam("id") String voyageEstId) {
	    VoyageEstimationResultBean resultBean = new VoyageEstimationResultBean();
	    try {
	        voyageEstimationService.finalizeVoyEstimation(voyageEstId);
	        resultBean.setSuccess(true);
	        resultBean.setMessage("Marked as Final.");
	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setSuccess(false);
	        resultBean.setMessage(e.getMessage());
	    }
	    return resultBean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody VoyageEstimationResultBean updateVoyEstimation(@RequestBody VoyageEstimationResultBean resultBean) {
	    VoyageEstimationResultBean responseBean = new VoyageEstimationResultBean();
	    try {
	        // The service logic handles the Transactional delete-then-insert sync
	        Boolean isUpdated = voyageEstimationService.updateVoyEstimation(resultBean);
	        responseBean.setSuccess(isUpdated);
	    } catch (Exception e) {
	        responseBean.setSuccess(false);
	        responseBean.setMessage("Update failed: " + e.getMessage());
	    }
	    return responseBean;
	}
	
	/*
	 * Sailed figures for the vessel / voyage on screen - loading and BL-wise invoiced
	 * revenue per POL/POD, plus the actual berthing & sailing of every port call.
	 * The rotation is passed in so each pair can be resolved to a matrix column here.
	 */
	@RequestMapping(value = "/actuals", method = RequestMethod.GET)
	public @ResponseBody VoyageEstimationResultBean getActuals(
			@RequestParam("vesselCode") String vesselCode,
			@RequestParam("voyageNo") String voyageNo,
			@RequestParam(value = "poc", required = false) String poc) {

		VoyageEstimationResultBean resultBean = new VoyageEstimationResultBean();
		try {
			resultBean = voyageEstimationService.getActuals(vesselCode, voyageNo, poc);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage("Error fetching voyage actuals: " + e.getMessage());
		}
		return resultBean;
	}

	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	@ResponseBody
	public boolean exportExcel(@RequestBody VoyageEstimationResultBean payload, HttpServletRequest request) throws Exception {
	    boolean result = false;
	    try {
	        // Gets the absolute path on the server where the file will be temporarily saved
	        String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
	        String imagePath = request.getServletContext().getRealPath("/MARSALINER/img"); 

	        // Call your service layer
	        voyageEstimationService.excelExport(payload, filePath, imagePath);
	        
	        result = true;
	    } catch (Exception e) {
	        e.printStackTrace(); // Replace with your LOGGER
	        // throw new CustomException(); 
	    }
	    return result;
	}
	
	
	
}



