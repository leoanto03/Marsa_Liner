package com.feedertech.coprar.coprarTemplate;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;

@Repository
public class CoprarEdiDAOImpl implements CoprarEdiDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CoprarEdiDAOImpl.class);
	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public CoprarEdiResultBean getVoyageList() {
		CoprarEdiResultBean resultBean = new CoprarEdiResultBean();
			List<CoprarEdiBean> lVoyageList = new ArrayList<>();
			try {
			
				
				lVoyageList =jdbcTemplate.query(CoprarEdiQueryUtil.GET_VOYAGE_LIST, 
						new BeanPropertyRowMapper<>(CoprarEdiBean.class));
				
				resultBean.setVoyageList(lVoyageList);
				resultBean.setMessage("success");
			} catch (Exception e1) {
				//LOGGER.error("Error in Get Voyage List", e1);
				resultBean.setMessage("failure");
			}

			return resultBean;
		}

	/*@Override
	public CoprarEdiResultBean getVoyagePolList(String voyage) {
		CoprarEdiResultBean resultBean = new CoprarEdiResultBean();
		List<CoprarEdiBean> lPolList = new ArrayList<>();
		try {
		
			
			lPolList =jdbcTemplate.query(CoprarEdiQueryUtil.GET_POL_LIST, 
					new BeanPropertyRowMapper<>(CoprarEdiBean.class));
			
			resultBean.setPolList(lPolList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in Get Pol List", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	
	}*/
	
	@Override
	public CoprarEdiResultBean getVoyagePolList(String voyage) throws CustomException {
		CoprarEdiResultBean resultBean = new CoprarEdiResultBean();
		List<CoprarEdiBean> lPolList = new ArrayList<>();
		try {
		
			
			lPolList =jdbcTemplate.query(CoprarEdiQueryUtil.GET_POL_LIST, 
					new BeanPropertyRowMapper<>(CoprarEdiBean.class),voyage);
			
		
			resultBean.setVoyagePolList(lPolList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in Get Voyage List", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
		
	
	}

	@Override
	public CoprarEdiResultBean getVoyagePodList(String voyage) {
		CoprarEdiResultBean resultBean = new CoprarEdiResultBean();
		List<CoprarEdiBean> lPodList = new ArrayList<>();
		try {
		
			
			lPodList =jdbcTemplate.query(CoprarEdiQueryUtil.GET_POd_LIST, 
					new BeanPropertyRowMapper<>(CoprarEdiBean.class),voyage);
			
		
			resultBean.setVoyagePodList(lPodList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in Get podList", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
		
	}

	@Override
	public String generatecoprarEdiTextDocument(CoprarEdiResultBean coprarResultBean, String ediFileUploadPath) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public CoprarEdiResultBean getCoprarList(String voyage,String pol,String shipmentterms,String loadrotno) {
		
		
		CoprarEdiResultBean resultBean = new CoprarEdiResultBean();
		List<CoprarEdiBean> ChdrList = new ArrayList<>();
		List<CoprarEdiBean> CdtlList = new ArrayList<>();
		try {
		
			
			ChdrList =jdbcTemplate.query(CoprarEdiQueryUtil.GET_HDR_LIST, 
					new BeanPropertyRowMapper<>(CoprarEdiBean.class),voyage,pol,loadrotno);
			
			CdtlList =jdbcTemplate.query(CoprarEdiQueryUtil.GET_DTL_LIST, 
					new BeanPropertyRowMapper<>(CoprarEdiBean.class),voyage,pol,shipmentterms,loadrotno);
			
		
			resultBean.setLhdrList(ChdrList);
			resultBean.setLdtlList(CdtlList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in Get podList", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
		
	

		
		
		
	
	
	}

	@Override
	public CoprarEdiResultBean getCoprardischrageList(String voyage, String pod, String shipmentterms,String disrotno) {
		
		
		CoprarEdiResultBean resultBean = new CoprarEdiResultBean();
		List<CoprarEdiBean> DishdrList = new ArrayList<>();
		List<CoprarEdiBean> DisdtlList = new ArrayList<>();
		try {
		
			
			DishdrList =jdbcTemplate.query(CoprarEdiQueryUtil.GET_DIS_HDR_LIST, 
					new BeanPropertyRowMapper<>(CoprarEdiBean.class),voyage,pod,disrotno);
			
			DisdtlList =jdbcTemplate.query(CoprarEdiQueryUtil.GET_DIS_DTL_LIST, 
					new BeanPropertyRowMapper<>(CoprarEdiBean.class),voyage,pod,shipmentterms,disrotno);
			
		
			resultBean.setDishdrList(DishdrList);
			resultBean.setDisdtlList(DisdtlList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in Get podList", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
		
	
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}

	

