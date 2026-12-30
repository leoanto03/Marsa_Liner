package com.feedertech.operations.loading.bannedPrefixes;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface BannedPrefixesDAO {

	BannedPrefixesBean add(BannedPrefixesBean banPrefixes)throws Exception;

	List<BannedPrefixesBean> getlist(int limit, int offset);

	BannedPrefixesBean getEdit(String bpId)throws CustomException;

	BannedPrefixesBean update(BannedPrefixesBean banPrefixes);

	boolean delete(String bpId);
	
}
