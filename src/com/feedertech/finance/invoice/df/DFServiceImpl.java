package com.feedertech.finance.invoice.df;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.dfInvoice.copy.DfInvoiceDAO;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDao;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDetailBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceResultBean;
import com.feedertech.master.user.UserDetail;

@Component
public class DFServiceImpl implements DFService {

	@Autowired
	DFDAO dfDAO;
	
	@Autowired
	GeneralInvoiceDao objGeneralInvoiceDao;
	
	@Autowired
	DfInvoiceDAO invoicedao;
	
	
	@Override
	public List<DFBean> gettfListBean(String formCode, String userId) throws CustomException {

		return dfDAO.gettfListBean(formCode, userId);
	}
	
	
	@Override
	public DFResultBean addtf(DFBean objLpoBean) throws CustomException {
		return dfDAO.addtf(objLpoBean);

	}
	
	@Override
	public List<SelectivityBean> getinvoiceNoList() {
		return dfDAO.getinvoiceNoList(); 
	}


	@Override
	public List<CommonUtilityBean> getPortByVoyage(String voyage) {
		// TODO Auto-generated method stub
		return dfDAO.getPortByVoyage(voyage);
	}


	@Override
	public List<CommonUtilityBean> getvoyageList(String vessel) {
		// TODO Auto-generated method stub
		return dfDAO.getvoyageList(vessel);
	}


	@Override
	public DFResultBean getViewLoadingSummary(DFBean bean) {
		// TODO Auto-generated method stub
		return dfDAO.getViewLoadingSummaryDetails(bean);
	}


