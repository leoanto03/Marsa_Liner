package com.feedertech.operations.vesselreport.tdrMlo;

import java.util.List;

public interface TdrMlosService {

	public TdrMlosResultBean viewArrivalNotice(TdrMlosBean bean);

	public int getCount(TdrMlosBean bean);

	public List<TdrMlosReportBeanDtl> getviewDetLoading(TdrMlosBean bean);

	public List<TdrMlosReportBeanDtl> getview(TdrMlosBean bean);

	public boolean bulkMail(TdrMlosBean bean, String imgPath, String path);

	public boolean sendMailJea(TdrMlosBean bean, String exportFilesPath);

}
