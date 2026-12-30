package com.feedertech.master.formmaster;

import java.util.List;

public interface FormmasterService {

	List<FormmasterBean> getFormmasterList(int limit, int offset) throws Exception;

}