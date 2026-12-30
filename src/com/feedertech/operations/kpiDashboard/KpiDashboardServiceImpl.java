package com.feedertech.operations.kpiDashboard;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.exportLog.ExportLogDAO;

@Transactional
@Service
public class KpiDashboardServiceImpl implements KpiDashboardService {

	@Autowired
	KpiDashboardDao kpiDashboardDao;

	@Autowired
	CommonUtilityDAO commonDao;
	
	@Autowired
	ExportLogDAO exportdao;
	 

	@Override
	public KpiDashboardResultBean getberthDelayChart(KpiDashboardtBean vesselPerf) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getberthDelayChart(vesselPerf);
	}


	@Override
	public KpiDashboardResultBean getWaitingChart(KpiDashboardtBean vesselPerf) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getWaitingChart(vesselPerf);
	}


	@Override
	public KpiDashboardResultBean getProductivityChart(KpiDashboardtBean vesselPerf) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getProductivityChart(vesselPerf);
	}


	@Override
	public KpiDashboardResultBean getBunkerChart(KpiDashboardtBean vesselPerf) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getBunkerChart(vesselPerf);
	}

	@Override
	public KpiDashboardResultBean getCharterChart(KpiDashboardtBean vesselPerf) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getCharterChart(vesselPerf);
	}

	@Override
	public KpiDashboardResultBean getCharterChartDrill(KpiDashboardtBean vesselPerf) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getCharterChartDrill(vesselPerf);
	}
	
	@Override
	public KpiDashboardResultBean getPortCostChart(KpiDashboardtBean vesselPerf) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getPortCostChart(vesselPerf);
	}

	@Override
	public KpiDashboardResultBean getPortCostChartDrill(KpiDashboardtBean vesselPerf) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getPortCostChartDrill(vesselPerf);
	}
	
	@Override
	public KpiDashboardResultBean getMiscCostChart(KpiDashboardtBean vesselPerf) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getMiscCostChart(vesselPerf);
	}
 
	@Override
	public KpiDashboardResultBean getMiscCostChartDrill(KpiDashboardtBean vesselPerf) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getMiscCostChartDrill(vesselPerf);
	}
	
	@Override
	public KpiDashboardResultBean getBunkerDrill(KpiDashboardtBean vesselPerf) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getBunkerDrill(vesselPerf);
	}
	
	@Override
	public KpiDashboardResultBean getBunkerCostDrill(KpiDashboardtBean vesselPerf) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getBunkerCostDrill(vesselPerf);
	}


	@Override
	public KpiDashboardResultBean getVoyageList(String vesselCode) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getVoyageList(vesselCode);
	}


	@Override
	public List<KpiDashboardtBean> getBunkerExcel(KpiDashboardtBean bean) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getBunkerExcel(bean);
	}
	
	@Override
	public List<KpiDashboardtBean> getBunkerCostExcel(KpiDashboardtBean bean) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getBunkerCostExcel(bean);
	}


	@Override
	public List<KpiDashboardtBean> getcharterExcel(KpiDashboardtBean bean) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getcharterExcel(bean);
	}


	@Override
	public List<KpiDashboardtBean> getPortExcel(KpiDashboardtBean bean) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getPortExcel(bean);
	}


	@Override
	public List<KpiDashboardtBean> getmiscExcel(KpiDashboardtBean bean) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getmiscExcel(bean);
	}


	@Override
	public KpiDashboardResultBean getRateChart(KpiDashboardtBean bean) {
		// TODO Auto-generated method stub
		return kpiDashboardDao.getRateChart(bean);
	}


	@Override
	public void bunkerExcelNew(KpiDashboardtBean vesselPerf) {
		kpiDashboardDao.bunkerExcelNew(vesselPerf);
	}
 
	
}
