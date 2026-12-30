package com.feedertech.finance.transaction.pendingBL;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.finance.invoice.phcinvoicenew.PHCFilterBean;
import com.feedertech.finance.phcinvoice.PHCInvoiceBeanNew;
import com.feedertech.finance.phcinvoice.PHCInvoiceDAONew;

@Service
public class PendingBLServiceImpl implements PendingBlService {

	@Autowired
	private PendingBLDao objPendingBLDao;

	@Autowired
	PHCInvoiceDAONew objPHCInvoiceDAONew;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<PendingBlResultBean> getServiceList() {
		return objPendingBLDao.getServiceList();
	}

	@Override
	public PendingBlResultBean getVoyageList(String vesselId) {
		return objPendingBLDao.getVoyageList(vesselId);
	}

	@Override
	public PendingBlResultBean getPortList(String voyageId) {
		return objPendingBLDao.getPortList(voyageId);
	}

	@Override
	public List<PendingBlResultBean> getVesselList() {
		return objPendingBLDao.getVesselList();
	}

	@Override
	public List<PendingBlResultBean> getCompanyList() {
		return objPendingBLDao.getCompanyList();
	}

	@Override
	public List<PendingBlResultBean> getSlotList() {
		return objPendingBLDao.getSlotList();
	}

	@Override
	public PendingBlResultBean getViewPendingBLSummary(PendingBLBeanDTO objPendingBLBeanDTO) {
		return objPendingBLDao.getViewPendingBLSummary(objPendingBLBeanDTO);
	}
	
	
	@Override
	public PendingBlResultBean getViewPendingBLSearchSummary(PendingBLBeanDTO objPendingBLBeanDTO) {
		return objPendingBLDao.getViewPendingBLSearchSummary(objPendingBLBeanDTO);
	}
	
	@Override
	public PendingBLBeanDTO generateExcelReport(PendingBLBeanDTO objPendingBLBeanDTO, String path) {
		return objPendingBLDao.generateExcelReport(objPendingBLBeanDTO, path);
	}
	
	@Override
	public PendingBlResultBean getViewPendingBLSearchSummaryNewFn(PendingBLBeanDTO objPendingBLBeanDTO) {
		return objPendingBLDao.getViewPendingBLSearchSummaryNewFn(objPendingBLBeanDTO);
	}
	

