package com.feedertech.finance.transaction.presentation;

import java.util.List;

public interface ChqPresentationDAO {

	List<ChqPresentationBean> getPresentationHdrList(int limit, int offset, String formCode, String userId);

	public ChqPresentationResultBean savePresentation(ChqPresentationBean chqPresentationBean);

	List<ChqPresentationBean> getRealisationList(int limit, int offset);

	List<ChqPresentationBean> getPresentationList();

	boolean saveRealisation(ChqPresentationBean chqPresentationBean);

	ChqPresentationBean getCreditNoteForEdit(String prCode);
	

	public ChqPresentationResultBean updatePresentation(ChqPresentationBean chqPresentationBean);

	boolean deletePresentation(String prCode);

	List<ChqPresentationBean> getPresentationListEdit();
	
	List<ChqPresentationBean> getPresentationHdrListEx(String userId);
	
	boolean  updatePresentationOld(ChqPresentationBean chqPresentationBean);



}
