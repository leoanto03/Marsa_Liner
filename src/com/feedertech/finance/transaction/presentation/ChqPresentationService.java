package com.feedertech.finance.transaction.presentation;

import java.util.List;

public interface ChqPresentationService {

	List<ChqPresentationBean> getPresentationHdrList(int limit, int offset, String formCode, String userId);

	public ChqPresentationResultBean savePresentation(ChqPresentationBean chqPresentationBean);

	List<ChqPresentationBean> getRealisationList(int limit, int offset);

	List<ChqPresentationBean> getPresentationList();

	boolean saveRealisation(ChqPresentationBean chqPresentationBean);

	ChqPresentationBean getCreditNoteForEdit(String prCode);

	boolean updatePresentationOld(ChqPresentationBean chqPresentationBean);
	
	public ChqPresentationResultBean updatePresentation(ChqPresentationBean chqPresentationBean);


	boolean deletePresentation(String prCode);

	List<ChqPresentationBean> getPresentationListEdit();
	
	boolean excelExport(ChqPresentationBean chqPresentationBean, String filePath) throws Exception;
	
	public void excelExportChq( String filepath,String userId);



}
