package com.feedertech.commercial.captainmessage;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface CaptainMessageDAO {
	List<CaptainMessageBean> getCaptainMessageList(CaptainMessageBean captainMessageBean) throws CustomException;
}
