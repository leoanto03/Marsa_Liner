package com.feedertech.templates.dashboardMaster;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;


public interface DashBoardMasterService {

	
public List<DashBoardMasterBean> getBranchList();
	
	public DashBoardMasterBean insert(DashBoardMasterBean branch) throws Exception;
	
	public DashBoardMasterBean getBranchEdit(Integer sNo);
	
	public DashBoardMasterBean update(DashBoardMasterBean branch) throws Exception;

	public boolean delete(Integer sNo);
	
	public List<DashBoardMasterBean> getDropdown1();
	
	public List<DashBoardMasterBean> getDropdown2();
	
	public List<DashBoardMasterBean> getDropdown3();
	
	DashBoardMasterResultBean uploadFile(MultipartFile file, List<String> filePath, Integer parentFileId);
	
	DashBoardMasterResultBean uploadfileItSupport(MultipartFile file);

	DashBoardMasterResultBean uploadfileBackDate(MultipartFile file);

	DashBoardMasterResultBean getDashboardMainlist();

	public DashBoardMasterBean getDashboardMainEdit(Integer sNo);
	
	public List<DashBoardMasterBean> allUsersList();
	
	public List<DashBoardMasterBean> regionList();

	public List<DashBoardMasterBean> departmentList();

	public List<DashBoardMasterBean> branchList();

}
