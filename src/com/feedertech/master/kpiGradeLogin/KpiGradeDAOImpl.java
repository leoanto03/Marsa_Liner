package com.feedertech.master.kpiGradeLogin;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;
 
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
@Repository
@Transactional
public class KpiGradeDAOImpl implements KpiGradeDAO{
	 
		private final static Logger LOGGER = Logger.getLogger(KpiGradeDAOImpl.class);
	 
		@Autowired
		JdbcTemplate jdbcTemplate;
		@Autowired
		UserLogDAO userlogDao;
		@Autowired
		DataSource dataSource;
	 
		@Override
		public List<KpiGradeBean> getList() {
			// TODO Auto-generated method stub
			List<KpiGradeBean> list = new ArrayList<KpiGradeBean>();
	 
			
	 
			try {
				list = jdbcTemplate.query(KpiGradeQueryUtil.list,new BeanPropertyRowMapper<KpiGradeBean>(KpiGradeBean.class));
			}catch(Exception e) {
				e.printStackTrace();
				LOGGER.error("Error in getKPIList",e);
			}
			return list;
		}
	 
		@Override
		public KpiGradeBean getEdit(String id) {
			// TODO Auto-generated method stub
			KpiGradeBean bean = new KpiGradeBean();
			try {
				bean = jdbcTemplate.queryForObject(KpiGradeQueryUtil.edit,
						new BeanPropertyRowMapper<>(KpiGradeBean.class),id);
	 
						
			}catch(DataAccessException e) {
				e.printStackTrace();
				LOGGER.error("Error in getKPIList",e);
			}

			return bean;
		}
	 
	 
		
