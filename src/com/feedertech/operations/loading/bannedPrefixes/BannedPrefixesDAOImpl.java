package com.feedertech.operations.loading.bannedPrefixes;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Repository
public class BannedPrefixesDAOImpl implements BannedPrefixesDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	private BannedPrefixesBean banPrefixes;

	@Override
	public BannedPrefixesBean add(BannedPrefixesBean banPrefixes) throws Exception {
		// TODO Auto-generated method stub
      String bpId = "";
      int w = 0;
      int i = 0;
      String banned = "";
		
		try {
			
//			 if(w < 1) {
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
			String pre[] = banPrefixes.getPrefixes().split(",");
			for(int j = 0; j < pre.length; j++) {
//				jdbcTemplate.queryForObject(BannedPrefixesQueryUtil.getDuplicate, new Object[] { pre[j] },Integer.class);
				int o = jdbcTemplate.queryForObject(BannedPrefixesQueryUtil.GETDATA, new Object[] {banPrefixes.getFromDate(), banPrefixes.getToDate() , pre[j] },Integer.class);
				i = i + o;
				if (i > 0) {
					banned = banned + ", " + pre[j];
				}
			}
			
			
			if (i == 0 ) {
				bpId = jdbcTemplate.queryForObject(BannedPrefixesQueryUtil.getDgIdAutoIncrement, String.class);
				jdbcTemplate.update(BannedPrefixesQueryUtil.add, bpId, banPrefixes.getFromDate(), banPrefixes.getToDate(), banPrefixes.getVesselCode());
			for(int k = 0; k < pre.length; k++) {						
				jdbcTemplate.update(BannedPrefixesQueryUtil.addPrefixes, bpId, pre[k].toString().toUpperCase());				
				banPrefixes.setSuccess(true);
			}
//			}
			}else {				
				banPrefixes.setSuccess(false);
				banPrefixes.setMessage(banned + "code already exisits in the system");
								
			}
			
		}catch (Exception e) {
				e.printStackTrace();
				
			}
		return banPrefixes;
	}

	@Override
	public List<BannedPrefixesBean> getlist(int limit, int offset) {
		// TODO Auto-generated method stub
        List <BannedPrefixesBean> list = new ArrayList<>();
		
		try {
			
			list = jdbcTemplate.query(BannedPrefixesQueryUtil.list , new BeanPropertyRowMapper<>(BannedPrefixesBean.class));

			try {
				auditLogDao.auditLogForInsertList("", "F3704", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public BannedPrefixesBean getEdit( String bpId) throws CustomException{
		// TODO Auto-generated method stub
		BannedPrefixesBean bean = new BannedPrefixesBean();
		//ArrayList pre = new ArrayList();
		String pId = "";
		try {
			pId = bpId;
			bean = jdbcTemplate.queryForObject(BannedPrefixesQueryUtil.Edit,  new Object[] {bpId}, new BeanPropertyRowMapper<>(BannedPrefixesBean.class));
            //pre = (ArrayList) jdbcTemplate.query(BannedPrefixesQueryUtil.Edit_prefixes,  new Object[] {pId}, new BeanPropertyRowMapper<>(BannedPrefixesBean.class));
            //bean.setbPrefixes(pre);
            
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public BannedPrefixesBean update(BannedPrefixesBean banPrefixes) {
		// TODO Auto-generated method stub
		BannedPrefixesBean bean = new BannedPrefixesBean();
		String getBpId = "";
		ArrayList<String> bPrefixes = new ArrayList<>();
		try {
			
			getBpId = banPrefixes.getBpId();
			
			
		    jdbcTemplate.update(BannedPrefixesQueryUtil.UPDATE ,banPrefixes.getFromDate(), banPrefixes.getToDate(), banPrefixes.getVesselCode(),getBpId);
		    if(banPrefixes.getPrefixes() != "" ) {
		    	
		    		String pre[] = banPrefixes.getPrefixes().split(",");
		    for(String prefix : pre) {
		        bPrefixes.add(prefix);	   
		    }
		    jdbcTemplate.update(BannedPrefixesQueryUtil.delete_prefixes,getBpId);
		    savePreifxes(banPrefixes,bPrefixes);
		    } 
		}
		catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		
		return bean;
	}

	private boolean savePreifxes(BannedPrefixesBean banPrefixes, ArrayList bPrefixes) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		try {
			for(int y = 0 ; y < bPrefixes.size(); y++) {
				String banPrefix = (String) bPrefixes.get(y);
				int iSave =  jdbcTemplate.update(BannedPrefixesQueryUtil.UPDATE_prefixes ,new Object[] {banPrefixes.getBpId(),banPrefix.toUpperCase()});
				if(iSave > 0) {
					isSuccess = true;
				}
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
		
	}

	@Override
	public boolean delete(String bpId) {
		// TODO Auto-generated method stub
		boolean isdeleted = false;
		
		
		try {
			
			jdbcTemplate.update(BannedPrefixesQueryUtil.delete, bpId);
			jdbcTemplate.update(BannedPrefixesQueryUtil.delete_prefixes, bpId);
			
			isdeleted = true;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return isdeleted;
	}

}
