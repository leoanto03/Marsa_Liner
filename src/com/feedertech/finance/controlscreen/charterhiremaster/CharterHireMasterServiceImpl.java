package com.feedertech.finance.controlscreen.charterhiremaster;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.operations.vesselapproval.VACharterHireHDRBean;
import com.feedertech.operations.vesselapproval.VAInsuranceBean;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

/**
 * 
 * @author paragon
 *
 */
@Service
public class CharterHireMasterServiceImpl implements CharterHireMasterService {

	@Autowired
	CharterHireMasterDAO objCharterHireMasterDao;

	@Override
	public List getVesselList() {

		return objCharterHireMasterDao.getVesselList();
	}

	@Override
	public List getCharterList() {

		return objCharterHireMasterDao.getCharterList();
	}

	@Override
	public List getCurrencyList() {

		return objCharterHireMasterDao.getCurrencyList();
	}

	@Override
	public double getExchangeRateValue(String CurrencyCode) {

		return objCharterHireMasterDao.getExchangeRateValue(CurrencyCode);
	}

	@Override
	public String getOwnername(String VesselName) {

		return objCharterHireMasterDao.getOwnername(VesselName);
	}

	@Override
	public boolean insertCharterHireMaster(VACharterHireHDRBean objvacharterhirehdrbean) {

		return objCharterHireMasterDao.insertCharterHireMaster(objvacharterhirehdrbean);
	}

	@Override
	public boolean updateCharterHireMaster(VACharterHireHDRBean objupdaCharterHireHDRBean) {

		return objCharterHireMasterDao.updateCharterHireMaster(objupdaCharterHireHDRBean);
	}

	@Override
	public boolean deleteCharterHireMaster(String charterCode) {

		return objCharterHireMasterDao.deleteCharterHireMaster(charterCode);
	}

	@Override
	public List<VACharterHireHDRBean> getCharterHireMasterList() {

		return objCharterHireMasterDao.getCharterHireMasterList();
	}

	@Override
	public VACharterHireHDRBean getCharterHireEditList(String CharterHireCoe) {

		return objCharterHireMasterDao.getCharterHireEditList(CharterHireCoe);
	}
	
	@Override
	@Transactional
	public boolean saveVAInsuranceBean(List<VAInsuranceBean> lVAInsuranceBean) {
		List<VAInsuranceBean> saveList = new ArrayList<VAInsuranceBean>();
		List<VAInsuranceBean> updateList = new ArrayList<VAInsuranceBean>();
		Set<Long> insIdSetDel = new HashSet<>();
		boolean status = false;
		for (VAInsuranceBean vaInsuranceBean : lVAInsuranceBean) {
			if (StringUtils.trimToEmpty(vaInsuranceBean.getStatus()).equalsIgnoreCase("I")) {
				saveList.add(vaInsuranceBean);
			} else if (StringUtils.trimToEmpty(vaInsuranceBean.getStatus()).equalsIgnoreCase("D")) {
				insIdSetDel.add(vaInsuranceBean.getInsuranceId());
			} else {
				updateList.add(vaInsuranceBean);
			}
		}
		if (saveList.size() > 0) {
			status = objCharterHireMasterDao.insertVAInsuranceBean(saveList);
		}

		if (updateList.size() > 0) {
			status = objCharterHireMasterDao.updateVAInsuranceBean(updateList);
		}

		if (insIdSetDel.size() > 0) {
			status = objCharterHireMasterDao.deleteVAInsuranceBean(insIdSetDel);
		}

		return status;
	}

	@Override
	public List<VAInsuranceBean> getVAInsuranceBeanList(String CharterHireCoe) {
		return objCharterHireMasterDao.getVAInsuranceBeanList(CharterHireCoe);
	}
 
	@Override
	public List<VACharterHireHDRBean> exportExcel(VACharterHireHDRBean reffbean, String filepath) {
		// TODO Auto-generated method stub
		List<VACharterHireHDRBean> list=objCharterHireMasterDao.generateDynamicExcel(reffbean);
		try {
			if (list.size() > 0) {
				String fName = "/ExcelCharterHireReport.xls";
				String fileName = filepath;
				//String fileName = "/home/kishore/workspace";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("JV Charter Hire Report", 0);
				workbook.write();
				workbook.close();
				
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Charter Hire Code","Vessel Code","Vessel Name","Charter From Date","Charter To Date","Charter Hire Amount","Add Comm Box","Communication","E/V/R","Victualing","Lashing","Others");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "charterHireCode,vesselCode,vesselName,charterFromDate,charterToDate,charterHireUsdAmount,addCommBox,communication,entertainment,lashing,victualing,others", os);
				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return list;
		
	}
}