		@Override
		public List<SelectivityBean> getAction() {
		    List<SelectivityBean> dropdown = new ArrayList<>();
		    try {
		        dropdown = jdbcTemplate.query(KpiGradeQueryUtil.action_required, 
		                   new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return dropdown;
		}
	 
		@SuppressWarnings("unused")
		@Override
		public KpiGradeBean insert(KpiGradeBean bean) {
			// TODO Auto-generated method stub
			Boolean isSuccess = false;
			KpiGradeBean gradebean = new KpiGradeBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	 
			try {
				int cyclecount = jdbcTemplate.queryForObject(KpiGradeQueryUtil.check_cycle, 
	                    new Object[]{bean.getCycle()}, Integer.class);
				
				//count Kpi cycle with given cycle 
				if(cyclecount>0) {
					
					// check dulplicate
					int duplicatecount=jdbcTemplate.queryForObject(KpiGradeQueryUtil.check_duplicate, 
		                    new Object[]{bean.getScoreFrom(),bean.getScoreTo(),bean.getCycle()}, Integer.class);
					if(duplicatecount==0) {
					int toScore = jdbcTemplate.queryForObject(
						    KpiGradeQueryUtil.check_max,new Object[] {bean.getCycle(),bean.getScoreFrom(),bean.getScoreTo()},
						    Integer.class
						);
					if(toScore>0) {
						
						gradebean.setIsSuccess(false);
						gradebean.setMessage("Score From and Score To values for this Cycle should not overlap");	
					}
					else {
						
						String gradeId = jdbcTemplate.queryForObject(KpiGradeQueryUtil.grade_code, new Object[] {"G","G"},String.class);
						gradeId= "GI"+gradeId;
						bean.setGradeId(gradeId);
						int i = jdbcTemplate.update(KpiGradeQueryUtil.insert,new Object[] {
								bean.getGradeId(),bean.getScoreFrom(),bean.getScoreTo(),bean.getCycle(),
								bean.getInterpretation(),bean.getActionRequired(),bean.getStatus(),
								userDetails.getUserId()
	 
						});
						if(i>0) {
							isSuccess = true;
							gradebean.setIsSuccess(isSuccess);
							gradebean.setMessage("Saved Successfully!!..");
						}
					}
					
				}
					else {
						gradebean.setIsSuccess(false);
						gradebean.setMessage("A record with the same Score From and Score To for this Cycle already exists");
					
				}
	 
		 }
				// New cycle
				else {
					
						int flagGreater =0;
						int flagLesser =0;
						
						/*int maxCycle = jdbcTemplate.queryForObject(
							    KpiGradeQueryUtil.max_cycle,
							    Integer.class
							);*/
						
						int Cycle = bean.getCycle();
						//check both greater than and lesser than
						if(Cycle>1) {
							 List<Map<String, Object>> greater = jdbcTemplate.queryForList(KpiGradeQueryUtil.Greater_cycle,new Object[] {Cycle});
							
							 for (Map<String, Object> row : greater) {
								 boolean status = (Boolean) row.get("status");
								 if(status) {
									 gradebean.setIsSuccess(false);
							    	 gradebean.setMessage("A greater cycle is already active.");
							    	 flagGreater =1;
							    	 break;
								 }
							 }
							 if(flagGreater==0) {
								 List<Map<String, Object>> lesser = jdbcTemplate.queryForList(KpiGradeQueryUtil.Lesser_cycle,new Object[] {Cycle});

								 for (Map<String, Object> row : lesser) {
									 boolean status = (Boolean) row.get("status");
									 if(status) {
										 flagLesser =1;	 
									 }
								 } 
							 
								 if(flagLesser==1) {
									 int rowsUpdated = jdbcTemplate.update(
										        KpiGradeQueryUtil.status_deactivate
										);
									 String gradeId = jdbcTemplate.queryForObject(KpiGradeQueryUtil.grade_code, new Object[] {"G","G"},String.class);
										gradeId= "GI"+gradeId;
										bean.setGradeId(gradeId);
										int i = jdbcTemplate.update(KpiGradeQueryUtil.insert,new Object[] {
												bean.getGradeId(),bean.getScoreFrom(),bean.getScoreTo(),bean.getCycle(),
												bean.getInterpretation(),bean.getActionRequired(),bean.getStatus(),
												userDetails.getUserId()
						 
										});
										if(i>0) {
											isSuccess = true;
											gradebean.setIsSuccess(isSuccess);
											gradebean.setMessage("Saved Successfully!!..");
										}
								 }
								 else {
									 String gradeId = jdbcTemplate.queryForObject(KpiGradeQueryUtil.grade_code, new Object[] {"G","G"},String.class);
									 gradeId= "GI"+gradeId;
								     bean.setGradeId(gradeId);
										int i = jdbcTemplate.update(KpiGradeQueryUtil.insert,new Object[] {
												bean.getGradeId(),bean.getScoreFrom(),bean.getScoreTo(),bean.getCycle(),bean.getInterpretation(),
												bean.getActionRequired(),bean.getStatus(),
												userDetails.getUserId()
						 
										});
										if(i>0) {
											isSuccess = true;
											gradebean.setIsSuccess(isSuccess);
											gradebean.setMessage("Saved Successfully!!..");
										}
								 }
								 
							 }
							 
						}
						// cycle is 1 means check only greater than
						else {
							 List<Map<String, Object>> greater = jdbcTemplate.queryForList(KpiGradeQueryUtil.Greater_cycle,new Object[] {Cycle});
								
							 for (Map<String, Object> row : greater) {
								 boolean status = (Boolean) row.get("status");
								 if(status) {
									 gradebean.setIsSuccess(false);
							    	 gradebean.setMessage("A greater cycle is already active.");
							    	 flagGreater =1;
							    	 break;
								 }
							 }
							 if(flagGreater==0) {
								 
								 String gradeId = jdbcTemplate.queryForObject(KpiGradeQueryUtil.grade_code, new Object[] {"G","G"},String.class);
									gradeId= "GI"+gradeId;
									bean.setGradeId(gradeId);
									int i = jdbcTemplate.update(KpiGradeQueryUtil.insert,new Object[] {
											bean.getGradeId(),bean.getScoreFrom(),bean.getScoreTo(),bean.getCycle(),bean.getInterpretation(),bean.getActionRequired(),
											bean.getStatus(),
											userDetails.getUserId()
					 
									});
									if(i>0) {
										isSuccess = true;
										gradebean.setIsSuccess(isSuccess);
										gradebean.setMessage("Saved Successfully!!..");
									}
							 }
						}
					//}			

				}
			}catch(Exception e) {
				e.printStackTrace();
				isSuccess = false;
				gradebean.setIsSuccess(isSuccess);
			}
			return gradebean;
		}
		@Override
		public KpiGradeBean update(KpiGradeBean bean) {
			KpiGradeBean gradeBean = new KpiGradeBean();
		    Boolean isSuccess = false;
		    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	 
		    try {
		    	String id = bean.getGradeId();
		        if (id == null || id.isEmpty()) {
		        	gradeBean.setMessage("Error: GradeID is missing");
		            return gradeBean;
		        }
		        int cyclecount = jdbcTemplate.queryForObject(KpiGradeQueryUtil.update_cycle, 
	                    new Object[]{bean.getCycle()}, Integer.class);
				if(cyclecount>0) {
					
					int duplicatecount=jdbcTemplate.queryForObject(KpiGradeQueryUtil.update_duplicate, 
		                    new Object[]{bean.getScoreFrom(),bean.getScoreTo(),bean.getCycle(),id}, Integer.class);
					if(duplicatecount==0) {
					int toScore = jdbcTemplate.queryForObject(KpiGradeQueryUtil.update_max,new Object[] {bean.getCycle(),bean.getScoreTo(),bean.getScoreFrom(),id},
						    Integer.class);
					if(toScore>0) {
						gradeBean.setIsSuccess(false);
						gradeBean.setMessage("Score From and Score To values for this Cycle should not overlap");
//						if (maxScore == null) {
//						    maxScore = 0; // handle null case if table is empty
//						}
					}
					else {
						int rows = jdbcTemplate.update(KpiGradeQueryUtil.update, new Object[] {
								bean.getScoreFrom(),bean.getScoreTo(),bean.getCycle(), bean.getInterpretation(), bean.getActionRequired(),
					            userDetails.getUserId(),
					            bean.getStatus(),
					            id
					        });
					 if (rows > 0) {
				            isSuccess = true;
				            gradeBean.setIsSuccess(true);
				            gradeBean.setMessage("Updated Successfully!");
				        } 
					 else {
				        	gradeBean.setIsSuccess(false);
				        	gradeBean.setMessage("Update Failed!");
				        }
						
					}
	 
				}else {
					gradeBean.setIsSuccess(isSuccess);
					gradeBean.setMessage("A record with the same Score From and Score To for this Cycle already exists");
				}

	 
				}else {
					int flagGreater =0;
					int flagLesser =0;	
//					int maxcycle = jdbcTemplate.queryForObject(
//						    KpiGradeQueryUtil.max_cycle,
//						    Integer.class
//						);
					int Cycle = bean.getCycle();
					//check both greater than and lesser than
					if(Cycle>1) {
						
						 List<Map<String, Object>> greater = jdbcTemplate.queryForList(KpiGradeQueryUtil.Greater_cycle,new Object[] {Cycle});
							
						 for (Map<String, Object> row : greater) {
							 boolean status = (Boolean) row.get("status");
							 if(status) {
								 gradeBean.setIsSuccess(false);
								 gradeBean.setMessage("A greater cycle is already active.");
						    	 flagGreater =1;
						    	 break;
							 }
						 }
						 if(flagGreater==0) {
							 List<Map<String, Object>> lesser = jdbcTemplate.queryForList(KpiGradeQueryUtil.Lesser_cycle,new Object[] {Cycle});

							 for (Map<String, Object> row : lesser) {
								 boolean status = (Boolean) row.get("status");
								 if(status) {
									 flagLesser = 1;	 
								 }
								 
							 }
							 if(flagLesser==1) {
						
						int rowsupdated = jdbcTemplate.update(
						        KpiGradeQueryUtil.status_deactivate
						);
					
					int rows = jdbcTemplate.update(KpiGradeQueryUtil.update, new Object[] {
							bean.getScoreFrom(),bean.getScoreTo(),bean.getCycle(),bean.getInterpretation(),bean.getActionRequired(),
				            userDetails.getUserId(),
				            bean.getStatus(),
				            id
				        });
				 if (rows > 0) {
			            isSuccess = true;
			            gradeBean.setIsSuccess(true);
			            gradeBean.setMessage("Updated Successfully!");
			        } else {
			        	gradeBean.setIsSuccess(false);
			        	gradeBean.setMessage("Update Failed!");
			        }
							 }
							 
						 }
					}else {
						
						List<Map<String, Object>> greater = jdbcTemplate.queryForList(KpiGradeQueryUtil.Greater_cycle,new Object[] {Cycle});
						
						 for (Map<String, Object> row : greater) {
							 boolean status = (Boolean) row.get("status");
							 if(status) {
								 gradeBean.setIsSuccess(false);
								 gradeBean.setMessage("A greater cycle is already active.");
						    	 flagGreater =1;
						    	 break;
							 }
						 }
						 if(flagGreater==0) {
							 int rows = jdbcTemplate.update(KpiGradeQueryUtil.update, new Object[] {
										bean.getScoreFrom(),bean.getScoreTo(),bean.getCycle(),bean.getInterpretation(),bean.getActionRequired(),
							            userDetails.getUserId(),
							            bean.getStatus(),
							            id
							        });
							 if (rows > 0) {
						            isSuccess = true;
						            gradeBean.setIsSuccess(true);
						            gradeBean.setMessage("Updated Successfully!");
						        } else {
						        	gradeBean.setIsSuccess(false);
						        	gradeBean.setMessage("Update Failed!");
						        }
						 }
						
				     }
				}
				
		    }catch (DataAccessException e) {
		        e.printStackTrace();
		        gradeBean.setIsSuccess(false);
		        gradeBean.setMessage("Error during Update: " + e.getMessage());
		    }
	 
	  	    return gradeBean;
		}
	 
	 
		
	 
		@Override
		public boolean delete(String id) {
			// TODO Auto-generated method stub
			KpiGradeBean bean = new KpiGradeBean();
			boolean isDeleted = false;
			boolean isSuccess = true;
			try {
				jdbcTemplate.update(KpiGradeQueryUtil.delete,id);
				isDeleted = true;
			}catch(Exception e) {
				e.printStackTrace();
				isSuccess = false;
				bean.setIsSuccess(isSuccess);
			}
			return isDeleted;
		}


		
		@Override
		public boolean allow(String gradeId) {
			// TODO Auto-generated method stub
			
			boolean isSuccess = false;
			int allow = jdbcTemplate.queryForObject(
					KpiGradeQueryUtil.allow_edit,new Object[]{ gradeId },
			        Integer.class
			);
			if(allow==0) {
				isSuccess= true;
			}
			
			return isSuccess;
		}

		@Override
		public boolean firstEntry(int cycle) {
			// TODO Auto-generated method stub
			boolean isSuccess = false;
			int currentCycle;
			int allow = jdbcTemplate.queryForObject(
					KpiGradeQueryUtil.first_entry,
			        Integer.class
			);
			if(allow==0) {
				isSuccess= true;
				
			}else
			{
				currentCycle = jdbcTemplate.queryForObject(
						KpiGradeQueryUtil.first_entry_check,
				        Integer.class
				);
				if(cycle<currentCycle)
				{
					isSuccess= true;
					
				}else if (cycle == currentCycle)
				{
					isSuccess= true;
				}
				
			}
			
			return isSuccess;
		}
		
		
		@Override
		public boolean checkInactive(String gradeId) {
			// TODO Auto-generated method stub
			boolean isSuccess = false;
			int inActive = jdbcTemplate.queryForObject(
					KpiGradeQueryUtil.check_Inactive,new Object[]{ gradeId },
			        Integer.class
			);
			if(inActive>0) {
				isSuccess= true;
			}
			
			return isSuccess;
		}


}
