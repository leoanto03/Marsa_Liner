package com.feedertech.templates.dashboardMaster;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DashBoardMasterServiceImpl implements DashBoardMasterService{
	
	
	@Autowired
	DashBoardMasterDAO dashBoardMasterDAO;
	

	@Override
	public List<DashBoardMasterBean> getBranchList() {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.getBranchList();
	}
	
	@Override
	public DashBoardMasterResultBean getDashboardMainlist() {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.getDashboardMainlist();
	}
	

	@Override
	public DashBoardMasterBean getDashboardMainEdit(Integer sNo) {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.getDashboardMainEdit(sNo);
	}

	@Override
	public DashBoardMasterBean insert(DashBoardMasterBean branch) throws Exception {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.insert(branch);
	}

	@Override
	public DashBoardMasterBean getBranchEdit(Integer sNo) {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.getBranchEdit(sNo);
	}

	@Override
	public DashBoardMasterBean update(DashBoardMasterBean branch) throws Exception {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.update(branch);
	}

	@Override
	public boolean delete(Integer sNo) {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.delete(sNo);
	}

	@Override
	public List<DashBoardMasterBean> getDropdown1() {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.getDropdown1();
	}

	@Override
	public List<DashBoardMasterBean> getDropdown2() {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.getDropdown2();
	}

	@Override
	public List<DashBoardMasterBean> getDropdown3() {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.getDropdown3();
	}


	
	@Override
	public DashBoardMasterResultBean uploadFile(MultipartFile file,List<String> filePath,Integer parentFileId) {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.uploadFile(file,filePath,parentFileId);
	}
	

	@Override
	public DashBoardMasterResultBean uploadfileItSupport(MultipartFile file) {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.uploadfileItSupport(file);
	}
	
	@Override
	public DashBoardMasterResultBean uploadfileBackDate(MultipartFile file) {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.uploadfileBackDate(file);
	}
	
	@Override
	public List<DashBoardMasterBean> allUsersList() {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.allUsersList();
	}
	
	@Override
	public List<DashBoardMasterBean> regionList() {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.regionList();
	}
	
	@Override
	public List<DashBoardMasterBean> departmentList() {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.departmentList();
	}

	@Override
	public List<DashBoardMasterBean> branchList() {
		// TODO Auto-generated method stub
		return dashBoardMasterDAO.branchList();
	}

}
