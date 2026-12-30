package com.feedertech.master.mrg;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;


public interface MrgDAO {
	
	public List<MrgBean> getList(MrgBean MrgBean);
	
	public MrgResultBean insert(MrgBean exchangerate) throws Exception;
	public MrgResultBean getDropdown();
	public MrgResultBean getEdit(String mrgId);

	public MrgResultBean update(MrgBean exchangerate) throws Exception;

	public MrgResultBean delete(String mrgId);

	public MrgResultBean deleteselectedRow(MrgDtlBean tmpDelList) throws Exception;

	public MrgResultBean getView(String mrgId);

	public MrgBean SendMailRRR(MrgBean bean);

	public MrgBean SendBulkMail(MrgBean bean);

	public List<MrgBean> getdefaultchargeList(String pol,String crnyName, String type, String pod);
	
	public MrgResultBean insertImport(List<MrgBean>  ListBean) throws Exception;

	public List<MrgBean> getFeederDetail(String pol,String pod,String validfrom,String validTill);
	
	public MrgBean getMRGno(String pol,String pod);
	
	public MrgBean viewFilter(MrgBean bean);

	public MrgBean pdfExport(List<MrgBean> list, String exportFilesPath);

	public List<MrgBean> getMRG_VIEW_DETAILS(MrgBean MrgBean);

	public MrgResultBean uploadInsert(MrgBean bean) throws Exception;
	
	public  List<MrgBean> getmrgLog();

	public List<MrgBean> GETMRG_VIEW_DETAILS_NEW( List<MrgBean> bean);
	
	public MrgResultBean searchList(MrgBean mrgBean);

	public MrgResultBean updateValidity(List<MrgBean> mrgBean);
	
	public MrgBean reviewflo(MrgBean bean) throws Exception;

	public MrgBean review(MrgBean bean) throws Exception;
	
	public List<MrgBean> reviewlist(MrgBean bean);
	public List<MrgBean> unreviewlist()  throws Exception;


}