	@Override
	public void generateExcelReport(DFBean objRequestBean, String exportFilesPath, String number) {
		// TODO Auto-generated method stub
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.RED.getIndex());
			mainHeaderStyle.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);
			mainHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);
			
			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.LEMON_CHIFFON.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
			Sheet sheet1 = wb.createSheet("DF Excess Loading Report");
			setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelSubHeader(sheet1, subHeaderStyle);
			setExcelRows(sheet1, wb, objRequestBean, subHeaderStyle);
			
			for(int i=0;i<20;i++){
				sheet1.autoSizeColumn(i);
			}
	
			writeExcel(wb, exportFilesPath, number);
			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
	}


	private void writeExcel(XSSFWorkbook wb, String exportFilesPath, String number) {
		// TODO Auto-generated method stub
		
		String l_str_file_out = exportFilesPath + "/" + "Df_Excess_loading_report" + number + ".xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			wb.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}


	private void setExcelRows(Sheet sheet1, XSSFWorkbook wb, DFBean objRequestBean, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		DFResultBean rbean = new DFResultBean();
		rbean = getViewLoadingSummary(objRequestBean);
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
//			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 8);

			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			
			
		    
	
			
			int rowNumberCount = 4;
	  		
			   for (DFBean values : rbean.getTfList()) {
					
				   int count = 0;
				   Row row0 = sheet1.createRow((short) rowNumberCount);
				   Cell cell = row0.createCell(count++);
				   cell.setCellStyle(my_style2);
					cell.setCellValue(values.getSectorid().toString());
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.getVessel().toString());
						
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.getVoyageid().toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.getCustomer().toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.getPol().toString());
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.getPod().toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.getSlot().toString());
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.getDfsailingdate().toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.getQuotation_no().toString());
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.getMt_teus().toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.getDf_teus().toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.getLoadingMtyTeus().toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.getLoadingladentues().toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Double.parseDouble(values.getExcessmtteus().toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Double.parseDouble(values.getExcessladenteus().toString()));
				
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Double.parseDouble(values.getMtrate().toString()));
										
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Double.parseDouble(values.getLadenrate().toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Double.parseDouble(values.getExcessmtdfamt().toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Double.parseDouble(values.getExcesslddfamt().toString()));
					
					rowNumberCount = rowNumberCount + 1;
			   }
		} catch (Exception e) {
			e.printStackTrace();
		}		
	}
	
	public String checkNullVal(String value) {
		String val="0";
		try {
			val = value == null || value.equals("null") || value.isEmpty() ? "0" :value;
		} catch (Exception e) {

			return val;
		}

		return val;
	}



	private void setExcelSubHeader(Sheet sheet1, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		try {
			
			int rowNumber = 0;			
			Row row0 = sheet1.createRow((short)3);
			row0.setHeight((short) 1250);
			subHeaderStyle.setWrapText(true);

		    Cell cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sector");
			
			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");
			
			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Slot");
			
			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Date");
			
			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DF Quotation No.");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Mty Teus");
			
			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ldn Teus");
			
			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Loaded Mty Teus");
			
			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Loaded Ldn Teus");
			
			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Excess Mty Teus");
			
			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Excess Ldn Teus");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Mty Rate");
			
			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ldn Rate");
			
			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Excess Mty DF Amount");
			
			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Excess Ldn DF Amount");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}


	private void setExcelMainHeader(Sheet sheet1, XSSFCellStyle mainHeaderStyle, DFBean objRequestBean) {
		// TODO Auto-generated method stub
		Row row = sheet1.createRow(0);
		sheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 18));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue(" DF Excess Loading Report ");
	}


	@Override
	public DFResultBean generateInvoice(DFBean bean) {
		// TODO Auto-generated method stub
		DFResultBean rsBean = new DFResultBean();
		GeneralInvoiceResultBean giRsbean = new GeneralInvoiceResultBean();
		try{
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");		 
			String currentdate=dateFormat.format(new Date());
			for(int i =0;i<bean.getRowList().size();i++){
				
				String quotNo = bean.getRowList().get(i).getQuotation_no();
				String payerCode = dfDAO.getPayerName(quotNo,'P' );
				String customerCode = dfDAO.getPayerName(quotNo,'C' );
				
					GeneralInvoiceBean giHdrBean=new GeneralInvoiceBean();
					giHdrBean.setBlRelated("False");
					giHdrBean.setDfRelated("True");
					giHdrBean.setInvoiceDate(currentdate);
					giHdrBean.setQuotationNumber(bean.getRowList().get(i).getQuotation_no());
					giHdrBean.setCustomerName(customerCode);
					giHdrBean.setSubject("DF");
					giHdrBean.setCurrencyName(bean.getRowList().get(i).getCurrency() );
					giHdrBean.setExchangeRate(bean.getRowList().get(i).getExrate()+"");			
					giHdrBean.setVoyage(bean.getRowList().get(i).getVoyageid() );
					giHdrBean.setServiceName(bean.getRowList().get(i).getSectorid() );		 
					giHdrBean.setMloName(payerCode);
					giHdrBean.setVesselName(bean.getRowList().get(i).getVessel() );
					giHdrBean.setPol(bean.getRowList().get(i).getPol() ); 
					giHdrBean.setPod(bean.getRowList().get(i).getPod());
					giHdrBean.setFpod(bean.getRowList().get(i).getPod());
					giHdrBean.setUnit20(0); 
					giHdrBean.setUnit40(0);	
					if( (bean.getRowList().get(i).getSectorid()!=null && bean.getRowList().get(i).getSectorid().equals("CSC"))  ){
						giHdrBean.setCompanyCode("C0028");
					}else{
						giHdrBean.setCompanyCode("C0001");			
					}
					giHdrBean.setBl(bean.getRowList().get(i).getBlno());
					giHdrBean.setDfbl(bean.getRowList().get(i).getBlno());
					List<GeneralInvoiceDetailBean> giDtlList=new ArrayList<>();
						DFBean obj = bean.getRowList().get(i);
						GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
						giDtlBean.setAccountHead("40000001");
						//giDtlBean.setNarration(obj.getNarration() );
						giDtlBean.setBcAmount(Double.parseDouble(obj.getExcesslddfamt()));
						giDtlBean.setTcAmount(Double.parseDouble(obj.getTcamount()));
						giDtlBean.setSubAccountCode("");
						giDtlBean.setVoyageCode(bean.getRowList().get(i).getVoyageid() );
						giDtlBean.setSectorCode(bean.getRowList().get(i).getSectorid());
						giDtlBean.setVesselCode(bean.getRowList().get(i).getVessel() );
						giDtlBean.setVatType("ZR");
						giDtlBean.setVatPerc("0");
						giDtlBean.setVatAccount("20020024");

						giDtlList.add(giDtlBean);	
					
					giHdrBean.setGIDtl(giDtlList);
					giRsbean = objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean,userDetail.getUserId(),"M");
//					invoicedao.getexno(bean.getRowList().get(i).getQuotation_no(),giRsbean);
					invoicedao.updateWithInvNo(giRsbean,giHdrBean);
					
				}
			
			rsBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
			rsBean.setSuccess(false);
		}
		return rsBean;
	}


	@Override
	public DFResultBean viewLoading(DFBean bean) {
		// TODO Auto-generated method stub
		return dfDAO.viewLoading(bean);
	}


	@Override
	public DFResultBean dfJvInsert(DFBean objJournalVoucherData, String userId) {
		// TODO Auto-generated method stub
		return dfDAO.dfJvInsert(objJournalVoucherData,userId);
	}


	@Override
	public DFResultBean viewApprovedLoading() {
		// TODO Auto-generated method stub
		return dfDAO.viewApprovedLoading();
	}


	@Override
	public DFResultBean viewBOX(DFBean bean) {
		// TODO Auto-generated method stub
		return dfDAO.viewBOX(bean);
	}


	

}
