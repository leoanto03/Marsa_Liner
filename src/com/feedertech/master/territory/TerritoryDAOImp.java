package com.feedertech.master.territory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
//import com.feedertech.master.template.TemplateBean;
import com.feedertech.master.user.UserDetail;



@Repository
@Transactional
public class TerritoryDAOImp implements TerritoryDAO {

	private final static Logger LOGGER = LoggerFactory.getLogger(TerritoryDAOImp.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public TerritoryResultBean insertTerritory(TerritoryBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			
			/*String locationCode= jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY,
					                     new Object[] { bean.getLocation() }, String.class);
			
			String terrCode= jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_CODE,
                    new Object[] { locationCode,locationCode,bean.getLocation()}, String.class);*/
			
			int terrpersoncount = jdbcTemplate.queryForObject(TerritoryQueryUtil.COUNT_TERRITORY_SALES_PERSON,
					new Object[] { bean.getTerritoryPerson(),bean.getRegion(),bean.getCountry() }, Integer.class);
			
			if(terrpersoncount==0) {

			int count = jdbcTemplate.queryForObject(TerritoryQueryUtil.COUNT_TERRITORY,
					new Object[] { bean.getTerritoryCode() }, Integer.class);

			if (count == 0) {
				int i = jdbcTemplate.update(TerritoryQueryUtil.INSERT,
						new Object[] {  bean.getTerritoryCode(), bean.getRegion(), bean.getDescription(),
								bean.getTerritoryHead(), bean.getTerritoryPerson(), bean.getCountry(), bean.getLocation(),userDetails.getUserId(), bean.getLocationCategory()});
				userlogDao.userLogForInsert(bean, bean.getTerritoryCode() + "", userDetails.getUserId());
				resultBean.setSuccess(true);
			} else {
				resultBean.setSuccess(false);
				resultBean.setMessage("Territoy Code " + bean.getTerritoryCode() + " is already Exits");
			}
			}else {
				resultBean.setSuccess(false);
				resultBean.setMessage("Territoy Code " + bean.getTerritoryCode() + " is already Exits for Sales Person  " + bean.getTerritoryPerson() + ".Kindly edit the existing territory to include location.");
			}

		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			//resultBean.setMessage(e.getMessage());
			String error  = String.valueOf(ExceptionUtils.getRootCauseMessage(e));
			
			if(error.contains("terr_person_ukey")) {
				
				resultBean.setMessage(bean.getTerritoryPerson() + " The  Given Territory Sales Person Already Exists. Please Choose another.");
			}
			else {
				resultBean.setMessage(error);
			}
		}
		// TODO Auto-generated method stub
		return resultBean;
	}

