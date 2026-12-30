package com.feedertech.operations.voyage.miscellaneousApprove;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/miscellaneousApprove")
public class MiscellaneousApproveController {

	@Autowired
	private MiscellaneousApproveService miscellaneousApproveService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody MiscellaneousApproveResultBean getMiscellaneousApproveList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		MiscellaneousApproveResultBean objMiscellaneousApproveResultBean = new MiscellaneousApproveResultBean();
		if (offset < 5000) {
			try {
				objMiscellaneousApproveResultBean.setlMiscellaneousApproveBean(miscellaneousApproveService.getMiscellaneousApproveList(limit, offset));
				objMiscellaneousApproveResultBean.setSuccess(true);
			} catch (Exception e) {
				throw new CustomException();
			}
		}
		return objMiscellaneousApproveResultBean;
	}

	@RequestMapping("/getVesselList")
	public @ResponseBody MiscellaneousApproveResultBean getVesselList() throws CustomException {
		MiscellaneousApproveResultBean objBean = null;
		try {
			objBean = miscellaneousApproveService.getVesselList();
		} catch (Exception e) {
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping("/getVoyageList")
	public @ResponseBody MiscellaneousApproveResultBean getVoyageList(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		MiscellaneousApproveResultBean miscellaneousApproveResultBean = new MiscellaneousApproveResultBean();
		try {
			miscellaneousApproveResultBean.setGetVoyageList(miscellaneousApproveService.getVoyageList(vesselCode));
			miscellaneousApproveResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return miscellaneousApproveResultBean;
	}

	@RequestMapping("/getPortList")
	public @ResponseBody MiscellaneousApproveResultBean getPortList(@RequestParam("voyageCode") String voyageCode) throws CustomException {
		MiscellaneousApproveResultBean miscellaneousApproveResultBean = new MiscellaneousApproveResultBean();
		try {
			miscellaneousApproveResultBean.setGetPortList(miscellaneousApproveService.getPortList(voyageCode));
			miscellaneousApproveResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();

		}
		return miscellaneousApproveResultBean;
	}

	@RequestMapping("/saveMiscApprove")
	public @ResponseBody MiscellaneousApproveResultBean saveMiscApprove(@RequestBody MiscellaneousApproveBean objMiscellaneousApproveBean, HttpServletRequest request) throws CustomException {
		MiscellaneousApproveResultBean resultBean = new MiscellaneousApproveResultBean();
		try {
			resultBean = miscellaneousApproveService.saveMiscApprove(objMiscellaneousApproveBean, request);
		} catch (Exception e) {
			throw new CustomException();
		}
		return resultBean;
	}

	@RequestMapping("/approveFirstLevel")
	public @ResponseBody MiscellaneousApproveResultBean approveFirstLevel(@RequestBody MiscellaneousApproveBean bean, HttpServletRequest request) throws CustomException {
		MiscellaneousApproveResultBean objBean = new MiscellaneousApproveResultBean();
		try {
			objBean = miscellaneousApproveService.approveFirstLevel(bean, request);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping("/approveSecondLevel")
	public @ResponseBody MiscellaneousApproveResultBean approveSecondLevel(@RequestBody MiscellaneousApproveBean bean) throws CustomException {
		MiscellaneousApproveResultBean objBean = new MiscellaneousApproveResultBean();
		try {
			objBean = miscellaneousApproveService.approveSecondLevel(bean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objBean;
	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody MiscellaneousApproveResultBean saveuploadfile(@RequestParam("file") MultipartFile file, @RequestParam("quotation") String quotation,
			HttpServletRequest request) throws CustomException {
		MiscellaneousApproveResultBean objMiscellaneousApproveResultBean = new MiscellaneousApproveResultBean();
		String filepath = "";
		try {
			filepath = ConfigurationProps.miscApproveFilesPath + "/" + quotation;
			String path = filepath + "/" + FileNameUtil.sanitize(file.getOriginalFilename());
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();
			File convFile = new File(path);
			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			miscellaneousApproveService.insertFiles(quotation, FileNameUtil.sanitize(file.getOriginalFilename()), filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objMiscellaneousApproveResultBean;
	}
	
	@RequestMapping("/getMiscView")
	public @ResponseBody MiscellaneousApproveBean getMiscView(@RequestParam("miscNo") String miscNo) throws CustomException {
		MiscellaneousApproveBean miscellaneousApproveBean = new MiscellaneousApproveBean();
		try {
			miscellaneousApproveBean = miscellaneousApproveService.getMiscView(miscNo);
		} catch (Exception e) {
			throw new CustomException();
		}
		return miscellaneousApproveBean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody MiscellaneousApproveBean deleteMiscEntry(@RequestBody String miscNo) throws Exception {
		MiscellaneousApproveBean newbean = new MiscellaneousApproveBean();
		newbean = miscellaneousApproveService.deleteMiscEntry(miscNo);
		return newbean;
	}
	
	@RequestMapping("/rejectFirstLevel")
	public @ResponseBody MiscellaneousApproveResultBean rejectFirstLevel(@RequestBody MiscellaneousApproveBean bean, HttpServletRequest request) throws CustomException {
		MiscellaneousApproveResultBean objBean = new MiscellaneousApproveResultBean();
		try {
			objBean = miscellaneousApproveService.rejectFirstLevel(bean, request);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objBean;
	}
	
	@RequestMapping("/rejectSecondLevel")
	public @ResponseBody MiscellaneousApproveResultBean rejectSecondLevel(@RequestBody MiscellaneousApproveBean bean, HttpServletRequest request) throws CustomException {
		MiscellaneousApproveResultBean objBean = new MiscellaneousApproveResultBean();
		try {
			objBean = miscellaneousApproveService.rejectSecondLevel(bean, request);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objBean;
	}
	
	@RequestMapping("/getAllocatedInfo")
	public @ResponseBody List<MiscellaneousApproveBean> getAllocatedInfo(@RequestBody MiscellaneousApproveBean miscellaneousApproveBean) throws CustomException {
		List<MiscellaneousApproveBean> chargesList = new ArrayList<>();
		try {
			chargesList = miscellaneousApproveService.getAllocatedInfo(miscellaneousApproveBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return chargesList;
	}

}
