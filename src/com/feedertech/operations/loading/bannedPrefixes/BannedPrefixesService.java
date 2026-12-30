package com.feedertech.operations.loading.bannedPrefixes;

import java.util.List;

public interface BannedPrefixesService {

	BannedPrefixesBean add(BannedPrefixesBean banPrefixes)throws Exception;

	List<BannedPrefixesBean> getList(int limit, int offset);

	BannedPrefixesBean edit(String bpId)throws Exception;

	BannedPrefixesBean update(BannedPrefixesBean banPrefixes);

	boolean delete(String bpId);	

}
