package com.feedertech.master.general.customerPayerCodeCreation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.master.user.UserDetail;

@Repository
public class CustPayCodeDAOImpl implements CustPayCodeDAO{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
//	@Autowired
//	UserLog userLog;

	@Override
	public CustPayCodeResultBean save(CustPayCodeBean objBean) {
		// TODO Auto-generated method stub
		CustPayCodeResultBean rbean = new CustPayCodeResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean check = false;
		try {
			String cpCode = jdbcTemplate.queryForObject(CustPayCodeQueryUtil.GENERATE_CODE,String.class);
			objBean.setCustomerCode(cpCode);
		
			int row = jdbcTemplate.update(CustPayCodeQueryUtil.saveTempData,cpCode,objBean.getCustomerName(),objBean.getType(),objBean.getIsIndividual(),objBean.getIsCompany(),objBean.getIsPartnership(),objBean.getIsOthers()
					                                                       ,objBean.getAddress(),objBean.getTradeLicense(),objBean.getPurpose(),objBean.getLocation(),objBean.getIncorporationNo(),objBean.getVatGst(),objBean.getBusinessActivity()
					                                                       ,objBean.getActing(),objBean.getPrincipalName(),objBean.getPrincipalNo(),objBean.getDomicile(),objBean.getPrincipalrel(),objBean.getContactPerson(),objBean.getTeleFax(),objBean.getEmail()
					                                                       ,objBean.getReqCopiesId(),objBean.getReqCopiesCon(),objBean.getReqCopiesCR(),objBean.getReqCopiesAP(),objBean.getReqCopiesOC(),objBean.getReqCopiesDC(),userDetails.getUserId());
			
			if(row > 0) {
				rbean.setSuccess(true);
				rbean.setMessage("Saved Successfully!");
				rbean.setCustPayBean(objBean);
			}else {
				rbean.setSuccess(false);
				rbean.setMessage("Data Not Saved!");
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}

	@Override
	public List<CustPayCodeBean> getList(int limit, int offset) {
		// TODO Auto-generated method stub
		List<CustPayCodeBean> mainList = new ArrayList<>();
		try {
			mainList = jdbcTemplate.query(CustPayCodeQueryUtil.getList, new BeanPropertyRowMapper<>(CustPayCodeBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return mainList;
	}

	@Override
	public CustPayCodeBean getEditList(String customercode) {
		// TODO Auto-generated method stub
		CustPayCodeBean bean = new CustPayCodeBean();
		List<CustPayCodeBean> fileList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			List<Map<String,Object>> row = jdbcTemplate.queryForList(CustPayCodeQueryUtil.getEditList,customercode);
			
			for(Map rows:row) {
				bean.setCustomerCode((String) rows.get("customerCode"));
				bean.setCustomerName((String) rows.get("customerName"));
				bean.setType((String) rows.get("type"));
				bean.setLegalapprove((String) rows.get("legalapprove"));
				
				bean.setIsIndividual((String) rows.get("individual")); 
				bean.setIsCompany((String) rows.get("company"));
				bean.setIsPartnership((String) rows.get("partnership"));
				bean.setIsOthers((String) rows.get("others"));
				
				bean.setAddress((String) rows.get("tradeAddress"));
				bean.setTradeLicense((String) rows.get("tradeLicense"));
				bean.setPurpose((String) rows.get("purpose_of_visit"));
				bean.setLocation((String) rows.get("location"));
				bean.setIncorporationNo((String) rows.get("incorporationNo"));
				bean.setVatGst((String) rows.get("vatgst"));
				bean.setBusinessActivity((String) rows.get("bussinessActivity"));
				
				bean.setActing((String) rows.get("acting"));
				bean.setPrincipalName((String) rows.get("principleName"));
				bean.setPrincipalNo((String) rows.get("principleNo"));
				bean.setDomicile((String) rows.get("domicileCountry"));
				bean.setPrincipalrel((String) rows.get("principleRelation"));
				bean.setContactPerson((String) rows.get("contactPerson"));
				bean.setTeleFax((String) rows.get("teleFax"));
				bean.setEmail((String) rows.get("email"));
				
				bean.setReqCopiesId((String) rows.get("idCopies"));
				bean.setReqCopiesCon((String) rows.get("conCopies"));
				bean.setReqCopiesCR((String) rows.get("crCopies"));
				bean.setReqCopiesAP((String) rows.get("apCopies"));
				bean.setReqCopiesOC((String) rows.get("ocCopies"));
				bean.setReqCopiesDC((String) rows.get("dcCopies"));
				bean.setInformationNeeded((String) rows.get("informationNeeded"));
				bean.setRemarks((String) rows.get("remarks"));
				bean.setUserId(userDetails.getUserId());
			}
			
			fileList = jdbcTemplate.query(CustPayCodeQueryUtil.getFileList, new Object[] { customercode },new BeanPropertyRowMapper<>(CustPayCodeBean.class));
			bean.setFileList(fileList);
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public CustPayCodeResultBean update(CustPayCodeBean objBean) {
		// TODO Auto-generated method stub
		CustPayCodeResultBean rbean = new CustPayCodeResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean check = false;
		int oldCount = 0;
		try {
		
			if(objBean.getInformationNeeded() != null && objBean.getInformationNeeded() != "") {
				objBean.setRemarks(objBean.getRemarks()+"\n info needed - " + objBean.getInformationNeeded()+"\n");
				objBean.setInformationNeeded("");
			}
			
			int row = jdbcTemplate.update(CustPayCodeQueryUtil.updateTempData,objBean.getCustomerName(),objBean.getType(),objBean.getIsIndividual(),objBean.getIsCompany(),objBean.getIsPartnership(),objBean.getIsOthers()
					                                                       ,objBean.getAddress(),objBean.getTradeLicense(),objBean.getPurpose(),objBean.getLocation(),objBean.getIncorporationNo(),objBean.getVatGst(),objBean.getBusinessActivity()
					                                                       ,objBean.getActing(),objBean.getPrincipalName(),objBean.getPrincipalNo(),objBean.getDomicile(),objBean.getPrincipalrel(),objBean.getContactPerson(),objBean.getTeleFax(),objBean.getEmail()
					                                                       ,objBean.getReqCopiesId(),objBean.getReqCopiesCon(),objBean.getReqCopiesCR(),objBean.getReqCopiesAP(),objBean.getReqCopiesOC(),objBean.getReqCopiesDC(),userDetails.getUserId(),objBean.getRemarks(),objBean.getInformationNeeded(),objBean.getCustomerCode());
			
			List <Map<String,Object>> rowss = jdbcTemplate.queryForList(CustPayCodeQueryUtil.getMaxCount,objBean.getCustomerCode());
			for(Map count : rowss) {
				oldCount = (int) count.get("maxNo");
			}
			
			objBean.setOldCount(oldCount);
			
			if(row > 0) {
				rbean.setSuccess(true);
				rbean.setMessage("Updated Successfully!");
				rbean.setCustPayBean(objBean);
				//jdbcTemplate.update(CustPayCodeQueryUtil.DELETE_FILES, new Object[] { objBean.getCustomerCode()});
			}else {
				rbean.setSuccess(false);
				rbean.setMessage("Update UnSuccessful!");
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}

	@Override
	public CustPayCodeResultBean insertFiles(String customercode, String filename, String path,Integer refCode, String refId) {
		// TODO Auto-generated method stub
		CustPayCodeResultBean rbean = new CustPayCodeResultBean();
		try {
			
				jdbcTemplate.update(CustPayCodeQueryUtil.INSERT_FILES, new Object[] { customercode, filename,path,refCode,refId});
				
			
		}catch (Exception se) {
			se.printStackTrace();
		}
		return rbean;
	}

	@Override
	public boolean updateRequestDate(CustPayCodeBean objBean) {
		// TODO Auto-generated method stub
		boolean issuccess = false;
		try {
		 	int row = jdbcTemplate.update(CustPayCodeQueryUtil.updateReqDate, new Object[] { objBean.getRequestDate(),objBean.getStatus(),objBean.getCustomerCode() });
		 	
		 	if(row > 0) {
		 		issuccess = true;
		 	}else {
		 		issuccess = false;
		 	}
		 	
		 	
	}catch (Exception se) {
		se.printStackTrace();
	}
		return issuccess;
	}

	@Override
	public boolean updateAppRejDate(CustPayCodeBean objBean) {
		// TODO Auto-generated method stub
		boolean issuccess = false;
		int row = 0;
		try {

			if (objBean.getStatus().equalsIgnoreCase("Approved")) {
				
				row = jdbcTemplate.update(CustPayCodeQueryUtil.updateApproveDate,
						new Object[] { objBean.getApproveDate(), objBean.getApprovedBy(), objBean.getStatus(), objBean.getCustomerCode() });
				
			} else if (objBean.getStatus().equalsIgnoreCase("Rejected")) {
				
				row = jdbcTemplate.update(CustPayCodeQueryUtil.updateRejectDate,
						new Object[] { objBean.getRejDate(), objBean.getRejectedBy(), objBean.getStatus(), objBean.getCustomerCode() });
				
			}

			if (row > 0) {
				issuccess = true;
			} else {
				issuccess = false;
			}

		} catch (Exception se) {
			se.printStackTrace();
		}
		return issuccess;
	}

	@Override
	public boolean reqMoreInformation(CustPayCodeBean objBean) {
		// TODO Auto-generated method stub
		boolean issuccess = false;
		try {
		 	int row = jdbcTemplate.update(CustPayCodeQueryUtil.updateInfoNeeded, new Object[] { objBean.getInformationReq(),objBean.getStatus(),objBean.getCustomerCode() });
		 	
		 	if(row > 0) {
		 		issuccess = true;
		 	}else {
		 		issuccess = false;
		 	}
		 	
		 	
	}catch (Exception se) {
		se.printStackTrace();
	}
		return issuccess;
	}

	@Override
	public CustPayCodeResultBean delete(String customercode) {
		// TODO Auto-generated method stub
		CustPayCodeResultBean rbean = new CustPayCodeResultBean();
		try {
			
			jdbcTemplate.update(CustPayCodeQueryUtil.deleteFILES, new Object[] { customercode });
			jdbcTemplate.update(CustPayCodeQueryUtil.deleteTempData, new Object[] { customercode });
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}

	@Override
	public CustPayCodeResultBean deleteFiles(String file, String refCode, String customercode) {
		// TODO Auto-generated method stub
		CustPayCodeResultBean rbean = new CustPayCodeResultBean();
		int count = 0;
		try {
			List <Map<String,Object>> rowss = jdbcTemplate.queryForList(CustPayCodeQueryUtil.getFileCount,file,refCode,customercode);
			for(Map countss : rowss) {
				count = Integer.parseInt(String.valueOf((long) countss.get("count")));
			}
			
			if(count > 0) {
			jdbcTemplate.update(CustPayCodeQueryUtil.DELETE_FILES, new Object[] {file,refCode,customercode });
			rbean.setSuccess(true);
			}else {
				rbean.setSuccess(false);
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}

}
