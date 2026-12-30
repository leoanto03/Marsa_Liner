package com.feedertech.templates.dashboardMaster;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping(value = "app/dashBoardMaster")
public class DashBoardMasterController {
	
	@Autowired
	private DashBoardMasterService dashBoardMasterService;
	
	@RequestMapping("/list")
	public List<DashBoardMasterBean> getBranchList() {
		

		List<DashBoardMasterBean> branchList = new ArrayList<>();
		
		branchList=dashBoardMasterService.getBranchList();

		return branchList;
	}
	
	@RequestMapping("/dashboardMainlist")
	public DashBoardMasterResultBean getDashboardMainlist() {
		
		DashBoardMasterResultBean ResultBean = new DashBoardMasterResultBean();
		
		ResultBean=dashBoardMasterService.getDashboardMainlist();

		return ResultBean;
	}
	
	@RequestMapping(value="/dashboardMainedit") 
	public DashBoardMasterBean getDashboardMainEdit(@RequestParam("sNo") Integer sNo) {
	
		DashBoardMasterBean dashBoardMasterBean = new DashBoardMasterBean();
		
		dashBoardMasterBean=dashBoardMasterService.getDashboardMainEdit(sNo);

		return dashBoardMasterBean;
	}
	
	File file = new File("D:\textfile_test\test.txt");
	
	@RequestMapping(value = "/create" ,method = RequestMethod.POST)
	public @ResponseBody DashBoardMasterBean save(@RequestBody DashBoardMasterBean branch) {
		DashBoardMasterBean objBranchBeanResultBean = new DashBoardMasterBean();
		try {
			objBranchBeanResultBean = dashBoardMasterService.insert(branch);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return objBranchBeanResultBean;

	}
	
	@RequestMapping("/dropDownList")
	public List<DashBoardMasterBean> getDropdown1() {
		
        List<DashBoardMasterBean> branchList = new ArrayList<>();

		branchList = dashBoardMasterService.getDropdown1();

		return branchList;
	}
	
	@RequestMapping("/statelist")
	public List<DashBoardMasterBean> getDropdown2() {
		//System.out.println("Get all State...");

		List<DashBoardMasterBean> branchList = new ArrayList<>();

		branchList = dashBoardMasterService.getDropdown2();

		return branchList;
	}
	@RequestMapping("/companylist")
	public List<DashBoardMasterBean> getDropdown3() {
		//System.out.println("Get all Company...");

		List<DashBoardMasterBean> branchList = new ArrayList<>();

		branchList = dashBoardMasterService.getDropdown3();

		return branchList;
	}
	
	@RequestMapping(value="/edit") 
	public DashBoardMasterBean getBranchEdit(@RequestParam("sNo") Integer sNo) {
	
		DashBoardMasterBean dashBoardMasterBean = new DashBoardMasterBean();
		
		dashBoardMasterBean=dashBoardMasterService.getBranchEdit(sNo);

		return dashBoardMasterBean;
	}
	
	
	
	@RequestMapping(value = "/update" ,method = RequestMethod.POST)
	public @ResponseBody DashBoardMasterBean Update(@RequestBody DashBoardMasterBean branch) {
		DashBoardMasterBean objBranchBean = new DashBoardMasterBean();
		try {
			objBranchBean = dashBoardMasterService.update(branch);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return objBranchBean;

	}
	
	@RequestMapping(value="/delete") 
	public boolean deleteState(@RequestBody Integer sNo){
	boolean isDeleted = false;
	try{
	  isDeleted = dashBoardMasterService.delete(sNo);
	}
	catch(Exception e){
		e.printStackTrace();
	}

	return isDeleted;
}
	

	
	@SuppressWarnings("resource")
	@RequestMapping("/getError")
	public DashBoardMasterBean tail2() throws IOException {
		
		 String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
	      //System.out.println(date);
		File file = new File("D:\\textfile_test\\catalina."+date+".out");
		int n_lines = 300;
		int counter = 0; 
		String st;
		 
		DashBoardMasterBean objBranchBean = new DashBoardMasterBean();
		List<String> str = new ArrayList();
		//ReversedLinesFileReader object = new ReversedLinesFileReader(file);
		while(counter < n_lines) {
			
		//	st = object.readLine();
			//  str.add(st);
		    /*//System.out.println(object.readLine());*/
		    counter++;
		
		    objBranchBean.setGetTextList(str);
		
	}
		return objBranchBean;
	
	}
	
	@RequestMapping(value = "/uploadfile")
	public @ResponseBody DashBoardMasterResultBean uploadFile(@RequestParam("file") MultipartFile file,@RequestParam("filePath") List<String> filePath,@RequestParam("parentFileId") Integer parentFileId) throws IOException {
		DashBoardMasterResultBean ResultBean = new DashBoardMasterResultBean();
		try {
			ResultBean = dashBoardMasterService.uploadFile(file,filePath,parentFileId);
			ResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return ResultBean;

	}
	
	@RequestMapping(value = "/uploadfileItSupport")
	public @ResponseBody DashBoardMasterResultBean uploadfileItSupport(MultipartFile file) throws IOException {
		DashBoardMasterResultBean ResultBean = new DashBoardMasterResultBean();
		try {
			ResultBean = dashBoardMasterService.uploadfileItSupport(file);
			ResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return ResultBean;

	}
	
	@RequestMapping(value = "/uploadfileBackDate")
	public @ResponseBody DashBoardMasterResultBean uploadfileBackDate(MultipartFile file) throws IOException {
		DashBoardMasterResultBean ResultBean = new DashBoardMasterResultBean();
		try {
			ResultBean = dashBoardMasterService.uploadfileBackDate(file);
			ResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return ResultBean;

	}
	
	@RequestMapping("/allUsersList")
	public List<DashBoardMasterBean> allUsersList() {
		

		List<DashBoardMasterBean> usersList = new ArrayList<>();
		
		usersList=dashBoardMasterService.allUsersList();

		return usersList;
	}
	
	
	@RequestMapping("/regionList")
	public List<DashBoardMasterBean> regionList() {
		

		List<DashBoardMasterBean> regionList = new ArrayList<>();
		
		regionList=dashBoardMasterService.regionList();

		return regionList;
	}
	
	
	@RequestMapping("/departmentList")
	public List<DashBoardMasterBean> departmentList() {
		

		List<DashBoardMasterBean> departmentList = new ArrayList<>();
		
		departmentList=dashBoardMasterService.departmentList();

		return departmentList;
	}
	
	@RequestMapping("/branchList")
	public List<DashBoardMasterBean> branchList() {
		

		List<DashBoardMasterBean> branchList = new ArrayList<>();
		
		branchList=dashBoardMasterService.branchList();

		return branchList;
	}
	
}

