package com.feedertech.salesmktg.averagerate;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface AverageRateDAO {

	public List<AverageRateBean> getAverageRateList(int limit, int offset) throws CustomException;

	public List getPol();

	public List getPod();

	public boolean addAverageRate(AverageRate objWholeData) throws CustomException;

	public boolean deleteAverageRate(String averagecode) throws CustomException;

	public AverageRateBean editAverageRate(String averagecode) throws CustomException;

	public boolean updateAverageRate(AverageRate objWholeData) throws CustomException;

	public List<AverageRateBean> AverageRateNewList(AverageRateBean objWholeData);

}
