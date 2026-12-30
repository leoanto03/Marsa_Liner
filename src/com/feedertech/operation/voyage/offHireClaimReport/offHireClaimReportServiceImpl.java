package com.feedertech.operation.voyage.offHireClaimReport;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.operations.voyage.reStowCostbudgetApprove.ReStowCostbudgetApproveBean;
import com.feedertech.operations.voyage.reStowCostbudgetApprove.ReStowCostbudgetApproveResultBean;



@Service
public class offHireClaimReportServiceImpl implements offHireClaimReportService {
	
	@Autowired
	offHireClaimReportDao objOffHireClaimReportDAO;
	
	@Override
	public offHireClaimReportResultBean getVesselList() {
		return objOffHireClaimReportDAO.getVesselList();
	}
	
	@Override
	public List<offHireClaimReportBean> getVoyageList(String vessel) {
		return objOffHireClaimReportDAO.getVoyageList(vessel);
	}
	
	@Override
	public List<offHireClaimReportBean> getPortList(String voyage) {
		return objOffHireClaimReportDAO.getPortList(voyage);
	}
	
	@Override
    public offHireClaimReportBean getVoyagePortDetails(String voyageCode, String portCode , String offHireNo) throws CustomException {
        return objOffHireClaimReportDAO.getVoyagePortDetails(voyageCode, portCode, offHireNo);
    }
	
	@Override
	public offHireClaimReportResultBean addOffHireClaimReport(
			offHireClaimReportBean objOffHireClaimReportBean,MultipartFile[] files, HttpServletRequest request) throws Exception {
		return objOffHireClaimReportDAO.addOffHireClaimReport(objOffHireClaimReportBean,files, request);
	}
	
	@Override
	public List<offHireClaimReportBean> getClaimList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objOffHireClaimReportDAO.getClaimList(limit, offset);
	}
	
	@Override
	public offHireClaimReportBean editClaim(String claimNo) {
		return objOffHireClaimReportDAO.editClaim(claimNo);
	}
	
	@Override
	public offHireClaimReportResultBean update(offHireClaimReportBean objOffHireClaimReportBean,MultipartFile[] files) throws CustomException {
		return objOffHireClaimReportDAO.update(objOffHireClaimReportBean,files);
	}
	
	@Override
	public boolean delete(String claimNo) {
		return objOffHireClaimReportDAO.delete(claimNo);
	}

	@Override
	public List<offHireClaimReportBean> getList(offHireClaimReportBean objOffHireClaimReportBean) {
		return objOffHireClaimReportDAO.getList(objOffHireClaimReportBean);
		}

	@Override
	public List<offHireClaimReportBean> getoffhireList(String voyageCode, String portCode) {
		return objOffHireClaimReportDAO.getoffhireList(voyageCode,portCode);
		}
	
}
