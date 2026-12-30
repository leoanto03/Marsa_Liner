package com.feedertech.master.digitalLibrary;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.FileUploadUtillity;

@Controller
@RequestMapping("hrms/master/digitalLibrary")
public class DigitalLibraryController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DigitalLibraryController.class);

	@Value("${file.upload.absolutePath}")
	private String getFilePropertyUrl;

	@Value("${file.upload.serverPath}")
	private String getFileServerPath;

	@Autowired
	private DigitalLibraryService digitalLibraryService;

	@RequestMapping("/getMenuList")
	public @ResponseBody
	DigitalLibraryResultBean menuList() throws CustomException {
		DigitalLibraryResultBean objDigitalLibraryResultBean = new DigitalLibraryResultBean();
		try {
			objDigitalLibraryResultBean.setMenuList(digitalLibraryService.menuList());
			objDigitalLibraryResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objDigitalLibraryResultBean;
	}

	@RequestMapping("/getSubMenuList")
	public @ResponseBody
	DigitalLibraryResultBean subMenuList(@RequestParam("accId") String menuId) throws CustomException {
		DigitalLibraryResultBean objDigitalLibraryResultBean = new DigitalLibraryResultBean();
		try {
			objDigitalLibraryResultBean.setSubMenuList(digitalLibraryService.subMenuList(menuId));
			objDigitalLibraryResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objDigitalLibraryResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody
	boolean saveMenu(@RequestBody DigitalLibraryBean bean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = digitalLibraryService.saveMenu(bean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/saveSubFolder")
	public @ResponseBody
	boolean saveSubFolder(@RequestBody DigitalLibraryBean bean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = digitalLibraryService.saveSubFolder(bean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/update")
	public @ResponseBody
	boolean update(@RequestBody DigitalLibraryBean bean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = digitalLibraryService.update(bean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/deleteFolder")
	public @ResponseBody
	boolean deleteFolder(@RequestParam("folderId") int folderId) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = digitalLibraryService.deleteFolder(folderId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getFilesAvail")
	public @ResponseBody
	DigitalLibraryResultBean getFilesAvail(@RequestParam("menuId") String menuId) throws CustomException {
		DigitalLibraryResultBean objDigitalLibraryResultBean = new DigitalLibraryResultBean();
		try {
			objDigitalLibraryResultBean.setFileList(digitalLibraryService.getFilesAvail(menuId));
			objDigitalLibraryResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objDigitalLibraryResultBean;
	}

	@RequestMapping("/pasteFiles")
	public @ResponseBody
	DigitalLibraryResultBean pasteFile(@RequestParam("menuId") int menuId, @RequestParam("fileName") String fileName) throws CustomException {
		DigitalLibraryResultBean objDigitalLibraryResultBean = new DigitalLibraryResultBean();
		try {
			objDigitalLibraryResultBean.setSuccess(digitalLibraryService.pasteFile(menuId, fileName));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objDigitalLibraryResultBean;
	}

	@RequestMapping(value = "/dlFileUpload")
	public @ResponseBody
	boolean dlFileUpload(@RequestParam MultipartFile file, @RequestParam int menuId) {
		DigitalLibraryBean objDigitalLibraryBean = new DigitalLibraryBean();
		boolean isUploaded = false;
		if (!file.isEmpty()) {
			try {

				String filePath = "";
				filePath = FileUploadUtillity.uploadFileHandler(file, getFilePropertyUrl, getFileServerPath);
				System.out.println(filePath);
				String[] fileArr = filePath.split("/");
				String fileName = fileArr[fileArr.length - 1];

				objDigitalLibraryBean.setFileName(fileName);
				objDigitalLibraryBean.setMenuId(menuId);
				objDigitalLibraryBean.setFilePath(filePath);
				isUploaded = digitalLibraryService.uploadFile(objDigitalLibraryBean);

			} catch (Exception e) {
				e.printStackTrace();
			}
		} else {
		}
		return isUploaded;
	}
}
