package com.feedertech.reports.corgBySector;


public interface CorgBySectorDAO {
	public CorgBySectorResultBean getCorgBySectorList(CorgBySector onbj) throws Exception;

	public CorgBySectorResultBean getcorgList(CorgBySector onbj) throws Exception;

	public CorgBySectorResultBean getcorgList1(CorgBySector onbj) throws Exception;

	public CorgBySectorResultBean getqtyForExcelList(CorgBySector objrevenueregister);

	CorgBySectorResultBean getqtyList(CorgBySector core);

}