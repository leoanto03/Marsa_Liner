package com.feedertech.finance.transaction.slotswapaccount;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDAO;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherResultBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class slotswapaccountDaoImpl implements slotswapaccountDao{
	
	
	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	JournalVoucherDAO objJournalVoucherDAO;

	@Override
	public slotswapaccountBean SerialCode() {
		
		slotswapaccountBean bean = new slotswapaccountBean();
		String count = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			count = jdbcTemplate.queryForObject(slotswapaccountQueryUtil.count,String.class);
			bean.setSerialCode(count);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;	
	}

	@Override
	public slotswapaccountResultBean selectivity() throws Exception {
		
		List<SelectivityBean> selectivity = new ArrayList<SelectivityBean>();
		slotswapaccountResultBean resultbean = new slotswapaccountResultBean();
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			selectivity = jdbcTemplate.query(slotswapaccountQueryUtil.sector, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			resultbean.setSelectivitybean(selectivity);
			
			
		}catch(Exception e){
			e.printStackTrace();
		}		
		
		return resultbean;
	}

	@Override
	public slotswapaccountResultBean selectivity1(String newid) throws Exception {
		
		slotswapaccountResultBean resultbean = new slotswapaccountResultBean();
	    List<slotswapaccountBean> bean = new ArrayList<slotswapaccountBean>();
	    try{
	    	JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	    	bean = jdbcTemplate.query(slotswapaccountQueryUtil.voyageList, new Object[] { newid }, new BeanPropertyRowMapper<slotswapaccountBean>(slotswapaccountBean.class));
	    	resultbean.setListbean(bean);
	    }catch(Exception e){
	    	e.printStackTrace();
	    }
		
		return resultbean;
	}

	@Override
	public slotswapaccountResultBean save(slotswapaccountBean save) throws Exception {
		slotswapaccountResultBean rbean=new slotswapaccountResultBean();
		JournalVoucherResultBean jbean =new JournalVoucherResultBean();
		JournalVoucherBean journalBean = new JournalVoucherBean();
		JournalVoucherDTO dto = new JournalVoucherDTO();
		List<JournalVoucherBean> list = new ArrayList<JournalVoucherBean>();
		
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/YYYY");
		Date date = new Date();
		System.out.println(dateFormat.format(date));
		 
		try{
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);	
			
			String slotno = jdbcTemplate.queryForObject(slotswapaccountQueryUtil.save1, new Object[] {save.getSwapaName(),save.getSwapaoperatorName(),save.getSwapbName(),save.getSwapboperatorName(),userDetails.getUserId(),Integer.parseInt(save.getStatusName())},String.class);
			String serviceacompany =userDetails.getCompanyCode();
			String servicebcompany =userDetails.getCompanyCode();
			try{
			  serviceacompany = jdbcTemplate.queryForObject(slotswapaccountQueryUtil.SERVICE_COMPANY, new Object[] {save.getSwapaName()}, String.class);
			}catch(Exception e){
				
			}
			try{
				servicebcompany = jdbcTemplate.queryForObject(slotswapaccountQueryUtil.SERVICE_COMPANY, new Object[] {save.getSwapbName()}, String.class);
				}catch(Exception e){
					
				} 
			int slno=1;
				List<slotswapaccountdetail> beanDeatil = save.getSlotswapaccountList();
				if(beanDeatil.size() > 0){
					for(int x=0;x< beanDeatil.size();x++){
						
						
						String slotno1 = jdbcTemplate.queryForObject(slotswapaccountQueryUtil.save2, new Object[] {beanDeatil.get(x).getAvessel(),beanDeatil.get(x).getAvoyage(),beanDeatil.get(x).getAswapwe(),beanDeatil.get(x).getAstexus(),beanDeatil.get(x).getAnationalapp(),beanDeatil.get(x).getWeekselect(),beanDeatil.get(x).getRemarks(),slotno},String.class);
					
						if(Integer.parseInt(save.getStatusName()) == 1){
							//Debit
							journalBean = new JournalVoucherBean();	
							journalBean.setAccountCode("50000004");
							journalBean.setCurrency("USD");
							journalBean.setExchangeRate(1);
							double debit=Double.parseDouble(beanDeatil.get(x).getAnationalapp());
							journalBean.setTcDebitAmount(debit);		
							journalBean.setTcCreditAmount(0);
							journalBean.setBcDebitAmount(debit);
							journalBean.setBcCreditAmount(0);
							journalBean.setSectorCode(save.getSwapaoperatorName());
							journalBean.setVoyageCode(beanDeatil.get(x).getAvoyage());
							journalBean.setVesselCode(beanDeatil.get(x).getAvessel());
							journalBean.setNarration("Slot Swap Accounting -" + beanDeatil.get(x).getAvoyage());
							journalBean.setSlNo(slno++);				
							journalBean.setCompanyCode(serviceacompany);			
							list.add(journalBean);	
							
						}
						
						List<slotswapinbList> weightslab = beanDeatil.get(x).getWeightslab();
						
						for(int y=0;y< weightslab.size();y++){
							  jdbcTemplate.update(slotswapaccountQueryUtil.save3, new Object[] {weightslab.get(y).getBvessel(),weightslab.get(y).getBvoyage(),
									weightslab.get(y).getBswapbwe(),weightslab.get(y).getBstexusb(),weightslab.get(y).getBnationalapp(),weightslab.get(y).getRemarks(),slotno1});
							  
							  if(Integer.parseInt(save.getStatusName()) == 1){
									//Credit
									journalBean = new JournalVoucherBean();	
									journalBean.setAccountCode("40000009");
									journalBean.setCurrency("USD");
									journalBean.setExchangeRate(1);
									double credit=Double.parseDouble(weightslab.get(y).getBnationalapp());			
									journalBean.setTcDebitAmount(0);	
									journalBean.setTcCreditAmount(credit);
									journalBean.setBcDebitAmount(0);
									journalBean.setBcCreditAmount(credit);
									journalBean.setSectorCode(save.getSwapboperatorName());			
									journalBean.setVoyageCode(weightslab.get(y).getBvoyage());
									journalBean.setVesselCode(weightslab.get(y).getBvessel());
									journalBean.setNarration("Slot Swap Accounting -" + weightslab.get(y).getBvoyage());
									journalBean.setSlNo(slno++);									
									dto.setDataOfIssue(dateFormat.format(date).toString());
									journalBean.setCompanyCode(servicebcompany);
									dto.setNarration("Slot Swap Accounting -" + weightslab.get(y).getBvoyage());
									list.add(journalBean);
								}
								UserLog userLog = userlogDao.userLogForInsert(weightslab.get(y), slotno1+"---"+slotno , userDetails.getUserId());
								auditLogDao.auditLogForInsert(weightslab.get(y),userLog, null);
						}
				 		
						
						UserLog userLog = userlogDao.userLogForInsert(beanDeatil.get(x), slotno1+"---"+slotno , userDetails.getUserId());
						 auditLogDao.auditLogForInsert(beanDeatil.get(x), userLog, null);
						
					}
					 if(Integer.parseInt(save.getStatusName()) == 1){
					dto.setDataOfIssue(dateFormat.format(date).toString());				 
					dto.setNarration("Slot Swap Accounting ");
					dto.setTables(list);
					jbean = objJournalVoucherDAO.saveJournalVoucherData(dto, userDetails.getUserId());
					jdbcTemplate.update(slotswapaccountQueryUtil.UPDATE_JV, new Object[] {jbean.getJournalNo(),Integer.parseInt(slotno)});
					 }
				}
				
				UserLog userLog = userlogDao.userLogForInsert(save, slotno , userDetails.getUserId());
				 auditLogDao.auditLogForInsert(save, userLog, null);				
				 rbean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
			rbean.setSuccess(false);
		}
		
		return rbean;
	}

	@Override
	public boolean update(slotswapaccountBean update) throws Exception {
		boolean issucces = false;
		int i,j,k,l,value3,value1,value4,value5=0;		
		JournalVoucherResultBean jbean =new JournalVoucherResultBean();
		JournalVoucherBean journalBean = new JournalVoucherBean();
		JournalVoucherDTO dto = new JournalVoucherDTO();
		List<JournalVoucherBean> list = new ArrayList<JournalVoucherBean>();
		List<String> keyid = new ArrayList<String>();
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/YYYY");
		Date date = new Date();
	
		try{
			slotswapaccountResultBean resultbean = edit1(update.getRowId());
			slotswapaccountBean oldbean = resultbean.getNormalbean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);	
			
			//delete	
			i = jdbcTemplate.update(slotswapaccountQueryUtil.update1,new Object[] {update.getSwapaName(),update.getSwapaoperatorName(),update.getSwapbName(),update.getSwapboperatorName(),userDetails.getUserId(),Integer.parseInt(update.getStatusName()),update.getRowId()});
			
			String serviceacompany =userDetails.getCompanyCode();
			String servicebcompany =userDetails.getCompanyCode();
			try{
			  serviceacompany = jdbcTemplate.queryForObject(slotswapaccountQueryUtil.SERVICE_COMPANY, new Object[] {update.getSwapaName()}, String.class);
			}catch(Exception e){
				
			}
			try{
				servicebcompany = jdbcTemplate.queryForObject(slotswapaccountQueryUtil.SERVICE_COMPANY, new Object[] {update.getSwapbName()}, String.class);
				}catch(Exception e){
					
				}
			
			
			Integer count = jdbcTemplate.queryForObject(slotswapaccountQueryUtil.select2,new Object[] {String.valueOf(update.getRowId())},Integer.class);
			
			for(int s=0;s<count;s++){
				keyid = jdbcTemplate.queryForList(slotswapaccountQueryUtil.select3,new Object[] {String.valueOf(update.getRowId())},(String.class));
			}
			
			
			 
			 
			 j= jdbcTemplate.update(slotswapaccountQueryUtil.delete2,String.valueOf(update.getRowId()));
			
			for(int p=0;p<keyid.size();p++){
				
				value3 = jdbcTemplate.update(slotswapaccountQueryUtil.delete3,keyid.get(p));
			}
			
			
			int slno=1;
			List<slotswapaccountdetail> beanDeatil = update.getSlotswapaccountList();
			for(int x=0;x< beanDeatil.size();x++){
				
				
				String slotno1 = jdbcTemplate.queryForObject(slotswapaccountQueryUtil.save2, new Object[] {beanDeatil.get(x).getAvessel(),beanDeatil.get(x).getAvoyage(),beanDeatil.get(x).getAswapwe(),beanDeatil.get(x).getAstexus(),beanDeatil.get(x).getAnationalapp(),beanDeatil.get(x).getWeekselect(),beanDeatil.get(x).getRemarks(),update.getRowId()},String.class);
			
				if(Integer.parseInt(update.getStatusName()) == 1){
					//Debit
					journalBean = new JournalVoucherBean();	
					journalBean.setAccountCode("50000004");
					journalBean.setCurrency("USD");
					journalBean.setExchangeRate(1);
					double debit=Double.parseDouble(beanDeatil.get(x).getAnationalapp());
					journalBean.setTcDebitAmount(debit);		
					journalBean.setTcCreditAmount(0);
					journalBean.setBcDebitAmount(debit);
					journalBean.setBcCreditAmount(0);
					journalBean.setSectorCode(update.getSwapaoperatorName());
					journalBean.setVoyageCode(beanDeatil.get(x).getAvoyage());
					journalBean.setVesselCode(beanDeatil.get(x).getAvessel());
					journalBean.setNarration("Slot Swap Accounting -" + beanDeatil.get(x).getAvoyage());
					journalBean.setSlNo(slno++);				
					journalBean.setCompanyCode(serviceacompany);			
					list.add(journalBean);	
					
				}
				
				List<slotswapinbList> weightslab = beanDeatil.get(x).getWeightslab();
				
				for(int y=0;y< weightslab.size();y++){
					  jdbcTemplate.update(slotswapaccountQueryUtil.save3, new Object[] {weightslab.get(y).getBvessel(),weightslab.get(y).getBvoyage(),
							weightslab.get(y).getBswapbwe(),weightslab.get(y).getBstexusb(),weightslab.get(y).getBnationalapp(),weightslab.get(y).getRemarks(),slotno1});
					  
					  if(Integer.parseInt(update.getStatusName()) == 1){
							//Credit
							journalBean = new JournalVoucherBean();	
							journalBean.setAccountCode("40000009");
							journalBean.setCurrency("USD");
							journalBean.setExchangeRate(1);
							double credit=Double.parseDouble(weightslab.get(y).getBnationalapp());			
							journalBean.setTcDebitAmount(0);	
							journalBean.setTcCreditAmount(credit);
							journalBean.setBcDebitAmount(0);
							journalBean.setBcCreditAmount(credit);
							journalBean.setSectorCode(update.getSwapboperatorName());			
							journalBean.setVoyageCode(weightslab.get(y).getBvoyage());
							journalBean.setVesselCode(weightslab.get(y).getBvessel());
							journalBean.setNarration("Slot Swap Accounting -" + weightslab.get(y).getBvoyage());
							journalBean.setSlNo(slno++);									
							dto.setDataOfIssue(dateFormat.format(date).toString());
							journalBean.setCompanyCode(servicebcompany);
							dto.setNarration("Slot Swap Accounting -" + weightslab.get(y).getBvoyage());
							list.add(journalBean);
						}
						UserLog userLog = userlogDao.userLogForInsert(weightslab.get(y), slotno1+"---"+update.getRowId() , userDetails.getUserId());
						auditLogDao.auditLogForInsert(weightslab.get(y),userLog, null);
				}
		 		
				
				UserLog userLog = userlogDao.userLogForInsert(beanDeatil.get(x), slotno1+"---"+update.getRowId() , userDetails.getUserId());
				 auditLogDao.auditLogForInsert(beanDeatil.get(x), userLog, null);
				 
				 
				
			}
			 if(Integer.parseInt(update.getStatusName()) == 1){
					dto.setDataOfIssue(dateFormat.format(date).toString());				 
					dto.setNarration("Slot Swap Accounting ");
					dto.setTables(list);
					jbean = objJournalVoucherDAO.saveJournalVoucherData(dto, userDetails.getUserId());
					jdbcTemplate.update(slotswapaccountQueryUtil.UPDATE_JV, new Object[] {jbean.getJournalNo(),update.getRowId()});
					 }
		 
			issucces = true;
			UserLog userLog = userlogDao.userLogForUpdate(oldbean, update, String.valueOf(update.getRowId()), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldbean, update, userLog, null);
			issucces = true;
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return issucces;
	}

	@Override
	public List<slotswapaccountBean> getList() {
		List<slotswapaccountBean> list = new ArrayList<slotswapaccountBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			list = jdbcTemplate.query(slotswapaccountQueryUtil.List,new BeanPropertyRowMapper<slotswapaccountBean>(slotswapaccountBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public int delete(String rowid) throws Exception {
		
		
		int value1 =0;		
		int value3 =0;
		int i,j= 0;	
		List<String> keyid = new ArrayList<String>();
		try{	
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			slotswapaccountResultBean resultbean = edit1(Integer.parseInt(rowid));
			slotswapaccountBean deletebean = resultbean.getNormalbean();
			
			value1 = jdbcTemplate.update(slotswapaccountQueryUtil.delete1,Integer.parseInt(rowid));
			Integer count = jdbcTemplate.queryForObject(slotswapaccountQueryUtil.select2,new Object[] {rowid},Integer.class);
			
			for(int k=0;k<count;k++){
				keyid = jdbcTemplate.queryForList(slotswapaccountQueryUtil.select3,new Object[] {rowid},(String.class));
			}
			

			 j= jdbcTemplate.update(slotswapaccountQueryUtil.delete2,rowid);
			
			for(int p=0;p<keyid.size();p++){
				
				value3 = jdbcTemplate.update(slotswapaccountQueryUtil.delete3,keyid.get(p));
			}
			UserLog userLog = userlogDao.userLogForDelete(deletebean, String.valueOf(value1), userDetails.getUserId());
			auditLogDao.auditLogForDelete(deletebean, userLog, null);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return value1;
	}

	@Override
	public slotswapaccountBean edit(int rowid) throws Exception {
		slotswapaccountBean editbean = new slotswapaccountBean();		
		
		try{
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Object[] params = new Object[] { rowid };
			editbean = jdbcTemplate.queryForObject(slotswapaccountQueryUtil.edit,new Object[]{rowid}, new BeanPropertyRowMapper<slotswapaccountBean>(slotswapaccountBean.class));
							
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return editbean;
	}

	@Override
	public slotswapaccountResultBean sectorA(String newid) throws Exception {
		
		slotswapaccountResultBean resultbean = new slotswapaccountResultBean();
	    List<slotswapaccountBean> bean = new ArrayList<slotswapaccountBean>();
	    try{
	    	JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	    	bean = jdbcTemplate.query(slotswapaccountQueryUtil.Operator, new Object[] { newid }, new BeanPropertyRowMapper<slotswapaccountBean>(slotswapaccountBean.class));
	    	resultbean.setListbean(bean);
	    }catch(Exception e){
	    	e.printStackTrace();
	    }
		
		return resultbean;
	}

	@Override
	public slotswapaccountResultBean sectorB(String newid) throws Exception {
		
		slotswapaccountResultBean resultbean = new slotswapaccountResultBean();
	    List<slotswapaccountBean> bean = new ArrayList<slotswapaccountBean>();
	    try{
	    	JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	    	bean = jdbcTemplate.query(slotswapaccountQueryUtil.Vessel, new Object[] { newid }, new BeanPropertyRowMapper<slotswapaccountBean>(slotswapaccountBean.class));
	    	resultbean.setListbean(bean);
	    }catch(Exception e){
	    	e.printStackTrace();
	    }
		
		return resultbean;
	}

	@Override
	public slotswapaccountResultBean edit1(int rowid) throws Exception {
		
		slotswapaccountResultBean resultBean = new slotswapaccountResultBean();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		slotswapaccountBean bean = new slotswapaccountBean();
		slotswapaccountdetail detailedbean = new slotswapaccountdetail();
		 List<slotswapaccountBean> listBean = new ArrayList<slotswapaccountBean>();
		 List<slotswapaccountdetail> listBean1 = new ArrayList<slotswapaccountdetail>(); 
		 List<slotswapinbList> listBean2 = new ArrayList<slotswapinbList>(); 
		
		 List<slotswapinbList> listBean4 = new ArrayList<slotswapinbList>(); 
		
		try{
			bean = jdbcTemplate.queryForObject(slotswapaccountQueryUtil.edit1,new Object[]{rowid}, new BeanPropertyRowMapper<slotswapaccountBean>(slotswapaccountBean.class));
			
			listBean1 = jdbcTemplate.query(slotswapaccountQueryUtil.edit2,new Object[]{String.valueOf(rowid)},new BeanPropertyRowMapper<slotswapaccountdetail>(slotswapaccountdetail.class));
			
			
			for(int i = 0 ;i< listBean1.size();i++){
				
				 List<slotswapinbList> listBean3 = new ArrayList<slotswapinbList>(); 
					listBean2 = jdbcTemplate.query(slotswapaccountQueryUtil.edit3,new Object[]{String.valueOf(listBean1.get(i).getInid())},
							new BeanPropertyRowMapper<slotswapinbList>(slotswapinbList.class));
					
									
					for(int j = 0 ;j< listBean2.size();j++){	
						slotswapinbList sbean=new slotswapinbList();
					 
						sbean.setBvessel(listBean2.get(j).getInbvessel());
						sbean.setBvoyage(listBean2.get(j).getInbvoyage());
						sbean.setBswapbwe(listBean2.get(j).getInbswapwe());
						sbean.setBstexusb(listBean2.get(j).getInbstexus());
						sbean.setBnationalapp(listBean2.get(j).getInbnationalapp());
						sbean.setRemarks(listBean2.get(j).getRemarks());
					 
					    listBean3.add(sbean);
					 	
					}
					listBean1.get(i).setWeightslab(listBean3);
					
					bean.setSlotswapaccountList(listBean1);
				 
				
			}
			
			
			
			
			
			resultBean.setNormalbean(bean);
			resultBean.setSuccess(true);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		
		return resultBean;
	}	
	
	
	
	
	
	

}