	@Override
	public TerritoryResultBean getList(TerritoryBean bean) {
		TerritoryResultBean resultbean = new TerritoryResultBean();
		List<TerritoryBean> list = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		Boolean salePers =  false;
		Boolean saHead =  false;
		Boolean regionHed =  false;
		Boolean bothRegSal =  false;



		try {
			
            if(bean.getPropCode().equalsIgnoreCase("A")) {
				
				list = jdbcTemplate.query(TerritoryQueryUtil.LIST_FOR_AGENT_LOC(bean),
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
			}
			else if(bean.getPropCode().equalsIgnoreCase("M")) {
				
				list = jdbcTemplate.query(TerritoryQueryUtil.LIST_FOR_Country(bean),
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
			}
			else if(bean.getPropCode().equalsIgnoreCase("V")) {
				
				list = jdbcTemplate.query(TerritoryQueryUtil.LIST_FOR_REGION(bean),
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
			}
			else {
				list = jdbcTemplate.query(TerritoryQueryUtil.LIST(bean),
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
			}
                
				
				
			
			resultbean.setList(list);
			resultbean.setSaHead(saHead);
			resultbean.setSalesPer(salePers);
			resultbean.setRegionHed(regionHed);
			resultbean.setBothRegSal(bothRegSal);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		// TODO Auto-generated method stub
		return resultbean;
	}

	@Override
	public TerritoryResultBean edit(String territoryCode) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		TerritoryBean bean = new TerritoryBean();
		try {
			bean = jdbcTemplate.queryForObject(TerritoryQueryUtil.EDIT, new Object[] { territoryCode },
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
			resultBean.setBean(bean);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage(e.getMessage());

		}
		// TODO Auto-generated method stub
		return resultBean;
	}

	@Override
	public TerritoryResultBean delete(String territoryCode) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		Integer terrPersonCheck =0;
		try {
			TerritoryBean bean = new TerritoryBean();
			bean.setTableName("employee_master");
			bean.setFormCode("F6249");
			
			terrPersonCheck=jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TerrOutlook_Count,new Object[] { territoryCode }, Integer.class);
			
			if(terrPersonCheck>0) {
				
				jdbcTemplate.update(TerritoryQueryUtil.UPDATE_ISACTIVE, new Object[] {territoryCode});
	
			}else {
				
				jdbcTemplate.update(TerritoryQueryUtil.DELETE, new Object[] { territoryCode });
			}
			
			//jdbcTemplate.update(TerritoryQueryUtil.DELETE, new Object[] { territoryCode });
			userlogDao.userLogForDelete(bean, territoryCode + "", userDetails.getUserId());
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage(e.getMessage());
		}
		// TODO Auto-generated method stub
		return resultBean;
	}

	@Override
	public TerritoryResultBean delete1(String territoryPerson, String territoryCode) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			TerritoryBean bean = new TerritoryBean();
			
			Integer count = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_COUNT,new Object[] { territoryPerson, territoryCode }, Integer.class);
			
			resultBean.setCount(count);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage(e.getMessage());
		}
		// TODO Auto-generated method stub
		return resultBean;
	}
	@Override
	public TerritoryResultBean update(TerritoryBean bean) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		TerritoryBean rBean = new TerritoryBean();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			resultBean = edit(bean.getTerritoryCode());

  
			if (!resultBean.getBean().getTerritoryPerson().equalsIgnoreCase(bean.getTerritoryPerson())) {
				
				Integer count = jdbcTemplate.queryForObject(TerritoryQueryUtil.CHECK_SALESPERSON,new Object[] { bean.getTerritoryPerson()  }, Integer.class);

				if (count==0) {
					
					int i  = jdbcTemplate.update(TerritoryQueryUtil.UPDATE_SALEPERS, new Object[] {  bean.getTerritoryPerson(),bean.getTerritoryCode()  });
  				}
				else {
					resultBean.setMessage("The selected Sales Person has already been allotted with a Territory ");
					resultBean.setSuccess(false);
					return resultBean;
				}
			
			
			}
			
			
			
			 
			int i = jdbcTemplate.update(TerritoryQueryUtil.UPDATE,
					new Object[] { bean.getRegion(), bean.getDescription(), bean.getTerritoryHead(),
							bean.getTerritoryPerson(), bean.getCountry(), bean.getLocation(), userDetails.getUserId(),bean.getLocationCategory(),
							bean.getTerritoryCode() });
			userlogDao.userLogForUpdate(resultBean.getBean(), bean, bean.getTerritoryCode() + "",
					userDetails.getUserId());
			resultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage(e.getMessage());
			resultBean.setSuccess(false);
		}

		return resultBean;
	}

	@Override
	public TerritoryResultBean changesalesperson(TerritoryBean bean) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			String locationcode = "";
			
			locationcode = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_LOCATION_CODE, new Object[] { bean.getTerritoryCode() },String.class);
		 
			String terriCode = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRI_CODE, new Object[] { bean.getSalespersonTo(), locationcode },String.class);

	        for (TerritoryBean obj : bean.getCustomerList()) {
	        	
	        	   int j =jdbcTemplate.update(TerritoryQueryUtil.UPDATE_SALES_PRESON_CUSTOMER,
	   			new Object[] { bean.getSalespersonTo(), terriCode, obj.getCustomerCode() });
	        	
	        }
	         
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage(e.getMessage());
		}
		return resultBean;
	}

	@Override
	public List<TerritoryBean> getTerritoryList(String territoryHead) {
		List<TerritoryBean> list = new ArrayList<>();

		try {
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_TERRITORY_LIST, new Object[] { territoryHead },
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<TerritoryBean> getTerritoryHead(String region) {
		List<TerritoryBean> list = new ArrayList<>();

		try {
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_TERRITORYHEAD_LIST, new Object[] { region },
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		} catch (Exception e) {  
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<TerritoryBean> getTerritorySales(String territoryCode) {
		List<TerritoryBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_TERRITORYSALES_LIST, new Object[] { territoryCode },
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<TerritoryBean> getSalesPerson(String salesPerson,String year,String month,String territoryCode,String type,String location) {
		List<TerritoryBean> list = new ArrayList<>();
		List<TerritoryBean> inactiveCustList = new ArrayList<>();
		
		try {
		 
			
			
			String country =  jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_CNTRY,new Object[] { territoryCode }, String.class);
			
			if(location.equals("undefined")) {
				 location =  jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_LOCATION,new Object[] { territoryCode }, String.class);
			}
			
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST(salesPerson,year,month,country,type,location),
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
			
			System.out.println(territoryCode);
			System.out.println(salesPerson);
			System.out.println(year);
			System.out.println(month);
			System.out.println(country);
			System.out.println(type);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
	@Override
	public List<TerritoryBean> getSalesPersonInactiveCust(String salesPerson,String year,String month,String territoryCode,String type) {
		List<TerritoryBean> list = new ArrayList<>();
		
		try {
		 
			String country =  jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_CNTRY,new Object[] { territoryCode }, String.class);
			
			
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_INACTIVE_LIST(salesPerson,year,month,country,type),
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SelectivityBean> countryList(String region) {
		List<SelectivityBean> countryList = new ArrayList<>();
		try {
			if (region.equals("ALL")) {
				countryList = jdbcTemplate.query(TerritoryQueryUtil.GET_COUNTRY_LIST, new Object[] { region },
						new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			} else {
				countryList = jdbcTemplate.query(TerritoryQueryUtil.GET_COUNTRY_LIST_REGION, new Object[] { region },
						new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			}
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return countryList;

	}

	@Override
	public List<SelectivityBean> territoryList(String country) {
		List<SelectivityBean> territoryList = new ArrayList<>();
		try {
			String territoyQuery = "select territory_code as id,territory_code as text from territory  where country_code = '"
					+ country + "' and is_active=true  order by territory_code";
			//System.out.println("territoyQuery : " + territoyQuery);
			territoryList = jdbcTemplate.query(territoyQuery, new Object[] {},
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return territoryList;

	}
	
	

	@Override
	public TerritoryResultBean meetingDetails(String customerCode) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
//			List<TemplateBean> meetingDetails = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_MEETING_DETAILS,
//					new Object[] { customerCode }, new BeanPropertyRowMapper<TemplateBean>(TemplateBean.class));
			//resultBean.setMeetingDetails(meetingDetails);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	@Override
	public TerritoryResultBean getTerritoryCode(String location) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			
			String loco= jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_LAST_LOCO,
                    new Object[] { location }, String.class);
			
			String locationCode= jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY,
                    new Object[] { loco }, String.class);

            String terrCode= jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_CODE,
                    new Object[] { locationCode,locationCode,loco}, String.class);
            
            resultBean.setTerriCode(terrCode);
                  
                  
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	@Override
	public TerritoryResultBean getLocationCategory(String location) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			
			int loccategcount =0;
			
			loccategcount = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_LOCATION_CATEGORY_COUNT,
                    new Object[] { location}, Integer.class);
			
			if(loccategcount>0) {
				
				
				  String locCategoryCode= jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_LOCATION_CATEGORY,
		                    new Object[] { location}, String.class);
		            
		            resultBean.setLocationCategoryNew(locCategoryCode);
			}

          
                  
                  
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public TerritoryResultBean salesPersonlist() {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			List<SelectivityBean> salespersonList = jdbcTemplate.query(TerritoryQueryUtil.GET_SALES_PERSON(),
					new Object[] {}, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			
			List<SelectivityBean> salespersonOld = jdbcTemplate.query(TerritoryQueryUtil.GET_SALES_PERSON_OLD(),
					new Object[] {}, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));			
		
			List<SelectivityBean> salespersonedit = jdbcTemplate.query(TerritoryQueryUtil.GET_SALES_PERSON_EDIT(),
					new Object[] {}, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			
			
			
			resultBean.setSalespersonList(salespersonList);
			resultBean.setSalespersonNew(salespersonOld);
			resultBean.setSalespersonEdit(salespersonedit);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public List<SelectivityBean> portList(String country) {
		List<SelectivityBean> portList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String wherecond = "";
				
		try {
			
			if (!"Y".equalsIgnoreCase(userDetails.getIsVendor())) {
				
				
			}else {
				
				if(userDetails.getVendorName().startsWith("V0")) {
					wherecond = "where id in (select portcode from port_master where portisocode in (select portisocode from port_master where portcode in ("+userDetails.getUserDepotStr()+")))  "
							+ "UNION " + 
							"select * from portlist_for_country('" + country + "')  where id in (select portcode from port_master \r\n" + 
							"where portcode in (select portisocode from port_master where portcode in ("+userDetails.getUserDepotStr()+")))";
				}else {
					wherecond = "where id in ("+userDetails.getUserPortStr()+") "
							+ "UNION " + 
							"select * from portlist_for_country('" + country + "') " + 
							"where id in ("+userDetails.getUserPortStr()+")";
				}
			}
			

			portList = jdbcTemplate.query(TerritoryQueryUtil.GET_PORT_LIST(country, wherecond), new Object[] {},
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;

	}

	@Override
	public List<SelectivityBean> containercountryList(String region) {
		List<SelectivityBean> countryList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String wherecond = "";
		String query = "";
		try {
			if (region.equals("ALL")) {
				countryList = jdbcTemplate.query(TerritoryQueryUtil.GET_COUNTRY_LIST, new Object[] { region },
						new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			} else {

				
				
				if (!"Y".equalsIgnoreCase(userDetails.getIsVendor())) {
					
					
				}else {
					
					if(userDetails.getVendorName().startsWith("V0")) {
						wherecond = " and portcode in ("+userDetails.getUserDepotStr()+") ";
					}else {
 						wherecond = " and portcode in ("+userDetails.getUserPortStr()+") ";
					}
 				}
				
				  query = "select country_code as id,country_name as text from country_master where country_code  in (select  distinct country_code from port_master where region_code in ("
							+ region + ")  "+wherecond+"   )";
				
				////System.out.println("Region--"+query);

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

				for (Map<String, Object> row : rows) {
					SelectivityBean ddbean = new SelectivityBean();
					ddbean.setId(row.get("id").toString());
					if (row.get("text") != null) {
						ddbean.setText(row.get("text").toString());
					}

					countryList.add(ddbean);
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return countryList;

	}
	
	@Override
	public List<SelectivityBean> budgetComparisonCountry(String region) {
		List<SelectivityBean> countryList = new ArrayList<>();
		try {
			if (region.equals("ALL")) {
				countryList = jdbcTemplate.query(TerritoryQueryUtil.GET_COUNTRY_LIST, new Object[] { region },
						new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			} else {

				String query = "select country_code as id,country_name as text from country_master where country_code  in (select  distinct country_code from port_master where region_code in ('"
						+ region + "'))";

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

				for (Map<String, Object> row : rows) {
					SelectivityBean ddbean = new SelectivityBean();
					ddbean.setId(row.get("id").toString());
					if (row.get("text") != null) {
						ddbean.setText(row.get("text").toString());
					}

					countryList.add(ddbean);
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return countryList;

	}

	@Override
	public List<TerritoryBean> getTerritoryHeadCoun(String country ,String region) {
		List<TerritoryBean> list = new ArrayList<>();

		try {
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_TERRITORYHEAD_LIST_2, new Object[] { country,region },
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<TerritoryBean> getTerritoryCodeHead(String terriCode) {
		List<TerritoryBean> list = new ArrayList<>();

		try {
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_TERRITORYCODE_HEAD_LIST, new Object[] { terriCode },
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<TerritoryBean> custListSalesPers(String salesPerson) {
		List<TerritoryBean> list = new ArrayList<>();

		try {
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_SALESPERSONWISE, new Object[] { salesPerson },
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public TerritoryBean getExcelDetails(TerritoryBean bean) {

		List<TerritoryBean> list = new ArrayList<>();
		List<TerritoryBean> listsales = new ArrayList<>();
		List<TerritoryBean> finallist = new ArrayList<>();
		List<TerritoryBean> finallistInactive = new ArrayList<>();
		TerritoryBean rbean = new TerritoryBean();
		String query = "";

		try {

			if (bean.getRegionFlag().equalsIgnoreCase("true")) {
				

				query = "select * from vw_get_territory_salesperson_region ('"+bean.getRegion().trim()+"')";

				listsales = jdbcTemplate.query(query, new Object[] {},
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
				
				for (int i=0;i<listsales.size();i++) {
					List<TerritoryBean> listcurr = new ArrayList<>();

					listcurr = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_REGION_EXCEL(listsales.get(i).getSalesCode(),bean.getYear(),bean.getMonth(),bean.getRegion().trim(),bean.getType()),
							new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
					////System.out.println(list.size());
					for (int j =0;j<listcurr.size();j++) {
						
						if(bean.getSizeType().equalsIgnoreCase("Dry")) {
							
						  if(listcurr.get(j).getDry20() >0 || listcurr.get(j).getDry40() >0) {
							listcurr.get(j).setSerialno(String.valueOf(j+1));
						  }
						  
						}else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {
							
							if(listcurr.get(j).getReefer()>0) {
							    listcurr.get(j).setSerialno(String.valueOf(j+1));
							}
							
						}else {
							listcurr.get(j).setSerialno(String.valueOf(j+1));
						}
						
						listcurr.get(j).setSalesName(listsales.get(i).getSalesName());
						listcurr.get(j).setLocationCode(listsales.get(i).getLocationCode());
						listcurr.get(j).setTerritoryCode(listsales.get(i).getTerritoryCode());
						
						if ("Total".equalsIgnoreCase(listcurr.get(j).getCustomerName()))
							listcurr.get(j).setSerialno("");
					}
					
					finallist.addAll(listcurr);
				}

				for (int i=0;i<listsales.size();i++) {
					List<TerritoryBean> listcurr1 = new ArrayList<>();

					listcurr1 = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_REGION_EXCEL_INACTIVE_CUST(listsales.get(i).getSalesCode(),bean.getYear(),bean.getMonth(),bean.getRegion().trim(),bean.getType()),
							new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
					////System.out.println(list.size());
					for (int j =0;j<listcurr1.size();j++) {
						
						
						listcurr1.get(j).setSerialno(String.valueOf(j+1));
						listcurr1.get(j).setSalesName(listsales.get(i).getSalesName());
						listcurr1.get(j).setLocationCode(listsales.get(i).getLocationCode());
						listcurr1.get(j).setTerritoryCode(listsales.get(i).getTerritoryCode());
						
						if ("Total".equalsIgnoreCase(listcurr1.get(j).getCustomerName()))
							listcurr1.get(j).setSerialno("");
					}
					
					finallistInactive.addAll(listcurr1);
				}
				
				rbean.setSheetName("Territory Region Wise Report");
				rbean.setSheetNameOutlook("Territory Region vs Sales Outlook Variance Report");
				rbean.setSheetNameInactiveCust("Inactive Customers");
				
				rbean.setRegionFlag("true");
				//System.out.println(query);

			} else if (bean.getCountryFlag().equalsIgnoreCase("true")) {
				
				
				query = "select * from vw_get_territory_salesperson_country ('"+bean.getCountry().trim()+"')";

				listsales = jdbcTemplate.query(query, new Object[] {},
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
				
				for (int i=0;i<listsales.size();i++) {
					List<TerritoryBean> listcurr = new ArrayList<>();

					listcurr = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_EXCEL(listsales.get(i).getSalesCode(),bean.getYear(),bean.getMonth(),bean.getCountry().trim(),bean.getType()),
							new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
					for (int j =0;j<listcurr.size();j++) {
						listcurr.get(j).setSerialno(String.valueOf(j+1));
						listcurr.get(j).setSalesName(listsales.get(i).getSalesName());
						listcurr.get(j).setLocationCode(listsales.get(i).getLocationCode());
						listcurr.get(j).setTerritoryCode(listsales.get(i).getTerritoryCode());
						
						if ("Total".equalsIgnoreCase(listcurr.get(j).getCustomerName()))
							listcurr.get(j).setSerialno("");
					}
					
					finallist.addAll(listcurr);
				}

				for (int i=0;i<listsales.size();i++) {
					List<TerritoryBean> listcurr1 = new ArrayList<>();

					listcurr1 = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_EXCEL_INACTIVE_CUST(listsales.get(i).getSalesCode(),bean.getYear(),bean.getMonth(),bean.getCountry().trim(),bean.getType()),
							new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
					for (int j =0;j<listcurr1.size();j++) {
						listcurr1.get(j).setSerialno(String.valueOf(j+1));
						listcurr1.get(j).setSalesName(listsales.get(i).getSalesName());
						listcurr1.get(j).setLocationCode(listsales.get(i).getLocationCode());
						listcurr1.get(j).setTerritoryCode(listsales.get(i).getTerritoryCode());
						
						if ("Total".equalsIgnoreCase(listcurr1.get(j).getCustomerName()))
							listcurr1.get(j).setSerialno("");
					}
					
					finallistInactive.addAll(listcurr1);
					}
				
				rbean.setSheetName("Territory Country Wise Report");
				rbean.setSheetNameOutlook("Territory Country vs Sales Outlook Variance Report");
				rbean.setSheetNameInactiveCust("Inactive Customers");
				
				rbean.setCountryFlag("true");
				//System.out.println(query);
 
			} else if (bean.getTerriFlag().equalsIgnoreCase("true")) {
				
				listsales = jdbcTemplate.query(TerritoryQueryUtil.GET_TERRITORYSALES_LIST, new Object[] { bean.getTerritoryCode() },
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
				
				String country =  jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_CNTRY,new Object[] { bean.getTerritoryCode() }, String.class);
				
				for (int i=0;i<listsales.size();i++) {
					
					List<TerritoryBean> listcurr = new ArrayList<>();
					
					listcurr = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_EXCEL(listsales.get(i).getSalesCode(),bean.getYear(),bean.getMonth(),country,bean.getType()),
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
					
					for (int j=0;j<listcurr.size();j++) {
						listcurr.get(j).setSerialno(String.valueOf(j+1));
						listcurr.get(j).setSalesName(listsales.get(i).getSalesName());
						listcurr.get(j).setLocationCode(listsales.get(i).getLocationCode());
						listcurr.get(j).setTerritoryCode(bean.getTerritoryCode());
						
						if ("Total".equalsIgnoreCase(listcurr.get(j).getCustomerName()))
							listcurr.get(j).setSerialno("");
					}
					
					finallist.addAll(listcurr);
				} 

				
             for (int i=0;i<listsales.size();i++) {
					
					List<TerritoryBean> listcurr1 = new ArrayList<>();
					
					listcurr1 = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_EXCEL_INACTIVE_CUST(listsales.get(i).getSalesCode(),bean.getYear(),bean.getMonth(),country,bean.getType()),
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
					
					for (int j=0;j<listcurr1.size();j++) {
						listcurr1.get(j).setSerialno(String.valueOf(j+1));
						listcurr1.get(j).setSalesName(listsales.get(i).getSalesName());
						listcurr1.get(j).setLocationCode(listsales.get(i).getLocationCode());
						listcurr1.get(j).setTerritoryCode(bean.getTerritoryCode());
						
						if ("Total".equalsIgnoreCase(listcurr1.get(j).getCustomerName()))
							listcurr1.get(j).setSerialno("");
					}
					
					finallistInactive.addAll(listcurr1);
				} 

				//query = "select * from vw_territory_code_view_excel ('"+ bean.getTerritoryCode()+"','"+bean.getYear()+"','"+bean.getMonth()+"','"+bean.getCountry()+"','"+bean.getType()+"')";
 				
				/*list = jdbcTemplate.query(query, new Object[] {},
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
				*/
 				rbean.setSheetName("Territory Code Wise Report");
 				rbean.setSheetNameOutlook("Territory Code vs Sales Outlook Variance Report");
 				rbean.setSheetNameInactiveCust("Inactive Customers");
 				
 				rbean.setTerriFlag("true");
			//	//System.out.println(query);

			}
              else if (bean.getTerriCusWeek().equalsIgnoreCase("true")) {
				
				listsales = jdbcTemplate.query(TerritoryQueryUtil.GET_TERRITORYSALES_LIST, new Object[] { bean.getTerritoryCode() },
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
				
				String country =  jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_CNTRY,new Object[] { bean.getTerritoryCode() }, String.class);
				
				for (int i=0;i<listsales.size();i++) {
					
					List<TerritoryBean> listcurr = new ArrayList<>();
					
					listcurr = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_ACTCUS(listsales.get(i).getSalesCode(),bean.getYear(),bean.getMonth(),bean.getTerritoryCode(),country,bean.getType()),
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
					
					for (int j=0;j<listcurr.size();j++) {
						listcurr.get(j).setSerialno(String.valueOf(j+1));
						listcurr.get(j).setSalesName(listsales.get(i).getSalesName());
						listcurr.get(j).setLocationCode(listsales.get(i).getLocationCode());
						listcurr.get(j).setTerritoryCode(bean.getTerritoryCode());
						
						if ("Total".equalsIgnoreCase(listcurr.get(j).getCustomerName()))
							listcurr.get(j).setSerialno("");
					}
					
					finallist.addAll(listcurr);
				} 

				
              for (int i=0;i<listsales.size();i++) {
					
					List<TerritoryBean> listcurr1 = new ArrayList<>();
					
					listcurr1 = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_ACTCUS_INACTIVECUST(listsales.get(i).getSalesCode(),bean.getYear(),bean.getMonth(),bean.getTerritoryCode(),country,bean.getType()),
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
					
					for (int j=0;j<listcurr1.size();j++) {
						listcurr1.get(j).setSerialno(String.valueOf(j+1));
						listcurr1.get(j).setSalesName(listsales.get(i).getSalesName());
						listcurr1.get(j).setLocationCode(listsales.get(i).getLocationCode());
						listcurr1.get(j).setTerritoryCode(bean.getTerritoryCode());
						
						if ("Total".equalsIgnoreCase(listcurr1.get(j).getCustomerName()))
							listcurr1.get(j).setSerialno("");
					}
					
					finallistInactive.addAll(listcurr1);
				} 

				//query = "select * from vw_territory_code_view_excel ('"+ bean.getTerritoryCode()+"','"+bean.getYear()+"','"+bean.getMonth()+"','"+bean.getCountry()+"','"+bean.getType()+"')";
 				
				/*list = jdbcTemplate.query(query, new Object[] {},
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
				*/
 				rbean.setSheetName("Territory Code Wise Report");
 				rbean.setSheetNameOutlook("Territory Code vs Sales Outlook Variance Report");
 				rbean.setSheetNameInactiveCust("Inactive Customers");
 				
 				rbean.setTerriCusWeek("true");
			//	//System.out.println(query);

			}
			
			else if (bean.getLocFlag().equalsIgnoreCase("true")) {
				
				listsales = jdbcTemplate.query(TerritoryQueryUtil.GET_LOCSALES_LIST, new Object[] { bean.getLocation() },
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
				
				String country =  jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_CNTRY_LOC,new Object[] { bean.getLocation() }, String.class);
				
				for (int i=0;i<listsales.size();i++) {
					
					List<TerritoryBean> listcurr = new ArrayList<>();
					
					listcurr = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_EXCEL(listsales.get(i).getSalesCode(),bean.getYear(),bean.getMonth(),country,bean.getType()),
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
					
					for (int j=0;j<listcurr.size();j++) {
						
						  if(bean.getSizeType().equalsIgnoreCase("Dry")) {
							
							  if(listcurr.get(j).getDry20() >0 || listcurr.get(j).getDry40() >0) {
								listcurr.get(j).setSerialno(String.valueOf(j+1));
							  }
							  
							}else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {
								
								if(listcurr.get(j).getReefer()>0) {
								    listcurr.get(j).setSerialno(String.valueOf(j+1));
								}
								
							}else {
								listcurr.get(j).setSerialno(String.valueOf(j+1));
							}
						
						//listcurr.get(j).setSerialno(String.valueOf(j+1));
						listcurr.get(j).setSalesName(listsales.get(i).getSalesName());
						listcurr.get(j).setLocationCode(bean.getLocation());
						listcurr.get(j).setTerritoryCode(listsales.get(i).getTerritoryCode());
						
						if ("Total".equalsIgnoreCase(listcurr.get(j).getCustomerName()))
							listcurr.get(j).setSerialno("");
					}
					
					finallist.addAll(listcurr);
				}
				
				
               for (int i=0;i<listsales.size();i++) {
					
					List<TerritoryBean> listcurr1 = new ArrayList<>();
					
					listcurr1 = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_EXCEL_INACTIVE_CUST(listsales.get(i).getSalesCode(),bean.getYear(),bean.getMonth(),country,bean.getType()),
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
					
					for (int j=0;j<listcurr1.size();j++) {
						
						listcurr1.get(j).setSerialno(String.valueOf(j+1));
						listcurr1.get(j).setSalesName(listsales.get(i).getSalesName());
						listcurr1.get(j).setLocationCode(bean.getLocation());
						listcurr1.get(j).setTerritoryCode(listsales.get(i).getTerritoryCode());
						
						if ("Total".equalsIgnoreCase(listcurr1.get(j).getCustomerName()))
							listcurr1.get(j).setSerialno("");
					}
					
					finallistInactive.addAll(listcurr1);
				}

				rbean.setSheetName("Territory Location Wise Report");
				rbean.setSheetNameOutlook("Territory Location vs Sales Outlook Variance Report");
				rbean.setSheetNameInactiveCust("Inactive Customers");
				
 				rbean.setLocFlag("true");
			

		}
			rbean.setExcelDetails(finallist);
			rbean.setExcelDetailsInactiveCust(finallistInactive);
			rbean.setIsSuccess(true);
	}catch (Exception e) {
	e.printStackTrace();
	rbean.setIsSuccess(false);

		}

		return rbean;
	}

	@Override
	public List<TerritoryBean> getSalesPersonCoun(String salesPerson, String year, String month, String type,
			String country) {
		List<TerritoryBean> list = new ArrayList<>();
		List<TerritoryBean> inactiveCustList = new ArrayList<>();
		
 		try {
		 
			 
			
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_COUNTRY(salesPerson,year,month,country.trim(),type),
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
			
			inactiveCustList = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_COUNTRY_INACTIVE(salesPerson,year,month,country.trim(),type),
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		 if(inactiveCustList.size()>0) {
			list.get(0).setInactiveCustList(inactiveCustList);
		 }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<TerritoryBean> getSalesPersonReg(String salesPerson, String year, String month, String type,
			String region) {
		List<TerritoryBean> list = new ArrayList<>();
		List<TerritoryBean> inactiveCustList = new ArrayList<>();
		
 		try {
		 
			 
			
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_REGION(salesPerson,year,month,region.trim(),type),
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
			
			inactiveCustList = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_REGION_INACTIVE(salesPerson,year,month,region.trim(),type),
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		 
			list.get(0).setInactiveCustList(inactiveCustList);
		 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<TerritoryBean> getSalesPersonCounInactiveCust(String salesPerson, String year, String month, String type,
			String country) {
		List<TerritoryBean> list = new ArrayList<>();
		
 		try {
		 
			 list = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_COUNTRY_INACTIVE(salesPerson,year,month,country.trim(),type),
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		 
		 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<TerritoryBean> getSalesPersonRegInactiveCust(String salesPerson, String year, String month, String type,
			String region) {
		List<TerritoryBean> list = new ArrayList<>();
		
 		try {
		 
			 
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_REGION_INACTIVE(salesPerson,year,month,region.trim(),type),
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		 
		 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	
	@Override
	public TerritoryResultBean salesPersonTerritorylist(String country) {
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			List<SelectivityBean> salespersonOld = jdbcTemplate.query(TerritoryQueryUtil.GET_SALES_PERSON_COUNTRY(country),
					new Object[] {}, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			resultBean.setSalespersonNew(salespersonOld);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public TerritoryResultBean salesPersonLocationlist(String location, String country) {
		// TODO Auto-generated method stub
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			
			List<SelectivityBean> salespersonOld = jdbcTemplate.query(TerritoryQueryUtil.GET_NEW_SALES_PERSON_DD, new Object[] { location,country },
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			resultBean.setSalespersonNew(salespersonOld);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public TerritoryResultBean salesPersonHeadTerritorylist(String country) {
		// TODO Auto-generated method stub
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			List<SelectivityBean> salespersonOld = jdbcTemplate.query(TerritoryQueryUtil.GET_SALES_PERSON_HEAD_COUNTRY(country),
					new Object[] {}, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			resultBean.setSalespersonNew(salespersonOld);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public TerritoryResultBean getportList(String region, String country) {
		// TODO Auto-generated method stub
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			List<SelectivityBean> salespersonOld = jdbcTemplate.query(TerritoryQueryUtil.GET_LOCATION(region, country),
					new Object[] {}, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			resultBean.setPortList(salespersonOld);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	@Override
	public TerritoryResultBean getportListNew(String region, String country) {
		// TODO Auto-generated method stub
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			List<SelectivityBean> salespersonOld = jdbcTemplate.query(TerritoryQueryUtil.GET_LOCATION(region, country),
					new Object[] {}, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			resultBean.setPortList(salespersonOld);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@Override
	public TerritoryResultBean getportListRRR(String region) {
		// TODO Auto-generated method stub
		TerritoryResultBean resultBean = new TerritoryResultBean();
		try {
			List<SelectivityBean> salespersonOld = jdbcTemplate.query(TerritoryQueryUtil.GET_LOCATION_RRR(region),
					new Object[] {}, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			resultBean.setPortList(salespersonOld);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public List<TerritoryBean> getTerritoryCodeBaseLoc(String locationcode, String propCode) {
		List<TerritoryBean> list = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			if(propCode.equalsIgnoreCase("AC")) {
				list = jdbcTemplate.query(TerritoryQueryUtil.GET_TERRI_CODE_LIST_AC, new Object[] { locationcode, userDetails.getUserId() },
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
				
			}else {
				list = jdbcTemplate.query(TerritoryQueryUtil.GET_TERRI_CODE_LIST, new Object[] { locationcode },
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public List<SelectivityBean> territoryLocation(String location) {
	    List<SelectivityBean> territoryList = new ArrayList<>();
	    try {
	        String territoyQuery = "WITH t AS ( " +
	                "SELECT territory_code AS id, CONCAT(territory_code, '-', em.emp_name) AS text, location " +
	                "FROM territory " +
	                "LEFT OUTER JOIN user_master um ON territory_person = um.user_id " +
	                "left join employee_master em on em.emp_id = territory_person "+
	                "WHERE is_active = true " +
	                ") " +
	                "SELECT id, text FROM t WHERE ',' || location || ',' LIKE '%,' || CAST(? AS text) || ',%'";

	        territoryList = jdbcTemplate.query(
	                territoyQuery,
	                new Object[]{location},
	                new BeanPropertyRowMapper<>(SelectivityBean.class)
	        );

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return territoryList;
	}


	@Override
	public List<SelectivityBean> customerBasedOnTerri(String territoryCode) {
		List<SelectivityBean> cutomerList = new ArrayList<>();
		try {
			String territoyQuery = "select cust_code as id,cust_code as text from customer_master  where terr_code = '"
					+ territoryCode + "'";
			//System.out.println("territoyQuery : " + territoyQuery);
			cutomerList = jdbcTemplate.query(territoyQuery, new Object[] {},
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return cutomerList;

	}
	
	@Override
	public List<SelectivityBean> customer(String customerName) {
		List<SelectivityBean> cutomer = new ArrayList<>();
		try {
			String territoyQuery = "select cust_code as text from customer_master  where cust_name = '"
					+ customerName + "'";
			//System.out.println("territoyQuery : " + territoyQuery);
			cutomer = jdbcTemplate.query(territoyQuery, new Object[] {},
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return cutomer;

	}

	@Override
	public List<TerritoryBean> getlocationTerrHead(String territoryHead, String propCode) {
		// TODO Auto-generated method stub
		List<TerritoryBean> list = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			if(propCode.equalsIgnoreCase("AC")) {
				
				list = jdbcTemplate.query(TerritoryQueryUtil.GET_LOC_TERR_HEAD_AC, new Object[] { territoryHead, userDetails.getUserId() },
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
			}else {
				
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_LOC_TERR_HEAD, new Object[] { territoryHead },
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<TerritoryBean> getSalesPersonOutlook(String salesPerson, String year, String month) {
		// TODO Auto-generated method stub
		List<TerritoryBean> list = new ArrayList<>();
		try {
		 
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_OUTLOOK(salesPerson,year,month),
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SelectivityBean> territoryListNew(String polregion) {
		List<SelectivityBean> territoryList = new ArrayList<>();
		try {
			String territoyQuery = "select territory_code as id,territory_code as text from territory  where location ~* '"
					+ polregion + "' order by territory_code";
			//System.out.println("territoyQuery : " + territoyQuery);
			territoryList = jdbcTemplate.query(territoyQuery, new Object[] {},
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return territoryList;

	}



	@Override
	public TerritoryResultBean getListTerritoryUsers(TerritoryBean bean) {
		TerritoryResultBean resultbean = new TerritoryResultBean();
		TerritoryBean userbean = new TerritoryBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		List<SelectivityBean> locg= new ArrayList<SelectivityBean>();


		try {
			
			int propcount =0;
			
			String msg="";
			propcount = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_FORM_PROPERTY_COUNT,Integer.class
					,userDetails.getUserId(),bean.getFormCode());
			
			if(propcount >0) {
			
			String propertycode = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_FORM_PROPERTY,String.class
					,userDetails.getUserId(),bean.getFormCode());
			
			if(propertycode.equalsIgnoreCase("A")) {
				
				
				 int tccnt=0;
	          	   
	          	   tccnt = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_COUNT_TC,Integer.class
	     					,userDetails.getUserId());
	          	   if(tccnt>0) {
				userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_TC,
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),userDetails.getUserId());
				
				locg = jdbcTemplate.query(TerritoryQueryUtil.GET_LOCATION_LIST_TC,
						new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class),userbean.getTerritoryCode());
				
				
				
	          	   }else {
	          		 msg="Territory Code is not mapped for user!";
						
	          	   }
			}
			else if(propertycode.equalsIgnoreCase("M")) {
				
				 int lccnt=0;
	          	   
	          	   lccnt = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_COUNT_LC,Integer.class
	     					,userDetails.getUserId());
	          	   
	          	  if(lccnt>0) { 
				userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_LC,
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),userDetails.getUserId());
				
				locg = jdbcTemplate.query(TerritoryQueryUtil.GET_LOCATION_LIST_LC,
						new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class),userDetails.getUserId());
				
	          	  }else {
	          		 msg="Location is not mapped for user!";
					
	          		  
	          	  }
			}
            else if(propertycode.equalsIgnoreCase("S")) {
            	
            	 int cccnt=0;
          	   
          	   cccnt = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_COUNT_CC,Integer.class
     					,userDetails.getUserId());
				if(cccnt>0) {
				userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_CC,
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),userDetails.getUserId());
								
				}else {
					msg="Country is not mapped for user!";
					
				}
			}
           else if(propertycode.equalsIgnoreCase("V")) {
        	   int accnt=0;
        	   
        	   accnt = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_COUNT_FOR_AC,Integer.class
        			   ,userDetails.getUserId());
				if(accnt>0) {
					userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_AC,
							new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),userDetails.getUserId());
										
				}else
				{
					msg="Port is not mapped for user!";
					
					
				}
				
			}
           else if(propertycode.equalsIgnoreCase("RC")) {
           int rccnt=0;
        	   
        	   rccnt = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_COUNT_RC,Integer.class
   					,userDetails.getUserId(),userDetails.getUserId(),userDetails.getUserId());
        	   if(rccnt>0) {
				userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_RC,
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),userDetails.getUserId(),userDetails.getUserId(),userDetails.getUserId());
								
        	   }else {
        		         
        		   msg="Region is not mapped for user!";
									
        	   }
			}
			//select region , location, country_code as country
			
			if(userbean.getRegion()==null) {
				userbean.setRegion("");
			}
			if(userbean.getLocation()==null) {
				userbean.setLocation("");
			}
			if(userbean.getCountry()==null) {
				userbean.setCountry("");
			}
			if(userbean.getTerritoryCode()==null) {
				userbean.setTerritoryCode("");
			}
			
			
			resultbean.setUserInfoBean(userbean);
			resultbean.setPropertycode(propertycode);
			resultbean.setMessage(msg);	
			resultbean.setSuccess(true);
			resultbean.setPortList(locg);
			
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
			resultbean.setSuccess(false);
		}

		// TODO Auto-generated method stub
		return resultbean;
	}


	@Override
	public TerritoryResultBean getAgentLocList(TerritoryBean bean) {
		TerritoryResultBean resultbean = new TerritoryResultBean();
		List<SelectivityBean> userbean = new ArrayList<>();
		
	    try {
			
	    	userbean = jdbcTemplate.query(TerritoryQueryUtil.GET_LOCATION_LIST_AC,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class),bean.getAgentCode());
		
			resultbean.setAgentLocList(userbean);
			
			resultbean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
			
			resultbean.setSuccess(false);
		}

		// TODO Auto-generated method stub
		return resultbean;
	}
	

	@Override
	public TerritoryResultBean countryListProperty(TerritoryBean bean) {
		TerritoryResultBean resultbean = new TerritoryResultBean();
		List<SelectivityBean> userbean = new ArrayList<>();
		
	    try {
			
	    	userbean = jdbcTemplate.query(TerritoryQueryUtil.GET_Country_LIST_CC,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class),bean.getCountry());
		
			resultbean.setConPropList(userbean);
			
			resultbean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
			
			resultbean.setSuccess(false);
		}

		// TODO Auto-generated method stub
		return resultbean;
	}
	

	@Override
	public List<TerritoryBean> getTerritoryHeadCounProperty(String country ,String region, String userId) {
		List<TerritoryBean> list = new ArrayList<>();

		try {
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_TERRITORYHEAD_LIST_AGENT_LOC, new Object[] { country,region,userId, userId },
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public TerritoryResultBean regList(TerritoryBean bean) {
		TerritoryResultBean resultbean = new TerritoryResultBean();
		List<SelectivityBean> userbean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
	    try {
			
	    	userbean = jdbcTemplate.query(TerritoryQueryUtil.GET_REG_LIST_RC,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class),userDetails.getUserId(),userDetails.getUserId(),userDetails.getUserId());
		
			resultbean.setRegPropList(userbean);
			
			
			resultbean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
			
			resultbean.setSuccess(false);
		}

		// TODO Auto-generated method stub
		return resultbean;
	}
	
	@Override
	public List<TerritoryBean> getTerritoryHeadCounNew(String country, String region) {
		List<TerritoryBean> list = new ArrayList<>();

		try {
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_TERRITORYHEAD_LIST_NEW, new Object[] { country,region},
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<TerritoryBean> getSalesPersonACTcus(String salesPerson, String year, String month, String territoryCode,
			String type) {
		List<TerritoryBean> list = new ArrayList<>();
		try {
		 
			
			
			String country =  jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_CNTRY,new Object[] { territoryCode }, String.class);
			
			
			
			list = jdbcTemplate.query(TerritoryQueryUtil.GET_CUSTOMER_LIST_ACTCUS(salesPerson,year,month,territoryCode,country,type),
					new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class));
		 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public TerritoryResultBean getListTerritoryUsersMob(TerritoryBean bean) {
		TerritoryResultBean resultbean = new TerritoryResultBean();
		TerritoryBean userbean = new TerritoryBean();
		
	


		try {
			
			int propcount =0;
			
			
			propcount = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_FORM_PROPERTY_COUNT,Integer.class
					,bean.getUserId(),bean.getFormCode());
			
			if(propcount >0) {
			
			String propertycode = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_FORM_PROPERTY,String.class
					,bean.getUserId(),bean.getFormCode());
			
			if(propertycode.equalsIgnoreCase("TC")) {
				
				userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_TC,
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),bean.getUserId());
			}
			else if(propertycode.equalsIgnoreCase("LC")) {
				
				userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_LC,
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),bean.getUserId());
			}
            else if(propertycode.equalsIgnoreCase("CC")) {
				
				userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_CC,
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),bean.getUserId());
			}
           else if(propertycode.equalsIgnoreCase("AC")) {
				
				userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_AC,
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),bean.getUserId());
			}
           else if(propertycode.equalsIgnoreCase("RC")) {
				
				userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_RC,
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),bean.getUserId(),bean.getUserId(),bean.getUserId());
			}
			resultbean.setUserInfoBean(userbean);
			resultbean.setPropertycode(propertycode);
			
			resultbean.setSuccess(true);
			
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
			resultbean.setSuccess(false);
		}

		// TODO Auto-generated method stub
		return resultbean;
	}
	
	@Override
	public TerritoryResultBean regListMob(TerritoryBean bean) {
		TerritoryResultBean resultbean = new TerritoryResultBean();
		List<SelectivityBean> userbean = new ArrayList<>();
		
	    try {
			
	    	userbean = jdbcTemplate.query(TerritoryQueryUtil.GET_REG_LIST_RC,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class),bean.getUserId(),bean.getUserId(),bean.getUserId());
		
			resultbean.setRegPropList(userbean);
			
			
			resultbean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
			
			resultbean.setSuccess(false);
		}

		// TODO Auto-generated method stub
		return resultbean;
	}

	@Override
	public List<SelectivityBean> allCountryList(String region) {
		List<SelectivityBean> countryList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String wherecond = "";
		String query = "";
		try {
			if (region.equals("ALL")) {
				countryList = jdbcTemplate.query(TerritoryQueryUtil.GET_COUNTRY_LIST, new Object[] { region },
						new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			} else {

				
				
				 
				
				  query = "select country_code as id,country_name as text from country_master where country_code  in (select  distinct country_code from port_master where region_code in ("
							+ region + ")    )";
				
				////System.out.println("Region--"+query);

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

				for (Map<String, Object> row : rows) {
					SelectivityBean ddbean = new SelectivityBean();
					ddbean.setId(row.get("id").toString());
					if (row.get("text") != null) {
						ddbean.setText(row.get("text").toString());
					}

					countryList.add(ddbean);
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return countryList;

	}
	
	
}
