package com.feedertech.danaos.crewsallocation;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Service
public class CrewAllocationServiceImpl implements CrewAllocationService {

	@Autowired
	CrewAllocationDAO objCrewAllocationDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<CrewsAllocationBean> getCrewsAllocation() throws CustomException {
		
		return objCrewAllocationDAO.getCrewsAllocation();
	}

	@Override
	public CrewsAllocationBean getCrewsAllocationView(CrewsAllocationBean objCrewsAllocationBean) throws CustomException {
		
		return objCrewAllocationDAO.getCrewsAllocationView(objCrewsAllocationBean);
	}

	@Override
	@Transactional
	public CrewsAllocationResultBean crewAllotmentApprove(CrewsAllocationBean objCrewsAllocationBean) throws CustomException {
		
		return objCrewAllocationDAO.crewAllotmentApprove(objCrewsAllocationBean);
	}

	@Override
	public CrewsAllocationResultBean searchlist(CrewsAllocationBean refbean) {
		// TODO Auto-generated method stub
		return objCrewAllocationDAO.searchlist(refbean);
	}

	@Override
	public String ExcelExport(CrewsAllocationBean ref, String filePath) throws CustomException, IOException {
		CrewsAllocationResultBean list = objCrewAllocationDAO.searchlist(ref);
		GenerateReport(list, filePath);
		return filePath;

		
	}
	private void GenerateReport(CrewsAllocationResultBean list, String filePath) {
	
		
	}
	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 41));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Crew Remittance Report");

	}
	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		
	}

	@Override
	public void ExportExcel(CrewsAllocationBean reffbean, String filepath) {
		// TODO Auto-generated method stub
		
		
		String Formcode = "F0232";
		String Exporttype=".xlsx";
		String ExportName="crewRemittance";
		try {
			
			List<CrewsAllocationBean> list=objCrewAllocationDAO.generateDynamicExcel(reffbean);
			if (list.size() == 0) {
				CrewsAllocationBean bean=new CrewsAllocationBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				// String fName = "CrewRemittance_" + reffbean.getVessel() +  "_" + reffbean.getMonth() +  "_"  + reffbean.getYearCrew() +".xls";
				//	String fileName = filepath + fName;
					
          		String fileName = filepath ;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				//workbook.createSheet("Report", 0);
				   WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
		        try (OutputStream os = new FileOutputStream(fileName)) {
					String header= "Vessel Name"+reffbean.getVessel();
					//List<String> headers1 =Arrays.asList("Vessel Name:"+reffbean.getVessel());
					List<String> headers = Arrays.asList("CREW NAME","BANK ACCOUNT HOLDER NAME","PHYSICAL ADDRESS OF THE BENEFICIARY OR ACCOUNT HOLDER","PASSPORT / NATIONAL ID NO & EXPIRY DATE","DATE OF BIRTH","CURRENCY","AMOUNT","Bene Account No/IBAN","Bene Bank Name","Bene bank Swift Code/Sort Code/Fedwire Code","Intermediary Bank");
					Context context = new Context();
//					headers.add(header);
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					
					exporter.gridExport(headers,list,"crewname,acHolderName,physicalAddress1,identity1,DOB1,currency,amount,bankIban,bankName,bankSwift,intermediary", os);
					
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);
		        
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

		
	}
	
	

}
