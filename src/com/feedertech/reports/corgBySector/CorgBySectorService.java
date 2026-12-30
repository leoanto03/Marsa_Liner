package com.feedertech.reports.corgBySector;



public interface CorgBySectorService {
	public CorgBySectorResultBean getCorgBySectorList(CorgBySector objrevenueregister) throws Exception;

	public CorgBySectorResultBean getcorgList(CorgBySector objrevenueregister) throws Exception;

	public void excellexport(CorgBySector objrevenueregister, String filepath, String fileNme) throws Exception;

	public void excellexport2(CorgBySector objrevenueregister, String filepath, String fileNme) throws Exception;

	public CorgBySectorResultBean getqtyList(CorgBySector objrevenueregister);

	public void exportExcelQty(CorgBySector objrevenueregister, String exportFilesPath,  String fileNme);
}