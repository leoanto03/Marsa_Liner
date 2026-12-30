package com.feedertech.salesmktg.dfMlo;

import java.util.List;

public interface DfMloDAO {

	public DfMloBean add(DfMloBean dgMloData) throws Exception;

	public List<DfMloBean> getList(int limit, int offset);

	public DfMloDtlBean getEdit(String dfId) throws Exception;

	public DfMloBean update(DfMloBean dgMloData) throws Exception;

	public boolean delete(String dgMloData);

}
