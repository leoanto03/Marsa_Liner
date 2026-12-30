package com.feedertech.master.finyear;

import java.util.List;

public interface FinyearService {

	List<FinyearBean> getFinyearList(int limit, int offset) throws Exception;

}