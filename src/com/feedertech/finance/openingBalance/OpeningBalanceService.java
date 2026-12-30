package com.feedertech.finance.openingBalance;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

//import com.mbk.master.mabl.MablResultBean;
 
public interface OpeningBalanceService {

	public List<OpeningBalanceBean> getBranchList() throws Exception;
	public OpeningBalanceResultBean getdropList() throws Exception;
	OpeningBalanceResultBean save(OpeningBalanceBean mablBean);
	OpeningBalanceResultBean editMabl(int transactionid);
	public OpeningBalanceResultBean update(OpeningBalanceBean mablBean);
	
	public List<OpeningBalanceBean> getBranchList1(OpeningBalanceBean bean) throws Exception;

	void excellExport(List<OpeningBalanceBean> feereport, OpeningBalanceBean FeeBeanobj,
			String pdfFile);

	public String uploadFile1(MultipartFile file);
	List<OpeningBalanceBean> getJournalVoucherList(OpeningBalanceBean journalVoucherBean) throws Exception;
	public OpeningBalanceResultBean generateJv(OpeningBalanceBean mablBean);
	public OpeningBalanceResultBean editGl(String transactionid);


}
