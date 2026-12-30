package com.feedertech.mis.chairmanDashboard;

import java.util.Date;

import com.feedertech.common.util.CustomException;

public interface ChairmanDashboardService {

	ChairmanDashboardResultBean getDashboard(Date asOn) throws CustomException;
}
