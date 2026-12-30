package com.feedertech.salesmktg.portiso;

import java.util.List;

public interface PortIsoService {

	PortIsoResultBean saveportiso(PortIsoBean portBean) throws Exception;

	List<PortIsoBean> gettwoportlist(int limit, int offset) throws Exception;

	boolean delete(String qppid) throws Exception;

	List<PortIsoBean> getportisolist(int limit, int offset) throws Exception;

	boolean deleteportiso(String qppisoid) throws Exception;

}