	@Override
	public String generateExcelTobeInvoice(PendingBLBeanDTO objPendingBLBeanDTO,String path) {
		String date = "";
		
		String Formcode = "F0333";
		String Exporttype=".xls";
		String ExportName="PendingBL";
		try {
			date =  objPendingBLDao.generateExcelTobeInvoice(objPendingBLBeanDTO,path);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return date;
	}
	
	@Override
	public String generateExcelTobeInvoicePHC(PendingBLBeanDTO objPendingBLBeanDTO,String path)throws IOException,Exception {
		PendingBlResultBean resultBean = getViewPendingPHCSummary(objPendingBLBeanDTO);
		return objPendingBLDao.generateExcelTobeInvoicePHC(resultBean.getPendingPhcList(),path);
		 
	}
	
	@Override
	public PendingBlResultBean getViewPendingPHCSummary(PendingBLBeanDTO objPendingBLBeanDTO) {
		PHCFilterBean objPHCInvoiceBean = new PHCFilterBean();
		PendingBlResultBean resultBean = new PendingBlResultBean();
		objPHCInvoiceBean.setVoyage(objPendingBLBeanDTO.getVoyage());
//		Boolean inbound = objPendingBLBeanDTO.getPol().indexOf("PSA")>-1 ? false : true;
		String polList[] = objPendingBLBeanDTO.getPol()!=null ? objPendingBLBeanDTO.getPol().split(","):null;
		String podList[] = objPendingBLBeanDTO.getPod()!=null ?objPendingBLBeanDTO.getPod().split(","):null;
		List<PHCFilterBean> inboundVoyageList = new ArrayList<>();
		List<PHCFilterBean> outboundVoyageList = new ArrayList<>();
		List<PHCInvoiceBeanNew> pendingPhcList = new ArrayList<>();
		try{
		if( (objPendingBLBeanDTO.getFromDate()==null ||objPendingBLBeanDTO.getFromDate().isEmpty())
				&& (objPendingBLBeanDTO.getToDate()==null ||objPendingBLBeanDTO.getToDate().isEmpty()) ){
//			if(inbound){
			if(polList!=null && polList.length>0){
				for(String polFull:polList){
					String pol[] = polFull.split("-");
					objPHCInvoiceBean.setPol(pol[1]);
					objPHCInvoiceBean.setPod("PSA");
					pendingPhcList.addAll(objPHCInvoiceDAONew.viewPendingPhcToInvoiceList(objPHCInvoiceBean,"M"));
				}
			}	else{
				objPHCInvoiceBean.setPol("");
				objPHCInvoiceBean.setPod("PSA");
				pendingPhcList.addAll(objPHCInvoiceDAONew.viewPendingPhcToInvoiceList(objPHCInvoiceBean,"M"));
			}
//			}else{
			if(podList!=null && podList.length>0){
				for(String podFull:podList){
					String pod[] = podFull.split("-");
					objPHCInvoiceBean.setPol("PSA");
					objPHCInvoiceBean.setPod(pod[1]);
					pendingPhcList.addAll(objPHCInvoiceDAONew.viewPendingPhcToInvoiceList(objPHCInvoiceBean,"M"));
				}
			}else{
				objPHCInvoiceBean.setPol("PSA");
				objPHCInvoiceBean.setPod("");
				pendingPhcList.addAll(objPHCInvoiceDAONew.viewPendingPhcToInvoiceList(objPHCInvoiceBean,"M"));
			}
//			}
		}else if( (objPendingBLBeanDTO.getFromDate()!=null && !objPendingBLBeanDTO.getFromDate().isEmpty())
				|| (objPendingBLBeanDTO.getToDate()!=null && !objPendingBLBeanDTO.getToDate().isEmpty()) ){
//			inboundVoyageList = objPendingBLDao.getPHCVoyageList(objPendingBLBeanDTO,"I");
//			outboundVoyageList = objPendingBLDao.getPHCVoyageList(objPendingBLBeanDTO,"O");
//			System.out.println("Inbound-"+Calendar.getInstance().getTime());
//			for(PHCFilterBean voyageId:inboundVoyageList){
//				System.out.println(voyageId.getVoyage());
//				objPHCInvoiceBean.setPod("PSA");
//				objPHCInvoiceBean.setVoyage(voyageId.getVoyage());
				pendingPhcList.addAll(objPHCInvoiceDAONew.viewTempPendingPhcToInvoiceList( objPendingBLBeanDTO));
//			}
//			System.out.println("Outbound-"+Calendar.getInstance().getTime());
//			for(PHCFilterBean voyageId:outboundVoyageList){
//				System.out.println(voyageId.getVoyage());
//				objPHCInvoiceBean.setPol("PSA");
//				objPHCInvoiceBean.setVoyage(voyageId.getVoyage());
//				pendingPhcList.addAll(objPHCInvoiceDAONew.viewPendingPhcToInvoiceList(objPHCInvoiceBean));
//
//			}
			
		}
			resultBean.setPendingPhcList(pendingPhcList);
			resultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
			resultBean.setSuccess(false);
		}
		return resultBean;
//		return objPendingBLDao.getViewPendingPHCSummary(objPendingBLBeanDTO);
	}
	
	
	@Override
	public boolean updatePendingBL(List<PendingBLBean> updatePendingBlList) {

		return objPendingBLDao.updatePendingBL(updatePendingBlList);
	}

	@Override
	public List<PendingBLBean> getBlNo(String blno) {
		// TODO Auto-generated method stub
		return objPendingBLDao.getBlNo(blno);
	}

}
