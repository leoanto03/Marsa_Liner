package com.feedertech.salesmktg.averagerate;

import java.util.List;

public interface AverageRateService {

	public List<AverageRateBean> getAverageRateList(int limit, int offset) throws Exception;

	public List getPol();

	public List getPod();

	public boolean addAverageRate(AverageRate objWholeData) throws Exception;

	boolean deleteAverageRate(String averagecode) throws Exception;

	public AverageRateBean editAverageRate(String averagecode) throws Exception;

	public boolean updateAverageRate(AverageRate objWholeData) throws Exception;

	public List<AverageRateBean> AverageRateNewList(AverageRateBean objWholeData);

	public void excelExport(String exportFilesPath, List<AverageRateBean> getlAverageRateBean, String filename);

}
