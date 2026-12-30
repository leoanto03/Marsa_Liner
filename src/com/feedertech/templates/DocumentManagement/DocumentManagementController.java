package com.feedertech.templates.DocumentManagement;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@RestController
@RequestMapping(value = "app/DocumentManagement")
public class DocumentManagementController {
	@Autowired
	private DocumentManagementService documentManagementService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/addNewFolder")
	public DocumentManagementResultBean addNewFolder(@RequestParam("folderName") String folderName,@RequestParam("parentCode") Integer parentCode,@RequestParam("path") List<String> path,@RequestParam("deptCode") String deptCode) {
		DocumentManagementResultBean objResultBean = new DocumentManagementResultBean();
		try{
			objResultBean = documentManagementService.addNewFolder(folderName,parentCode,path,deptCode);
		}
		catch(Exception e){
			e.printStackTrace();
		}

		return objResultBean;
	}
	
	@RequestMapping("/addProtectedNewFolder")
	public DocumentManagementResultBean addNewFolder(@RequestParam("protectedFolderName") String protectedFolderName,@RequestParam("protectedPassword") String protectedPassword,@RequestParam("parentCode") Integer parentCode,@RequestParam("path") List<String> path) {
		DocumentManagementResultBean objResultBean = new DocumentManagementResultBean();
		try{
			objResultBean = documentManagementService.addNewFolder(protectedFolderName,protectedPassword,parentCode,path);
		}
		catch(Exception e){
			e.printStackTrace();
		}

		return objResultBean;
	}
	
	@RequestMapping(value = "/getUserDeptHead")
	public DocumentManagementResultBean getUserDeptHead(@RequestParam("userId") String userId) {
		DocumentManagementResultBean objResultBean = new DocumentManagementResultBean();
		try {
			objResultBean = documentManagementService.getUserDeptHead(userId);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}
	
	@RequestMapping("/hasRightsToOpen")
	public DocumentManagementResultBean hasRightsToOpenFolder(@RequestParam("fileId") Integer fileId) {
		DocumentManagementResultBean objResultBean = new DocumentManagementResultBean();
		try{
			objResultBean = documentManagementService.hasRightsToOpenFolder(fileId);
		}
		catch(Exception e){
			e.printStackTrace();
		}

		return objResultBean;
	}
	
	@RequestMapping("/changeAccessModification")
	public DocumentManagementResultBean changeAccessModification(@RequestParam("fileId") Integer fileId,@RequestParam("department") String department) {
		DocumentManagementResultBean objResultBean = new DocumentManagementResultBean();
		try{
			objResultBean = documentManagementService.changeAccessModification(fileId,department);
		}
		catch(Exception e){
			e.printStackTrace();
		}

		return objResultBean;
	}
	
	@RequestMapping("/changeAccessModificationUserwise")
	public DocumentManagementResultBean changeAccessModificationUserwise(@RequestParam("fileId") Integer fileId,@RequestParam("user") String userId, @RequestParam("editAccess") boolean editAccess, @RequestParam("viewAccess") boolean viewAccess) {
		DocumentManagementResultBean objResultBean = new DocumentManagementResultBean();
		try{
			objResultBean = documentManagementService.changeAccessModificationUserwise(fileId,userId,editAccess,viewAccess);
		}
		catch(Exception e){
			e.printStackTrace();
		}

		return objResultBean;
	}
	
	@RequestMapping(value = "/getFileList", method = RequestMethod.GET)
	public DocumentManagementResultBean getFileList(@RequestParam("parentCode") Integer parentCode) {
		DocumentManagementResultBean objResultBean = new DocumentManagementResultBean();
		try {
			objResultBean = documentManagementService.getFileList(parentCode);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3826", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objResultBean;

	}
	
	
	@RequestMapping("/renameFile")
	public DocumentManagementResultBean renameFile(@RequestParam("folderName") String folderName,@RequestParam("oldName") String oldName,@RequestParam("fileId") Integer fileId,@RequestParam("parentCode") Integer parentCode,@RequestParam("path") List<String> folderPath) {
		DocumentManagementResultBean objResultBean = new DocumentManagementResultBean();
		try{
			objResultBean = documentManagementService.renameFile(folderName,oldName,fileId,parentCode,folderPath);
		}
		catch(Exception e){
			e.printStackTrace();
		}

		return objResultBean;
	}
	
	@RequestMapping("/deleteFile")
	public DocumentManagementResultBean deleteFile(@RequestParam("fileId") Integer fileId,@RequestParam("parent") boolean parent, @RequestParam("name") String name, @RequestParam("path") List<String> filePath) {
		DocumentManagementResultBean objResultBean = new DocumentManagementResultBean();
		try{
			objResultBean = documentManagementService.deleteFile(fileId,parent, name, filePath);
		}
		catch(Exception e){
			e.printStackTrace();
		}

		return objResultBean;
	}
	
	@RequestMapping("/saveresetpassword")
	public DocumentManagementResultBean resetPassword(@RequestParam("password") String password,@RequestParam("fileId") Integer fileId,@RequestParam("parentid") String parentId) {
		DocumentManagementResultBean objResultBean = new DocumentManagementResultBean();
		try{
			objResultBean = documentManagementService.resetPassword(password,fileId,parentId);
		}
		catch(Exception e){
			e.printStackTrace();
		}

		return objResultBean;
	}
	
	@RequestMapping(value = "/uploadFiles", method = RequestMethod.POST)
	public DocumentManagementResultBean getFileList(@RequestBody DocumentManagementBean bean) {
		DocumentManagementResultBean objResultBean = new DocumentManagementResultBean();
		try {
			objResultBean = documentManagementService.uploadFiles(bean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}
	
	@RequestMapping(value = "/getFolderTheme", method = RequestMethod.GET)
	public DocumentManagementResultBean getFolderTheme() {
		DocumentManagementResultBean objResultBean = new DocumentManagementResultBean();
		try {
			objResultBean = documentManagementService.getFolderTheme();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}
	@RequestMapping(value = "/updateFolder", method = RequestMethod.GET)
	public DocumentManagementResultBean getFolderLibrary(@RequestParam("fileId") Integer fileId) {
		DocumentManagementResultBean objResultBean = new DocumentManagementResultBean();
		try {
			objResultBean = documentManagementService.updateFolder(fileId);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}
}
