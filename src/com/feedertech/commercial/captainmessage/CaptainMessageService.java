package com.feedertech.commercial.captainmessage;

import java.io.IOException;
import java.util.List;

import com.feedertech.common.util.CustomException;

public interface CaptainMessageService {

	public List<CaptainMessageBean> getCaptainMessageList(CaptainMessageBean captainMessageBean) throws CustomException;

	public void exportExcel(CaptainMessageBean captainMessageBean, String filePath) throws CustomException, IOException, Exception;

}
