package com.feedertech.master.finyear;

import java.util.List;

public interface FinyearDAO {

	List<FinyearBean> getFinyearList(int limit, int offset) throws Exception;

}