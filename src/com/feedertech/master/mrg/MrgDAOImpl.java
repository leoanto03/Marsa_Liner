package com.feedertech.master.mrg;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.controller.CommonUtilityController;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.master.user.UserDetail;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



	@Repository
	@Transactional

	public class MrgDAOImpl implements MrgDAO{
		 
		
		@Autowired
		UserLogDAO userlogDao;
		
		@Autowired
		JdbcTemplate jdbcTemplate;
		
	private final static Logger LOGGER = LoggerFactory.getLogger(CommonUtilityController.class);
		
		@Override
		public List<MrgBean> getList(MrgBean MrgBean) {
			List<MrgBean> list = new ArrayList<MrgBean>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 String userId = userDetails.getUserId();
			try {
				String query = MrgQueryutil.GET_LIST;
				if(MrgBean.getCustomer() != null && MrgBean.getCustomer() != "") {
					query+=" and agre_party_id='"+MrgBean.getCustomer()+"'";
				}
				if(MrgBean.getPod() != null && MrgBean.getPod() != "") {
					query+=" and pod_id ='"+MrgBean.getPod()+"'";
				}
				if(MrgBean.getPol() != null && MrgBean.getPol() != "") {
					query+=" and pol_id='"+MrgBean.getPol()+"'";
				}
				if(MrgBean.getRegion() != null && MrgBean.getRegion() != "") {
					query+=" and region_code='"+MrgBean.getRegion()+"'";
				}
				if(MrgBean.getCountry() != null && MrgBean.getCountry() != "") {
					query+=" and port_master.country_code ='"+MrgBean.getCountry()+"'";
				}
//				if("Y".equalsIgnoreCase(userDetails.getIsVendor())) {
//					query+=" and pol_id in ("+userDetails.getUserPortStr()+")";
//				}
				if(MrgBean.getFromDate() != null && MrgBean.getFromDate() != "") {
					query+="and  mrg_date::date >= to_date('"+MrgBean.getFromDate()+"','dd/mm/yyy') ";
					
				}
				if(MrgBean.getToDate() != null && MrgBean.getToDate() != "") {
					query+=" and  valid_till::date  <= to_date('"+MrgBean.getToDate()+"','dd/mm/yyy') ";
					
				}
				query+=" order by  mrg_hdr_new.created_date  desc " ;
				list = jdbcTemplate.query(query,new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
				//System.out.println("MRG List : "+query);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return list;
		}

		@Override
		public MrgResultBean insert(MrgBean bean) throws Exception {
			MrgResultBean rsBean = new MrgResultBean();
			rsBean.setSuccess(false);
			MrgBean objExchangerateBean =new MrgBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			List<MrgBean> datebean = new ArrayList<MrgBean>();
			String hdrNo = "";
			try {
				

				boolean success = false;
				String query = MrgQueryutil.GET_PORT_PAIR_COUNT_VALID;
				int count = jdbcTemplate.queryForObject(query, Integer.class, bean.getPol(),bean.getPod(),bean.getValidTill());
				if (count > 0) {
					success = false;
					rsBean.setMessage("Data for same port pair with same validity Exists !");
				} else {
					success = true;

				
			
				
				
				
//				hdrNo = jdbcTemplate.queryForObject(MrgQueryutil.Last_seq_no,String.class);
				hdrNo = jdbcTemplate.queryForObject("select * from mrgsequence()",String.class);

//				jdbcTemplate.update(MrgQueryutil.SAVE_MRG_HDR,new Object[] { hdrNo,bean.getServiceType(),bean.getFromDate(),bean.getToDate(),bean.getOrigin(),bean.getCustomer() ,bean.getPol(),bean.getPod(),userDetails.getUserId() });
//				for(MrgDtlBean obj : bean.getMrgDetailList() ){
//					jdbcTemplate.update(MrgQueryutil.SAVE_MRG_DTL,new Object[] {hdrNo, obj.getCntrType(), obj.getMrgRate() } );
//				 }
				
				
				
//					 quotationNo=jdbcTemplate.queryForObject(mrgQueryUtil.GENERATE_QUOTATION_NO, String.class);
					 
					 String value ="Insert";
//					 InsertErrorLog(quotationNo, value);
					 String UserEMpId = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_EMP_ID, String.class,userDetails.getUserId());

					jdbcTemplate.update(MrgQueryutil.SAVE_MRG_HDR_NEW,new Object[] {hdrNo,bean.getCustomer(),bean.getPol(),bean.getPod(),bean.getmrgDate(),bean.getValidTill(),bean.getStatus(),userDetails.getUserId(),"C0001",bean.getOrigin(),bean.getCustomerType(),bean.getFreight(),bean.getCurrencyName(),"COC",bean.getCustcategory(),bean.getFreeDays(),bean.getAddress(),bean.getOtCharge(),bean.getAllowOtherPort(),bean.getSoc(),bean.getSpecial(),bean.getCargoType(),bean.getDetentionmrgType(),bean.getPot(),bean.getBltype(),bean.getServiceType(),bean.getCargoDesc(),bean.getFreightRemarks(),bean.getFreightRequested(),bean.getCargoRemarks(),bean.getDestination1(),bean.getClassval(),bean.getTemp(),bean.getVentsetting(),bean.getHumiditySetting(),bean.getIsMinimumAcceptableFreight()});
					 
					 
					UserLog userLogss = userlogDao.userLogForInsert(bean, hdrNo, userDetails.getUserId());

						 int i=0;
						 for(MrgBean obj : bean.getMrgDtl()){
							 i++;
				
						 jdbcTemplate.update(MrgQueryutil.SAVE_MRG_DTL_NEW,new Object[] {hdrNo,obj.getConType(),obj.getChargeType(),obj.getQuotedRate(),obj.getNoOfBox(),obj.getmrg(),i,obj.isHazardous(),obj.isEmpty(),obj.isOog(),obj.getFreeDays(),obj.getLocalCurrency(),obj.getVolume(),obj.getLocalchargFlag()});

						 }
//						 int j=0;
//						 for(MrgBean obj : bean.getMrgDtlorigin()){
//							 j++;
//				
//						 jdbcTemplate.update(MrgQueryutil.SAVE_MRG_DTL_NEW_ORIGIN,new Object[] {hdrNo,obj.getConType(),obj.getChargeType(),obj.getQuotedRate(),obj.getNoOfBox(),obj.getmrg(),i,obj.isHazardous(),obj.isEmpty(),obj.isOog(),obj.getFreeDays(),obj.getLocalCurrency(),obj.getVolume(),obj.getLocalchargFlag()});
//
//						 }
//						 int k=0;
//						 for(MrgBean obj : bean.getMrgDtldestination()){
//							 k++;
//				
//						 jdbcTemplate.update(MrgQueryutil.SAVE_MRG_DTL_NEW_DEST,new Object[] {hdrNo,obj.getConType(),obj.getChargeType(),obj.getQuotedRate(),obj.getNoOfBox(),obj.getmrg(),i,obj.isHazardous(),obj.isEmpty(),obj.isOog(),obj.getFreeDays(),obj.getLocalCurrency(),obj.getVolume(),obj.getLocalchargFlag()});
//
//						 }
						 for(MrgBean obj : bean.getMrgFreeDaysDtl()){
		 		
						 jdbcTemplate.update(MrgQueryutil.SAVE_MRG_FREE_DAYS_DTL,new Object[] {hdrNo,obj.getConType(),obj.getPolFreeDays(),obj.getPodFreeDays(),obj.getPolFreeDaysdemurrage(),obj.getPodFreeDaysdemurrage()} );

						 }
						 
						 rsBean.setSuccess(true);
			}
				
			}catch (Exception e) {
				rsBean.setMessage(e.getMessage());
				e.printStackTrace();
			}
			return rsBean;
		}
		
		
		@Override
		public MrgResultBean getEdit(String mrgId) {
			// TODO Auto-generated method stub
			MrgResultBean rsBean =new MrgResultBean();
			MrgBean bean =new MrgBean();
			List<MrgBean> dtl =new ArrayList<>();
			List<MrgBean> dtlDay =new ArrayList<>();
			try {
				
				 
				rsBean.setMrgBean( jdbcTemplate.queryForObject(MrgQueryutil.EDIT_HDR_NEW,
						new Object[] { mrgId },
						new BeanPropertyRowMapper<MrgBean>(MrgBean.class)));
				
				dtl =  jdbcTemplate.query(MrgQueryutil.EDIT_DTL_NEW,
						new Object[] { mrgId },
						new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
				dtlDay =  jdbcTemplate.query(MrgQueryutil.EDIT_FREEDAYS_DTL_NEW,
						new Object[] { mrgId },
						new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
				rsBean.setLmrgBean(dtl);
				rsBean.setMrgFreeDaysDtl(dtlDay);
			}catch (Exception e) {
				e.printStackTrace();
			}
			return rsBean;
		}
		
		
		@Override
		public MrgResultBean getDropdown() {

			MrgResultBean bean = new MrgResultBean();
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				List<SelectivityBean> polList = new ArrayList<SelectivityBean>();
				if (!"Y".equalsIgnoreCase(userDetails.getIsVendor())) {
					polList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_POL_LIST_NEW+"  order by portcode ", new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
					}else {
						polList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_POL_LIST_NEW+" and portcode in ("+userDetails.getUserPortStr()+")  order by portcode ",
								new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
					}
		          bean.setGetshipmentlist(jdbcTemplate.query(CommonUtilityQueryUtil.get_SHIPMENT,
							new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));
		          bean.setGetportlist(jdbcTemplate.query(MrgQueryutil.GET_PORT_LIST_WO_DEPOT,
							new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));
		          bean.setGetcurrencylist( jdbcTemplate.query(CommonUtilityQueryUtil.get_currency,
							new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));
		          bean.setGetcontypelist(jdbcTemplate.query(CommonUtilityQueryUtil.get_con,
							new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));
		          bean.setGetchargetypelistRRR( jdbcTemplate.query(CommonUtilityQueryUtil.get_charge_RRR,
							new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));
		          bean.setGetchargetypelistRRROF( jdbcTemplate.query(CommonUtilityQueryUtil.get_charge_RRR_OF,
							new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));
		          bean.setGetPotTransHub(jdbcTemplate.query(CommonUtilityQueryUtil.GET_PORT_LIST_TRANS_HUB ,
							new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));
		          bean.setGetPotTransHub(jdbcTemplate.query(CommonUtilityQueryUtil.GET_PORT_LIST_TRANS_HUB ,
							new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));
		          bean.setGetpodportlist( jdbcTemplate.query(MrgQueryutil.GET_PORT_RRR_LIST,
							new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));

		      	List<SelectivityBean> polportList = new ArrayList<SelectivityBean>();

		          if(userDetails.getIsVendor() != null) {
						if(userDetails.getIsVendor().equalsIgnoreCase("Y")){
							polportList = jdbcTemplate.query(MrgQueryutil.get_Port_RRR_By_Agent(userDetails.getUserId()),
									new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
						}
						else{
							polportList = jdbcTemplate.query(MrgQueryutil.get_Port_RRR,
								new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
						
						}
					}
					else {
						polportList = jdbcTemplate.query(MrgQueryutil.get_Port_RRR,
								new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
					}
		          
		          bean.setGetpolportlist(polportList);
				  bean.setPolList(polList);
	      		  bean.setSalesPersonList(jdbcTemplate.query(CommonUtilityQueryUtil.GET_SALES_PERSON_LIST,
	  					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)));
			}	 catch (DataAccessException e) {
				LOGGER.error("Error in Get customerList", e);
				e.printStackTrace();
			}
			return bean;	
		}
		
		@Override
		public MrgResultBean update(MrgBean bean) throws Exception {
			// TODO Auto-generated method stub
			MrgResultBean rsBean =new MrgResultBean();
			rsBean.setSuccess(false);
			String hdrNo = "";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			try {
				MrgResultBean oldbean = getEdit(bean.getmrgNo());

			/*	jdbcTemplate.update(MrgQueryutil.UPDATE_MRG_HDR,new Object[] { bean.getServiceType(), bean.getFromDate(),bean.getToDate(),bean.getOrigin(),bean.getCustomer() ,bean.getPol(),bean.getPod(),userDetails.getUserId(),bean.getMrgHdrNo(),bean.getMrgId() });
				///////while updating rate, tarriff availability should be checked based on mlo/mlo type and pol and pod///
//				if available not to be updated
				
				 
				for(MrgDtlBean obj : bean.getMrgDetailList() ){
					if(obj.getMrgDtlId() != null && obj.getMrgDtlId() > 0)
					{
					jdbcTemplate.update(MrgQueryutil.UPDATE_MRG_DTL,new Object[] {obj.getCntrType(), obj.getMrgRate(),obj.getMrgDtlId() } );
					}
					else {
						//hdrNo = jdbcTemplate.queryForObject(MrgQueryutil.select_hdr_NO,String.class);
						hdrNo = bean.getMrgHdrNo();

						jdbcTemplate.update(MrgQueryutil.SAVE_MRG_DTL,new Object[] {hdrNo, obj.getCntrType(), obj.getMrgRate() } );

						
					}
				 }
				///////
//				 quotationNo=jdbcTemplate.queryForObject(mrgQueryUtil.GENERATE_QUOTATION_NO, String.class);
				 */
//				 String UserEMpId = jdbcTemplate.queryForObject(LetterRequestQueryUtil.GET_EMP_ID, String.class,userDetails.getUserId());

					jdbcTemplate.update(MrgQueryutil.UPDATE_MRG_HDR_NEW,new Object[] {bean.getCustomer(),bean.getPol(),bean.getPod(),bean.getmrgDate(),bean.getValidTill(),userDetails.getUserId(),"C0001",bean.getOrigin(),bean.getFreight(),bean.getCurrencyName(),"COC",bean.getCustcategory(),bean.getFreeDays(),bean.getStatus(),bean.getAddress(),bean.getOtCharge(),bean.getAllowOtherPort(),bean.getSoc(),bean.getSpecial(),bean.getCargoType(),bean.getDetentionmrgType(),bean.getPot(),bean.getBltype(),bean.getServiceType(),bean.getCargoDesc(),bean.getFreightRemarks(),bean.getFreightRequested(),bean.getCargoRemarks(),bean.getDestination1(),bean.getClassval(),bean.getTemp(),bean.getVentsetting(),bean.getHumiditySetting(),bean.getIsMinimumAcceptableFreight(), bean.getmrgNo()});
					 
					UserLog userLogss = userlogDao.userLogForUpdate(oldbean.getMrgBean(),bean, bean.getmrgNo(), userDetails.getUserId());

					jdbcTemplate.update(MrgQueryutil.Delete_MRG_Dtl_NEW,new Object[] { bean.getmrgNo() });
					

					
						 int i=0,k=0;
						 for(MrgBean obj : bean.getMrgDtl()){
							 i++;
				

								int size=oldbean.getLmrgBean().size();
								
								if(k<size) {
									//UserLog userLog = userlogDao.userLogForUpdateMRGCost(k,oldbean.getLmrgBean().get(k).getChargeType(),
									//		oldbean.getLmrgBean().get(k).getConType(),oldbean.getLmrgBean().get(k).getQuotedRate(),
									//		oldbean.getLmrgBean().get(k),obj, bean.getmrgNo(),userDetails.getUserId(),oldbean.getLmrgBean().get(k).getQuotationDtlId());
									//System.out.println(k+"LOOP 1 userLogForUpdateCost==>...");
									}else {
									//	UserLog userLog = userlogDao.userLogForInsertUpdateCost(obj, bean.getmrgNo(),userDetails.getUserId() );
					
										//System.out.println(k+"LOOP 1 userLogForInsertUpdateCost==>...");
									}
								
							 
						 jdbcTemplate.update(MrgQueryutil.SAVE_MRG_DTL_NEW,new Object[] {bean.getmrgNo(),obj.getConType(),obj.getChargeType(),obj.getQuotedRate(),obj.getNoOfBox(),obj.getmrg(),i,obj.isHazardous(),obj.isEmpty(),obj.isOog(),obj.getFreeDays(),obj.getLocalCurrency(),obj.getVolume(),obj.getLocalchargFlag()});
						 
						 
						 k++;
						 }
						 
							jdbcTemplate.update(MrgQueryutil.Delete_MRG_Free_days_Dtl,new Object[] { bean.getmrgNo() });
							for(MrgBean obj : bean.getMrgFreeDaysDtl()){
						 		
								 jdbcTemplate.update(MrgQueryutil.SAVE_MRG_FREE_DAYS_DTL,new Object[] {bean.getmrgNo(),obj.getConType(),obj.getPolFreeDays(),obj.getPodFreeDays(),obj.getPolFreeDaysdemurrage(),obj.getPodFreeDaysdemurrage()} );

								 }
				
				rsBean.setSuccess(true);	
			}catch (Exception e) {
				rsBean.setMessage(e.getMessage());
				e.printStackTrace();
			}
			return rsBean;
		}
		
		@Override
		public MrgResultBean delete(String mrgId){
			// TODO Auto-generated method stub
			MrgResultBean rsBean =new MrgResultBean();
			rsBean.setSuccess(false);
			MrgBean objExchangerateBean =new MrgBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			MrgResultBean oldbean = getEdit(mrgId);

			try {

				jdbcTemplate.update(MrgQueryutil.delete_free_days_dtl, mrgId);
				jdbcTemplate.update(MrgQueryutil.delete_dtl_NEW, mrgId);
				jdbcTemplate.update(MrgQueryutil.delete_HDR_NEW, mrgId);
				rsBean.setSuccess(true);
				UserLog userLogss = userlogDao.userLogForDelete(oldbean.getMrgBean(), mrgId, userDetails.getUserId());
			} catch (Exception e) {
				e.printStackTrace();
			}
			return rsBean;
		}

		@Override
		public MrgResultBean deleteselectedRow(MrgDtlBean tmpDelList) throws Exception  {
			// TODO Auto-generated method stub
			MrgResultBean rsBean =new MrgResultBean();
			rsBean.setSuccess(false);
			//MrgBean objExchangerateBean =new MrgBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			try {
				Integer mrgId = tmpDelList.getMrgDtlId();
				
				jdbcTemplate.update(MrgQueryutil.delete_selected_row_dtl, mrgId);
				//jdbcTemplate.update(MrgQueryutil.delete_hdr, mrgId);
				rsBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return rsBean;
		}

		@Override
		public MrgResultBean getView(String mrgId) {
			// TODO Auto-generated method stub
			MrgResultBean rsBean =new MrgResultBean();
			MrgBean bean =new MrgBean();
			List<MrgBean> dtl =new ArrayList<>();
			List<MrgBean> dtlDay =new ArrayList<>();
			List<MrgBean> usrLog =new ArrayList<>();
			List<SelectivityBean> conTypeList =new ArrayList<>();

			try {
				
				 
				rsBean.setMrgBean( jdbcTemplate.queryForObject(MrgQueryutil.VIEW_HDR_NEW,
						new Object[] { mrgId },
						new BeanPropertyRowMapper<MrgBean>(MrgBean.class)));
				
				dtl =  jdbcTemplate.query(MrgQueryutil.VIEW_DTL_NEW,
						new Object[] { mrgId },
						new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
				dtlDay =  jdbcTemplate.query(MrgQueryutil.EDIT_FREEDAYS_DTL_NEW,
						new Object[] { mrgId },
						new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
				conTypeList =  jdbcTemplate.query(MrgQueryutil.GET_CON_TYPE,
						new Object[] { mrgId },
						new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

				usrLog =  jdbcTemplate.query(MrgQueryutil.log_detail,
						new Object[] { mrgId,mrgId,mrgId,mrgId },
						new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
				
				rsBean.setConTypeList(conTypeList);
				rsBean.setLmrgBean(dtl);
				rsBean.setMrgFreeDaysDtl(dtlDay);
				rsBean.setLmrgBeanUserLog(usrLog);
				
				if(rsBean.getMrgBean().getOrigin() != null && rsBean.getMrgBean().getOrigin() != "" && !rsBean.getMrgBean().getOrigin().equalsIgnoreCase("")) {
					rsBean.setLmrgBeanorigin(getdefaultchargeList(rsBean.getMrgBean().getOrigin(),"","Export",rsBean.getMrgBean().getDestination1()));

				}else {
					rsBean.setLmrgBeanorigin(getdefaultchargeList(rsBean.getMrgBean().getOrigin(),"","Export",rsBean.getMrgBean().getDestination1()));

				}
				if(rsBean.getMrgBean().getDestination1() != null && rsBean.getMrgBean().getDestination1() != "" && !rsBean.getMrgBean().getDestination1().equalsIgnoreCase("")) {
					rsBean.setLmrgBeandestination(getdefaultchargeList(rsBean.getMrgBean().getOrigin(),"","Import",rsBean.getMrgBean().getDestination1()));

				}else {
					rsBean.setLmrgBeandestination(getdefaultchargeList(rsBean.getMrgBean().getOrigin(),"","Import",rsBean.getMrgBean().getPod1()));

				}
				
			}catch (Exception e) {
				e.printStackTrace();
			}
			return rsBean;
		}

		@Override
		public MrgBean SendMailRRR(MrgBean bean) {
			MrgBean MrgBean = new MrgBean();
			String subject = "";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String tofail = "";
			try {
				Email email1 = new Email();
				StringBuffer st = new StringBuffer();
				StringBuffer sb = new StringBuffer();
				String logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";
				 
				MrgBean = jdbcTemplate.queryForObject(MrgQueryutil.VIEW_HDR_NEW,
						new Object[] { bean.getmrgNo() },
						new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
//				bean = oldbean.getSearatequotationBean();
//				String customerMailId  =  jdbcTemplate.queryForObject(InvoiceQueryUtil.GET_CUSTOMER_MAILID,String.class,MrgBean.getCustomer1());
				
				if(MrgBean.getOrigin()== null) {
					MrgBean.setOrigin("");
				}

				if(MrgBean.getDestination1() == null) {
					MrgBean.setDestination1("");
				}
				st.append("<html><body>");
				st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='left' ><FONT face=Verdana size=2 color='BLACK'><b>"
						+ "Hi,</b></FONT></td></tr><br>"
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
//						+ "MRG No-" +bean.getmrgNo()+ "</b></FONT></td></tr></TABLE><br> ");
				+ "Rate - " +bean.getmrgNo()+ "</b></FONT></td></tr></TABLE><br> ");

				// HEADER ...................................
				st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: #bad1f7;'>"
						+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>MRG No</b></font></TD>"
				/*+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Customer Name</b></font></TD>"*/
				/*+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Service </b></font></TD>"*/
				/*+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Currency</b></font></TD>"*/
				+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Origin	</b></font></TD>"
				+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>POL	</b></font></TD>"
				+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>POD	</b></font></TD>"
				+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Destination	</b></font></TD>"
			);

				
				sb.append("<html><body>");

//				boolean flag = false;
//				boolean flagSin = false;
//				String checkHub = "";
//				List<RateQuotationBean> lQuotationBean = new ArrayList<>();
//				lQuotationBean = jdbcTemplate.query(RateQuotationQueryUtil.EDIT_DTL,new Object[] { bean.getratequotationNo() },new BeanPropertyRowMapper<RateQuotationBean>(	RateQuotationBean.class));
//				oldbeanlog=jdbcTemplate.queryForObject(CallDetailsQueryUtil.EDIT_CALL_DETAILS_HDR,new BeanPropertyRowMapper<CallDetailsBean>(CallDetailsBean.class),callDetailsId);
		//for(RateQuotationBean ratebean :lQuotationBean) {
					st.append("<TR><TD align='center'  height='22'> <FONT face=Verdana size=2>"
							+ bean.getmrgNo() + "</font></TD>"
									/*+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
							+ MrgBean.getCustomer()+ "</font></TD>"*/
							+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
							/*+ bean.getServiceType()+ "</font></TD>"
									+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"*/
							/*+  bean.getCargoType()+ "</font></TD>"
									+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"*/
							+ MrgBean.getOrigin() + "</font></TD>"
							+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
							+ MrgBean.getPol() + "</font></TD>"
							+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
							+ MrgBean.getPod() + "</font></TD>"
							+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
							+ MrgBean.getDestination1()+ "</font></TD>");
				
		//}
//				flag = true;
//				email1.setSubject("New sales call created -" +"rrr");

				st.append("</table><br>");
				
				
				
				//////////////   ............................ detail ...................................
				
				st.append("<b> Freight Charges </b> <br>");

				st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: #bad1f7;'>"
						+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Charge Type</b></font></TD>"
				+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Container Type</b></font></TD>"
				+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Rate </b></font></TD>"
				+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Currency</b></font></TD>"
				/*+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Approved Rate	</b></font></TD>"*/
			);

				
				sb.append("<html><body>");

				boolean flag = false;
				boolean flagSin = false;
				String checkHub = "";
				List<MrgBean> lMrgBean = new ArrayList<>();
				List<MrgBean> lMrgBeanorigin = new ArrayList<>();
				List<MrgBean> lMrgBeanDest = new ArrayList<>();

				lMrgBean =  jdbcTemplate.query(MrgQueryutil.VIEW_DTL_NEW_FREIGHT_MAIL,
						new Object[] { bean.getmrgNo() },
						new BeanPropertyRowMapper<MrgBean>(MrgBean.class));//				oldbeanlog=jdbcTemplate.queryForObject(CallDetailsQueryUtil.EDIT_CALL_DETAILS_HDR,new BeanPropertyRowMapper<CallDetailsBean>(CallDetailsBean.class),callDetailsId);
		for(MrgBean ratebean :lMrgBean) {
			
			if(ratebean.getCurrencyName() == null) {
				ratebean.setCurrencyName("USD");
			}
			
					st.append("<TR><TD align='center'  height='22'> <FONT face=Verdana size=2>"
							+ ratebean.getChargeType() + "</font></TD>"
									+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
							+ ratebean.getConType()+ "</font></TD>"
							+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
							+ ratebean.getQuotedRate()+ "</font></TD>"
									+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
							+ ratebean.getCurrencyName() + "</font></TD>"
									/*+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
							+ ratebean.getApprovedRate() + "</font></TD>"*/);
				
		}
		
		
		st.append("</table><br>");	
		st.append("<b> Local Charges ("+MrgBean.getPol()+") </b> <br>");

		st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
				+ "<TR style='background-color: #bad1f7;'>"
				+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Charge Type</b></font></TD>"
		+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Container Type</b></font></TD>"
		+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Rate </b></font></TD>"
		+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Currency</b></font></TD>"
		/*+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Approved Rate	</b></font></TD>"*/
	);

//		List<MrgBean> lMrgBeanOrigin = new ArrayList<>();

		lMrgBeanorigin =  jdbcTemplate.query(MrgQueryutil.VIEW_DTL_NEW_ORIGIN_MAIL,
				new Object[] { bean.getmrgNo() },
				new BeanPropertyRowMapper<MrgBean>(MrgBean.class));//				oldbeanlog=jdbcTemplate.queryForObject(CallDetailsQueryUtil.EDIT_CALL_DETAILS_HDR,new BeanPropertyRowMapper<CallDetailsBean>(CallDetailsBean.class),callDetailsId);
for(MrgBean ratebean :lMrgBeanorigin) {
	
	if(ratebean.getCurrencyName() == null) {
		ratebean.setCurrencyName("USD");
	}
	
			st.append("<TR><TD align='center'  height='22'> <FONT face=Verdana size=2>"
					+ ratebean.getChargeType() + "</font></TD>"
							+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
					+ ratebean.getConType()+ "</font></TD>"
					+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
					+ ratebean.getQuotedRate()+ "</font></TD>"
							+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
					+ ratebean.getCurrencyName() + "</font></TD>"
							/*+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
					+ ratebean.getApprovedRate() + "</font></TD>"*/);
		
}
st.append("</table><br>");
		
st.append("<b>  Local Charges ("+MrgBean.getPod()+")  </b> <br>");



st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
		+ "<TR style='background-color: #bad1f7;'>"
		+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Charge Type</b></font></TD>"
+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Container Type</b></font></TD>"
+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Rate </b></font></TD>"
+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Currency</b></font></TD>"
/*+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>Approved Rate	</b></font></TD>"*/
);

//List<MrgBean> lMrgBeanDest = new ArrayList<>();

lMrgBeanDest =  jdbcTemplate.query(MrgQueryutil.VIEW_DTL_NEW_DESTINATION_MAIL,
		new Object[] { bean.getmrgNo() },
		new BeanPropertyRowMapper<MrgBean>(MrgBean.class));//				oldbeanlog=jdbcTemplate.queryForObject(CallDetailsQueryUtil.EDIT_CALL_DETAILS_HDR,new BeanPropertyRowMapper<CallDetailsBean>(CallDetailsBean.class),callDetailsId);
for(MrgBean ratebean :lMrgBeanDest) {

if(ratebean.getCurrencyName() == null) {
ratebean.setCurrencyName("USD");
}

	st.append("<TR><TD align='center'  height='22'> <FONT face=Verdana size=2>"
			+ ratebean.getChargeType() + "</font></TD>"
					+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
			+ ratebean.getConType()+ "</font></TD>"
			+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
			+ ratebean.getQuotedRate()+ "</font></TD>"
					+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
			+ ratebean.getCurrencyName() + "</font></TD>"
					/*+ "<TD align='center'  height='22'> <FONT face=Verdana size=2>"
			+ ratebean.getApprovedRate() + "</font></TD>"*/);

}
st.append("</table><br>");
				flag = true;
//				email1.setSubject("MRG -" +bean.getmrgNo());
				email1.setSubject("Rates for " +MrgBean.getPol() + " - "+ MrgBean.getPod());

//				st.append("</table><br>");
//				st.append(userDetails.getUserId()+"-"+userDetails.getUsername()+" has met new "+oldbeanlog.getCustomer()+".<br>");
//				st.append("Current Status is "+oldbeanlog.getCallstatus()+".<br>");
//						st.append("The next follow up date is  "+ibean.getDate()+" by assigned to "+ibean.getEmpid()+".<br>");
//						st.append(" Description :- " +ibean.getDescription()+"<br>");
				st.append("<br><b> </b><br><b> BAF surcharge as per MGO / VLSFO will be applicable on all direct / through / CYFO /FICY shipments sailing basis monthly advisory. swifly</b></body></html>");
				st.append("<br><b> </b><br><b> Rates are subject to space availability</b></body></html>");
				st.append("<br><b> </b><br><b> Rates quoted are in USD</b></body></html>");
				st.append("<br><b> </b><br><b> Rate Validity : 3 Days from the date of customer's acceptance. If there is no acceptance from customer within 3 days from offfer or bookings placed witin 15 days of offer, rates may differ.</b></body></html>");
				st.append("<br><b> </b><br><b> HAZ Shipments are subject to obtaining VO's approval from POL to POT and POT to POD</b></body></html>");
				st.append("<br><b> </b><br><b> OOG surcharge : 100% on slot kills - Direct Service</b></body></html>");
				st.append("<br><b> </b><br><b> Flexi Subject to OPS approval on brand and cargo. Rates to be offered at the time of booking - Direct Service</b></body></html>");

				st.append("<br><br><b>By, </b><br><b> Pricing team, swifly</b><br><img style='width:86px;height:33px;' src=" + logoImage + "></body></html>");
				//String from = "vikkisankar146@gmail.com";
			//	String ccid = "vikkisankar146@gmail.com";
				String assignedEamilId = userDetails.getEmail();
//				String assignedEamilId = "rohiniit.c@gmail.com";

				String toIds = assignedEamilId;
				String ccIds = "sgopes@gmail.com";
//				String bccmail = userDetails.getEmail();
			//	String toIds = "mayuri@athena-logistics.com,system@athena-logistics.com,prasad@athena-logistics.com,sachin@athena-logistics.com,"+assignedEamilId;
				String[] bcc = { "rohiniit.c@gmail.com" };
				String[] to = separtormailIds(toIds);
				String[] cc = separtormailIds(ccIds);
				tofail = toIds;
				email1.setFromEmailAddress("appsupport@marsaocean.com");
				email1.setCcEmailAddress(cc);
				email1.setToEmailAddress(to);
				email1.setBccEmailAddress(bcc);
				email1.setBodyHtml(st.toString());
				subject = email1.getSubject().toString();
				//MailUtility.sendMail(email1, "");
				String result =MailUtility.multiSmtpTDR(email1, "");
				 if(result.equalsIgnoreCase("")) {

						 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "MRG",userDetails.getUserId(),"Success",String.join(",", email1.getFromEmailAddress()),String.join(",",email1.getToEmailAddress()),String.join(",",email1.getCcEmailAddress()),String.join(",",email1.getBccEmailAddress()),email1.getSubject(),email1.getBodyHtml(),"");

				 }else {
					 
					 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "MRG", userDetails.getUserId(),"Failed",String.join(",", email1.getFromEmailAddress()),String.join(",",email1.getToEmailAddress()),String.join(",",email1.getCcEmailAddress()),String.join(",",email1.getBccEmailAddress()),email1.getSubject(),email1.getBodyHtml(),result);
				 }
//				MrgBean.setMessage("Mail Sent successfully to " +to+","+bcc );
				MrgBean.setMessage("Mail Sent successfully to " +toIds+"" );

				MrgBean.setSuccess(true);
				Date todaydate = new Date();
				SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				//RateQuotationDaoImpl rrrbean = new RateQuotationDaoImpl();
				// boolean succ =rrrbean.sendmailLog("MRG",String.valueOf(format1.format(todaydate)),"appsupport@marsaocean.com",toIds ,"Success",subject);
			
			}catch(Exception e) {
				e.printStackTrace();
				MrgBean.setMessage("Mail Sent Faild !");
				MrgBean.setSuccess(false);
				Date todaydate = new Date();
				SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			//	RateQuotationDaoImpl rrrbean = new RateQuotationDaoImpl();
			//	boolean succ =rrrbean.sendmailLog("MRG",String.valueOf(format1.format(todaydate)),"appsupport@marsaocean.com",tofail ,"Falied",subject);
			
			}
			return MrgBean;
}

public static String[] separtormailIds(String toAdd) throws Exception {

	String[] str = toAdd.split(",");
	return str;
}

@Override
public List<MrgBean> getdefaultchargeList(String pol, String crnyName, String type, String pod) {
	
	List<MrgBean> listBean = new ArrayList<MrgBean>(); 
	
	try{ 
		String query = "";
			
			String cargoName = jdbcTemplate.queryForObject("select string_agg(commodity,',') from commodity  where active = 'Y' ",String.class);
			
		if(type.equalsIgnoreCase("Export")) {
			query = "select surname as chargeType,localcurrency as currencyName,containertype as conType,amount as quotedRate,hazardous,oog,cargoType as cargoType from local_cost_matrix_origin(?,?)";
		}else if(type.equalsIgnoreCase("Import")){
			query = "select surname as chargeType,localcurrency as currencyName,containertype as conType,amount as quotedRate,hazardous,oog,cargoType as cargoType from local_cost_matrix_destination_with_cont_type(?,?,null,'"+pod+"')";
		}
		
		listBean = jdbcTemplate.query(query, new Object[] {pol,crnyName},new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
		
		
		
	}catch(Exception e){
		e.printStackTrace();
	}		
	
	return listBean;
}

@Override
public MrgResultBean insertImport(List<MrgBean> ListBean) throws Exception {
	MrgResultBean rsBean = new MrgResultBean();
	rsBean.setSuccess(false);
	MrgBean objExchangerateBean =new MrgBean();
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	List<MrgBean> datebean = new ArrayList<MrgBean>();
	String hdrNo = "";
	int totalInsertCount = 0;
	int totalUpdateCount = 0;
	try {
		
		for(MrgBean bean : ListBean) {		
			Integer count = 0 ;
			boolean success = false;
			String query = MrgQueryutil.GET_PORT_PAIR_COUNT_VALID;
			String query1 = MrgQueryutil.GET_PORT_PAIR_MRG_NO_VALID;

			count = jdbcTemplate.queryForObject(query, Integer.class, bean.getPol().trim(),bean.getPod().trim(),bean.getValidTill().trim());

			if (count > 0) {
				String mrgNo = jdbcTemplate.queryForObject(query1, String.class, bean.getPol().trim(),bean.getPod().trim(),bean.getValidTill().trim());


				MrgResultBean oldbean = getEdit(mrgNo);

				jdbcTemplate.update(MrgQueryutil.UPDATE_MRG_HDR_NEW,new Object[] {bean.getCustomer(),bean.getPol().trim(),bean.getPod().trim(),bean.getmrgDate().trim(),bean.getValidTill().trim(),userDetails.getUserId(),"C0001",bean.getOrigin(),bean.getFreight(),bean.getCurrencyName(),"COC",bean.getCustcategory(),bean.getFreeDays(),bean.getStatus(),bean.getAddress(),bean.getOtCharge(),bean.getAllowOtherPort(),bean.getSoc(),bean.getSpecial(),bean.getCargoType(),bean.getDetentionmrgType(),bean.getPot(),bean.getBltype(),bean.getServiceType(),bean.getCargoDesc(),bean.getFreightRemarks(),bean.getFreightRequested(),bean.getCargoRemarks(),bean.getDestination1(),bean.getClassval(),bean.getTemp(),bean.getVentsetting(),bean.getHumiditySetting(),bean.getIsMinimumAcceptableFreight(),mrgNo});
				 
				UserLog userLogss = userlogDao.userLogForUpdate(oldbean.getMrgBean(),bean, mrgNo, userDetails.getUserId());

				jdbcTemplate.update(MrgQueryutil.Delete_MRG_Dtl_NEW,new Object[] { mrgNo });
				

				
					 int i=0;
					 for(MrgBean obj : bean.getMrgDtl()){
						 i++;
			
					 jdbcTemplate.update(MrgQueryutil.SAVE_MRG_DTL_NEW,new Object[] {mrgNo,obj.getConType(),obj.getChargeType(),obj.getQuotedRate(),obj.getNoOfBox(),obj.getmrg(),i,obj.isHazardous(),obj.isEmpty(),obj.isOog(),obj.getFreeDays(),obj.getLocalCurrency(),obj.getVolume(),obj.getLocalchargFlag()});

					 }
					 
						jdbcTemplate.update(MrgQueryutil.Delete_MRG_Free_days_Dtl,new Object[] { mrgNo });
						for(MrgBean obj : bean.getMrgFreeDaysDtl()){
					 		
							 jdbcTemplate.update(MrgQueryutil.SAVE_MRG_FREE_DAYS_DTL,new Object[] {mrgNo,obj.getConType(),obj.getPolFreeDays(),obj.getPodFreeDays(),obj.getPolFreeDaysdemurrage(),obj.getPodFreeDaysdemurrage()} );

							 }
			
			rsBean.setSuccess(true);	
			totalUpdateCount++;
//				success = false;
//				rsBean.setMessage("Data for same port pair with same validity Exists! " + "POL:"+bean.getPol() + " POD: " + bean.getPod() + "  Validity:"+ bean.getValidTill());
			
			} else {
				success = true;

			
			
		hdrNo = jdbcTemplate.queryForObject("select * from mrgsequence()",String.class);

//		jdbcTemplate.update(MrgQueryutil.SAVE_MRG_HDR,new Object[] { hdrNo,bean.getServiceType(),bean.getFromDate(),bean.getToDate(),bean.getOrigin(),bean.getCustomer() ,bean.getPol(),bean.getPod(),userDetails.getUserId() });
//		for(MrgDtlBean obj : bean.getMrgDetailList() ){
//			jdbcTemplate.update(MrgQueryutil.SAVE_MRG_DTL,new Object[] {hdrNo, obj.getCntrType(), obj.getMrgRate() } );
//		 }
		
		
		
//			 quotationNo=jdbcTemplate.queryForObject(mrgQueryUtil.GENERATE_QUOTATION_NO, String.class);
			 
			 String value ="Insert";
//			 InsertErrorLog(quotationNo, value);
			 String UserEMpId = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_EMP_ID, String.class,userDetails.getUserId());

			jdbcTemplate.update(MrgQueryutil.SAVE_MRG_HDR_NEW,new Object[] {hdrNo,bean.getCustomer(),bean.getPol().trim(),bean.getPod().trim(),bean.getmrgDate().trim(),bean.getValidTill().trim(),bean.getStatus(),userDetails.getUserId(),"C0001",bean.getOrigin(),bean.getCustomerType(),bean.getFreight(),bean.getCurrencyName(),"COC",bean.getCustcategory(),bean.getFreeDays(),bean.getAddress(),bean.getOtCharge(),bean.getAllowOtherPort(),bean.getSoc(),bean.getSpecial(),bean.getCargoType(),bean.getDetentionmrgType(),bean.getPot(),bean.getBltype(),bean.getServiceType(),bean.getCargoDesc(),bean.getFreightRemarks(),bean.getFreightRequested(),bean.getCargoRemarks(),bean.getDestination1(),bean.getClassval(),bean.getTemp(),bean.getVentsetting(),bean.getHumiditySetting(),bean.getIsMinimumAcceptableFreight()});
			 
			 
			
				 int i=0;
				 for(MrgBean obj : bean.getMrgDtl()){
					 i++;
		
				 jdbcTemplate.update(MrgQueryutil.SAVE_MRG_DTL_NEW,new Object[] {hdrNo,obj.getConType(),obj.getChargeType(),obj.getQuotedRate(),obj.getNoOfBox(),obj.getmrg(),i,bean.isHazflag(),obj.isEmpty(),bean.isOogflag(),obj.getFreeDays(),obj.getLocalCurrency(),obj.getVolume(),obj.getLocalchargFlag()});

				 }
				 
				 for(MrgBean obj : bean.getMrgFreeDaysDtl()){
 		
				 jdbcTemplate.update(MrgQueryutil.SAVE_MRG_FREE_DAYS_DTL,new Object[] {hdrNo,obj.getConType(),obj.getPolFreeDays(),obj.getPodFreeDays(),obj.getPolFreeDaysdemurrage(),obj.getPodFreeDaysdemurrage()} );

				 }
				 
				 rsBean.setSuccess(true);
				 totalInsertCount++;
	}
		}
		rsBean.setTotalImportCount(totalInsertCount);
		rsBean.setTotalUpdateCount(totalUpdateCount);
	}catch (Exception e) {
		rsBean.setTotalImportCount(totalInsertCount);
		rsBean.setTotalUpdateCount(totalUpdateCount);
		rsBean.setSuccess(false);
		rsBean.setMessage(e.getMessage());
		e.printStackTrace();
	}
	return rsBean;
}

@Override
public List<MrgBean> getFeederDetail(String pol, String pod,String validfrom,String validTill) {
	
	List<MrgBean> listBean = new ArrayList<MrgBean>(); 
	
	try{
//		String query = " select dtl.surcharge as chargeType, container_type as conType ,currency as localCurrency ,rate as quotedRate,hazardous as hazardous ,oog as oog from slot_purchase_dtl dtl where pod = ? and  pol = ? ";
		String query = "select distinct surcharge as chargeType,(select sur_name from surcharge_master  where sur_code  = surcharge) chargeTypeName, contype as conType,  \r\n" + 
				"				 	case when contype = 'D20' then ofd20 else   \r\n" + 
				"				 	case when contype = 'D40H' then ofd40 else   \r\n" + 
				"				 	0 end   \r\n" + 
				"				 	end     \r\n" + 
				"				   \r\n" + 
				"				 	as quotedRate , to_date(validfrom,'dd/mm/yyyy'),to_date(validto,'dd/mm/yyyy') from feeder_rates1()  where pod = ? and  pol = ? and to_date(?,'dd/mm/yyyy') between to_date(validfrom,'dd/mm/yyyy') and to_date(validto,'dd/mm/yyyy') "; 
		listBean = jdbcTemplate.query(query, new Object[] {pod,pol,validTill},new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
		
		
		
	}catch(Exception e){
		e.printStackTrace();
	}		
	
	return listBean;
}

@Override
public MrgBean getMRGno(String pol, String pod) {
	
	MrgBean MrgBean = new MrgBean(); 
	
	try{
		String query = " select mrg_no from mrg_hdr_new  where pol_id = ?  and pod_id = ? order by valid_till desc limit 1";
		String query1 = " select count(*) from mrg_hdr_new  where pol_id = ?  and pod_id = ? ";
		String mrgNo = "";
		int count = jdbcTemplate.queryForObject(query1,Integer.class, pol,pod);
		if(count > 0) {
			mrgNo =  jdbcTemplate.queryForObject(query,String.class, pol,pod);
		}
		MrgBean.setMrgNewNo(mrgNo);
		
		
		
	}catch(Exception e){
		e.printStackTrace();
	}		
	
	return MrgBean;
}

@Override
public MrgBean viewFilter(MrgBean bean) {
	// TODO Auto-generated method stub
//	MrgResultBean rsBean =new MrgResultBean();
	MrgBean returnbean =new MrgBean();
	List<MrgBean> dtl =new ArrayList<>();
	List<MrgBean> dtlorigin =new ArrayList<>();
	List<MrgBean> dtldestination =new ArrayList<>();

	List<MrgBean> dtlDay =new ArrayList<>();
	List<SelectivityBean> conTypeList =new ArrayList<>();

	try {

		 
		returnbean = jdbcTemplate.queryForObject(MrgQueryutil.VIEW_HDR_NEW,
				new Object[] { bean.getmrgNo() },	new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
		
				 String query =MrgQueryutil.VIEW_DTL_NEW;
				 String query1 =MrgQueryutil.VIEW_DTL_NEW_TOTAL;

				 String queryOrigin =MrgQueryutil.VIEW_DTL_NEW_ORIGIN;
				 String queryOrigin1 =MrgQueryutil.VIEW_DTL_NEW_TOTAL_ORIGIN;

				 String queryDestination =MrgQueryutil.VIEW_DTL_NEW_DESTINATION;
				 String queryDestination1 =MrgQueryutil.VIEW_DTL_NEW_TOTAL_DESTINATION;
				 
//				 if(bean.getContainerType() != null) {
//					 query = query + " and container_type_code = '"+ bean.getContainerType()+"'";
//				 }
//				 if(bean.isHaz() != false) {
//					 query = query + "and charge_type_code ='SC0011' ";
//				 }
//				 if(bean.isRfr() != false) {
//					 query = query + "and charge_type_code ='SC0200' ";
//				 }
//				 if(bean.isOognew() != false) {
//					 query = query + "and charge_type_code in ('SC0117','SC0030') ";
//				 }
				 
//				 0000
				 if(bean.getContainerType() == null  && bean.isHaz() == false && bean.isRfr() == false && bean.isOognew()== false) {
//					 query = query + " and container_type_code = '"+ bean.getContainerType()+"' and and charge_type_code not in ('SC0011') and and charge_type_code not in ('SC0200')"
//					 		+ "and charge_type_code not in ('SC0117','SC0030') ";
					 query = query ;
				 }
//	              0001
				 if(bean.getContainerType() == null && bean.isHaz() == false && bean.isRfr() == false && bean.isOognew()== true) {
					 query = query +" and charge_type_code not in ('SC0011') and  charge_type_code not in ('SC0200')"
						 		+ "and charge_type_code  in ('SC0117','SC0030') ";
					 query1 = query1 +" and charge_type_code not in ('SC0011') and  charge_type_code not in ('SC0200')"
						 		+ "and charge_type_code  in ('SC0117','SC0030') ";
					 queryOrigin = queryOrigin +" and charge_type_code not in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 queryOrigin1 = queryOrigin1 +" and surcharge not in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 queryDestination = queryDestination +" and charge_type_code not in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 queryDestination1= queryDestination1 +" and surcharge not in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 }
//				 0010
				 if(bean.getContainerType() == null && bean.isHaz() == false && bean.isRfr() == true && bean.isOognew()== false) {
					 query = query +" and charge_type_code not in ('SC0011') and  charge_type_code not in ('SC0200')"
						 		+ "and charge_type_code  in ('SC0117','SC0030') ";
					 query1 = query1 +" and charge_type_code not in ('SC0011') and  charge_type_code not in ('SC0200')"
						 		+ "and charge_type_code  in ('SC0117','SC0030') ";
					 queryOrigin = queryOrigin +" and surcharge not in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 queryOrigin1 = queryOrigin1 +" and surcharge not in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 queryDestination = queryDestination +" and surcharge not in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 queryDestination1 = queryDestination1 +" and surcharge not in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 }
//				 0011
				 if(bean.getContainerType() == null && bean.isHaz() == false && bean.isRfr() == true && bean.isOognew()== true) {
					 query = query +" and charge_type_code not in ('SC0011') and  charge_type_code  in ('SC0200')"
						 		+ "and charge_type_code  in ('SC0117','SC0030') ";
					 query1 = query1 +" and charge_type_code not in ('SC0011') and  charge_type_code  in ('SC0200')"
						 		+ "and charge_type_code  in ('SC0117','SC0030') ";
					 queryOrigin = queryOrigin +" and surcharge not in ('SC0011') and  surcharge  in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 queryOrigin1 = queryOrigin1 +" and surcharge not in ('SC0011') and  surcharge  in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 queryDestination = queryDestination +" and surcharge not in ('SC0011') and  surcharge  in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 queryDestination1 = queryDestination1 +" and surcharge not in ('SC0011') and  surcharge  in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
						 }
//				 0100
				 if(bean.getContainerType() == null && bean.isHaz() == true && bean.isRfr() == false && bean.isOognew()== false) {
					 query = query +" and charge_type_code  in ('SC0011') and  charge_type_code not in ('SC0200')"
						 		+ "and charge_type_code not in ('SC0117','SC0030') ";
					 query1 = query1 +" and charge_type_code  in ('SC0011') and  charge_type_code not in ('SC0200')"
						 		+ "and charge_type_code not in ('SC0117','SC0030') ";
					 queryOrigin = queryOrigin +" and surcharge  in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge  not in ('SC0117','SC0030') ";
					 queryOrigin1 = queryOrigin1 +" and surcharge  in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge not in ('SC0117','SC0030') ";
					 queryDestination = queryDestination +" and surcharge  in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge not in ('SC0117','SC0030') ";
					 queryDestination1 = queryDestination1 +" and surcharge  in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge not in ('SC0117','SC0030') ";
					 }
//				 0101
				 if(bean.getContainerType() == null && bean.isHaz() == true && bean.isRfr() == false && bean.isOognew()== true) {
					 query = query +" and charge_type_code  in ('SC0011') and  charge_type_code not in ('SC0200')"
						 		+ "and charge_type_code  in ('SC0117','SC0030') ";
					 query1 = query1 +" and charge_type_code  in ('SC0011') and  charge_type_code not in ('SC0200')"
						 		+ "and charge_type_code  in ('SC0117','SC0030') ";
					 queryOrigin = queryOrigin +" and surcharge  in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge   in ('SC0117','SC0030') ";
					 queryOrigin1 = queryOrigin1 +" and surcharge  in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 queryDestination = queryDestination +" and surcharge  in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 queryDestination1 = queryDestination1 +" and surcharge  in ('SC0011') and  surcharge not in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 }
//				 0111
				 if(bean.getContainerType() == null && bean.isHaz() == true && bean.isRfr() == true && bean.isOognew()== true) {
					 query = query +" and charge_type_code  in ('SC0011') and  charge_type_code  in ('SC0200')"
						 		+ "and charge_type_code  in ('SC0117','SC0030') ";
					 query1 = query1 +" and charge_type_code  in ('SC0011') and  charge_type_code  in ('SC0200')"
						 		+ "and charge_type_code  in ('SC0117','SC0030') ";
					 queryOrigin = queryOrigin +" and surcharge  in ('SC0011') and  surcharge  in ('SC0200')"
						 		+ "and surcharge   in ('SC0117','SC0030') ";
					 queryOrigin1 = queryOrigin1 +" and surcharge  in ('SC0011') and  surcharge  in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 queryDestination = queryDestination +" and surcharge  in ('SC0011') and  surcharge  in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 queryDestination1 = queryDestination1 +" and surcharge  in ('SC0011') and  surcharge  in ('SC0200')"
						 		+ "and surcharge  in ('SC0117','SC0030') ";
					 
				 }
//				 1000
				 if(bean.getContainerType() != null && bean.isHaz() == false && bean.isRfr() == false && bean.isOognew()== false) {
					 query = query + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code not in ('SC0011') and  charge_type_code not in ('SC0200') "
					 		+ "and charge_type_code not in ('SC0117','SC0030')";
					 query1= query1 + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code not in ('SC0011') and  charge_type_code not in ('SC0200') "
						 		+ "and charge_type_code not in ('SC0117','SC0030')";
					 queryOrigin= queryOrigin + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 queryOrigin1= queryOrigin1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 queryDestination= queryDestination + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 queryDestination1 = queryDestination1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 
				 }
//				 1001
				 if(bean.getContainerType() != null && bean.isHaz() == false && bean.isRfr() == false && bean.isOognew()== true) { 
					 query = query + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code not in ('SC0011') and  charge_type_code not in ('SC0200') "
					 		+ "and charge_type_code  in ('SC0117','SC0030')";
					 query1 = query1 + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code not in ('SC0011') and  charge_type_code not in ('SC0200') "
						 		+ "and charge_type_code  in ('SC0117','SC0030')";
					 queryOrigin= queryOrigin + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 queryOrigin1= queryOrigin1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 queryDestination= queryDestination + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 queryDestination1 = queryDestination1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 
				 }

//				 1010
				 if(bean.getContainerType() != null && bean.isHaz() == false && bean.isRfr() == true && bean.isOognew()== false) {
					 query = query + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code not in ('SC0011') and  charge_type_code  in ('SC0200') "
						 		+ "and charge_type_code not in ('SC0117','SC0030')";
					 query1 = query1 + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code not in ('SC0011') and  charge_type_code  in ('SC0200') "
						 		+ "and charge_type_code not in ('SC0117','SC0030')";
					 queryOrigin= queryOrigin + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 queryOrigin1= queryOrigin1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge not  in ('SC0117','SC0030')";
					 queryDestination= queryDestination + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 queryDestination1 = queryDestination1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 
				 }
//				 1011
				 if(bean.getContainerType() != null && bean.isHaz() == false && bean.isRfr() == true && bean.isOognew()== true) {
					 query = query + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code not in ('SC0011') and  charge_type_code  in ('SC0200') "
						 		+ "and charge_type_code  in ('SC0117','SC0030')";
					 query1 = query1 + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code not in ('SC0011') and  charge_type_code  in ('SC0200') "
						 		+ "and charge_type_code  in ('SC0117','SC0030')";
					 queryOrigin= queryOrigin + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 queryOrigin1= queryOrigin1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 queryDestination= queryDestination + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 queryDestination1 = queryDestination1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge not in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 
				 }

//				 1100
				 if(bean.getContainerType() != null && bean.isHaz() == true && bean.isRfr() == false && bean.isOognew()== false) {
					 query = query + " and container_type_code = '"+ bean.getContainerType()+"' or charge_type_code  in ('SC0011') and  charge_type_code not in ('SC0200') "
						 		+ "and charge_type_code not  in ('SC0117','SC0030')";
					 query1 = query1 + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code  in ('SC0011') and  charge_type_code not in ('SC0200') "
						 		+ "and charge_type_code  not   in ('SC0117','SC0030')";
					 queryOrigin= queryOrigin + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 queryOrigin1= queryOrigin1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 queryDestination= queryDestination + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 queryDestination1 = queryDestination1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 
				 }
//				 1101
				 if(bean.getContainerType() != null && bean.isHaz() == true && bean.isRfr() == false && bean.isOognew()== true) {
					 query = query + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code  in ('SC0011') and  charge_type_code not in ('SC0200') "
						 		+ "and charge_type_code  in ('SC0117','SC0030')";
					 query1 = query1 + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code  in ('SC0011') and  charge_type_code not in ('SC0200') "
						 		+ "and charge_type_code  in ('SC0117','SC0030')";
					 queryOrigin= queryOrigin + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 queryOrigin1= queryOrigin1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 queryDestination= queryDestination + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 queryDestination1 = queryDestination1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge not in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 
				 }
//				 1110
				 if(bean.getContainerType() != null && bean.isHaz() == true && bean.isRfr() == true && bean.isOognew()== false) {
					 query = query + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code  in ('SC0011') and  charge_type_code  in ('SC0200') "
						 		+ "and charge_type_code not in ('SC0117','SC0030')";
					 query1 = query1 + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code  in ('SC0011') and  charge_type_code  in ('SC0200') "
						 		+ "and charge_type_code not in ('SC0117','SC0030')";
					 queryOrigin= queryOrigin + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 queryOrigin1= queryOrigin1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 queryDestination= queryDestination + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 queryDestination1 = queryDestination1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge not in ('SC0117','SC0030')";
					 
				 }
//				 1111
				 if(bean.getContainerType() != null && bean.isHaz() == true && bean.isRfr() == true && bean.isOognew()== true) {
					 query = query + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code  in ('SC0011') and  charge_type_code  in ('SC0200') "
						 		+ "and charge_type_code  in ('SC0117','SC0030')";
					 query1 = query1 + " and container_type_code = '"+ bean.getContainerType()+"' and charge_type_code  in ('SC0011') and  charge_type_code  in ('SC0200') "
						 		+ "and charge_type_code  in ('SC0117','SC0030')";
					 queryOrigin= queryOrigin + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 queryOrigin1= queryOrigin1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 queryDestination= queryDestination + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 queryDestination1 = queryDestination1 + " and containertype = '"+ bean.getContainerType()+"' and surcharge  in ('SC0011') and  surcharge  in ('SC0200') "
						 		+ "and surcharge  in ('SC0117','SC0030')";
					 
				 }
				 
				 
				 
		dtl =  jdbcTemplate.query(query,new Object[] { bean.getmrgNo() },new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
		double total =  jdbcTemplate.queryForObject(query1,Double.class,bean.getmrgNo());
		double totalorg = 0;
		double totaldest = 0;
		
		if(returnbean.getOrigin() != null && returnbean.getOrigin() != "" && !returnbean.getOrigin().equalsIgnoreCase("")) {
			dtlorigin = jdbcTemplate.query(queryOrigin,new Object[] {returnbean.getOrigin() ,"Export"},new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
			totalorg =  jdbcTemplate.queryForObject(queryOrigin1,Double.class,returnbean.getOrigin() ,"Export");
		}else {
//			dtlorigin = getdefaultchargeList(returnbean.getPol1(),"","Export");
			dtlorigin = jdbcTemplate.query(queryOrigin,new Object[] {returnbean.getPol1() ,"Export"},new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
			totalorg =  jdbcTemplate.queryForObject(queryOrigin1,Double.class,returnbean.getPol1() ,"Export");
		}
		if(returnbean.getDestination1() != null && returnbean.getDestination1() != "" && !returnbean.getDestination1().equalsIgnoreCase("")) {
//			dtldestination = getdefaultchargeList(returnbean.getDestination1(),"","Import");
			dtldestination = jdbcTemplate.query(queryDestination,new Object[] {returnbean.getDestination1(),"Import"},new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
			totaldest =  jdbcTemplate.queryForObject(queryDestination1,Double.class,returnbean.getDestination1(),"Import");

		}else {
			dtldestination = jdbcTemplate.query(queryDestination,new Object[] {returnbean.getPod1(),"Import"},new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
			totaldest =  jdbcTemplate.queryForObject(queryDestination1,Double.class,returnbean.getPod1(),"Import");

		}
		
		
		
		returnbean.setFilterTotal(total);
		returnbean.setFilterTotalorigin(totalorg);
		returnbean.setFilterTotaldest(totaldest);
		returnbean.setMrgDtl(dtl);
		returnbean.setMrgDtlorigin(dtlorigin);
		returnbean.setMrgDtldestination(dtldestination);
		
	}catch (Exception e) {
		e.printStackTrace();
	}
	return returnbean;
}

@Override
public MrgBean pdfExport(List<MrgBean> list, String exportFilesPath) {
	// TODO Auto-generated method stub
	return null;
}

@Override
public MrgBean SendBulkMail(MrgBean bean) {
	// TODO Auto-generated method stub
	return null;
}

@Override
public List<MrgBean> getMRG_VIEW_DETAILS(MrgBean MrgBean) {
	List<MrgBean> list = new ArrayList<>();
	List<MrgDtlBean> mrgDetailList = new ArrayList<>();

try {

	String query = MrgQueryutil.GET_MRG_VIEW_LIST;
	String queryNew = MrgQueryutil.GET_MRG_VIEW_LIST_NEW;

	if(MrgBean.getPod() != null && MrgBean.getPod() != "") {
		query+=" and pod ='"+MrgBean.getPod()+"'";
		queryNew+=" and pod ='"+MrgBean.getPod()+"'";

	}
	if(MrgBean.getPol() != null && MrgBean.getPol() != "") {
		query+=" and pol='"+MrgBean.getPol()+"'";
		queryNew+=" and pol='"+MrgBean.getPol()+"'";

	}
	if(MrgBean.getRegion() != null && MrgBean.getRegion() != "") {
		query+=" and region_code='"+MrgBean.getRegion()+"'";
		queryNew+=" and region_code='"+MrgBean.getRegion()+"'";

	}
	if(MrgBean.getCountry() != null && MrgBean.getCountry() != "") {
		query+=" and port_master.country_code ='"+MrgBean.getCountry()+"'";
		queryNew+=" and port_master.country_code ='"+MrgBean.getCountry()+"'";

	}
	if(MrgBean.getFromDate() != null && MrgBean.getFromDate() != "") {
		query+=" and to_date('"+MrgBean.getFromDate()+"','dd/mm/yyy') between mrg_date and to_date(valid_till,'dd/mm/yyy')";
		queryNew+=" and to_date('"+MrgBean.getFromDate()+"','dd/mm/yyy') between mrg_date and to_date(valid_till,'dd/mm/yyy')";

	}
	if(MrgBean.getToDate() != null && MrgBean.getToDate() != "") {
		query+=" and to_date('"+MrgBean.getToDate()+"','dd/mm/yyy') between  mrg_date and to_date(valid_till,'dd/mm/yyy') ";
		queryNew+=" and to_date('"+MrgBean.getToDate()+"','dd/mm/yyy') between  mrg_date and to_date(valid_till,'dd/mm/yyy') ";

	}
	
	query+=" order by pol,pod asc " ;
	list = jdbcTemplate.query(query,new BeanPropertyRowMapper<MrgBean>(MrgBean.class));

	queryNew+= " group by pol,pod,valid_till  order by pol,pod asc ";
	mrgDetailList = jdbcTemplate.query(queryNew,new BeanPropertyRowMapper<MrgDtlBean>(MrgDtlBean.class));
	
	list.get(0).setMrgDetailList(mrgDetailList);


}catch(Exception e) {
	
}
return list;
}

@Override
public MrgResultBean uploadInsert(MrgBean bean) throws Exception {
	MrgResultBean MrgResultBean = new MrgResultBean();
	try {

		jdbcTemplate.update(MrgQueryutil.SAVE_UPLOAD_DATA,new Object[] {bean.getButtonName(),bean.getFileName(),bean.getFilePath(),bean.getIpAddress(),bean.getUploadedBy() ,bean.getUploadedDate()});
		MrgResultBean.setSuccess(true);
		 
	}catch(Exception e) {
		e.printStackTrace();
	}
	return MrgResultBean;
}

@Override
public  List<MrgBean> getmrgLog() {
	 List<MrgBean> bean =new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	try {
		String where  = "";
		String query = MrgQueryutil.GET_MRG_UPLOAD_LOG;
//		if("Y".equalsIgnoreCase(userDetails.getIsVendor())) {
//			query+=" where   mrg_upload_log.uploaded_by in ("+userDetails.getUserId()+")";
//		}else {
//			query += " where  1 = 1 ";
//		}
			
		bean =  jdbcTemplate.query(query,new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
		
	}catch (Exception e) {
		e.printStackTrace();
	}
	return bean;
}

@Override
public List<MrgBean> GETMRG_VIEW_DETAILS_NEW( List<MrgBean> beanList) {
	List<MrgBean> list = new ArrayList<>();
	List<MrgDtlBean> mrgDetailList = new ArrayList<>();
try {
	List<String> mrgList = new ArrayList<>();

	String query = MrgQueryutil.GET_MRG_VIEW_LIST;
	String queryNew = MrgQueryutil.GET_MRG_VIEW_LIST_NEW;
	

	for (MrgBean MrgBean : beanList) {
		if (MrgBean.isSelect()) {
			mrgList.add(MrgBean.getMrgHdrNo());
		}
	}

//	String voyage = VoyList.toString().replace("[", "").replace("]", "").replace("',' "',' "','");
	String MRGNO= StringUtils.join(mrgList, "','");
	MRGNO = "'" + MRGNO + "'";

	if(MRGNO != null && MRGNO != "") {
		query+=" and mrgNo in ("+MRGNO+")";
		queryNew +=" and mrgNo in ("+MRGNO+")";
	}
	query+=" order by pol,pod asc " ;
	queryNew+= " group by pol,pod,valid_till  order by pol,pod asc ";
	list = jdbcTemplate.query(query,new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
	mrgDetailList = jdbcTemplate.query(queryNew,new BeanPropertyRowMapper<MrgDtlBean>(MrgDtlBean.class));
	
	list.get(0).setMrgDetailList(mrgDetailList);
	//System.out.println("query "+ query);
	//System.out.println("queryNew "+ queryNew);
}catch(Exception e) {
	
}
return list;
}

@Override
public MrgResultBean searchList(MrgBean bean) {
	MrgResultBean rsbean = new MrgResultBean();
	try {

		// TODO Auto-generated method stub
		MrgResultBean rsBean =new MrgResultBean();
//		MrgBean bean =new MrgBean();
		List<MrgBean> dtl =new ArrayList<>();
		List<MrgBean> dtlDay =new ArrayList<>();
		List<SelectivityBean> conTypeList =new ArrayList<>();

		try {

			rsBean.setMrgBean( jdbcTemplate.queryForObject(MrgQueryutil.VIEW_HDR_NEW,
					new Object[] { bean.getmrgNo() },
					new BeanPropertyRowMapper<MrgBean>(MrgBean.class)));
			
			
			String query = MrgQueryutil.VIEW_DTL_NEW;

			query = query + "and container_type_code = '"+bean.getConType()+"'";
			
			

			query = query + "and charge_type_code  not in ('SC0011') and charge_type_code not in ('SC0388') and charge_type_code not in ('SC0030') ";
			if(bean.isHaz()) 
				query = query + " union \r\n" + 
						"  \r\n" + 
						"SELECT mrg_dtl_id as quotationDtlId,mrg as mrg,container_type_code as conType, (select sur_name from surcharge_master where sur_code  = charge_type_code)  as chargeType,charge_type_code as chargeType1 ,s.sur_name as chargeHeads1, quoted_rate as quotedRate,case when is_hazardous is false then 'No' when is_hazardous is true then 'Yes' end as name,no_of_box as noOfBox, is_hazardous as hazardous,is_empty as empty,is_oog as oog, freedays,(select currency_name from currency_master where  currency_code  = local_currency)  as currencyName ,local_currency localCurrency ,volume as volume , case when  approved_rate is null then counter_offer_rate else  approved_rate end  as approvedRate ,localcharge_flag  as localchargFlag  FROM mrg_dtl_new q inner join surcharge_master s on s.sur_code=q.charge_type_code where mrg_no='"+bean.getmrgNo() +"'\r\n" + 
						"and container_type_code = '"+bean.getConType()+"'and \r\n" + 
						"charge_type_code  in ('SC0011')  ";
				
			if(bean.isRfr()) 
				query = query + " union \r\n" + 
						"\r\n" + 
						"SELECT mrg_dtl_id as quotationDtlId,mrg as mrg,container_type_code as conType, (select sur_name from surcharge_master where sur_code  = charge_type_code)  as chargeType,charge_type_code as chargeType1 ,s.sur_name as chargeHeads1, quoted_rate as quotedRate,case when is_hazardous is false then 'No' when is_hazardous is true then 'Yes' end as name,no_of_box as noOfBox, is_hazardous as hazardous,is_empty as empty,is_oog as oog, freedays,(select currency_name from currency_master where  currency_code  = local_currency)  as currencyName ,local_currency localCurrency ,volume as volume , case when  approved_rate is null then counter_offer_rate else  approved_rate end  as approvedRate ,localcharge_flag  as localchargFlag  FROM mrg_dtl_new q inner join surcharge_master s on s.sur_code=q.charge_type_code where mrg_no='"+bean.getmrgNo() +"'\r\n" + 
						"and container_type_code ='"+bean.getConType()+"' and \r\n" + 
						"charge_type_code in ('SC0388')";
//				else
//					query = query + "and charge_type_code not in ('SC0388') ";
			if(bean.isOog()) 
				query = query + " union \r\n" + 
						"\r\n" + 
						"SELECT mrg_dtl_id as quotationDtlId,mrg as mrg,container_type_code as conType, (select sur_name from surcharge_master where sur_code  = charge_type_code)  as chargeType,charge_type_code as chargeType1 ,s.sur_name as chargeHeads1, quoted_rate as quotedRate,case when is_hazardous is false then 'No' when is_hazardous is true then 'Yes' end as name,no_of_box as noOfBox, is_hazardous as hazardous,is_empty as empty,is_oog as oog, freedays,(select currency_name from currency_master where  currency_code  = local_currency)  as currencyName ,local_currency localCurrency ,volume as volume , case when  approved_rate is null then counter_offer_rate else  approved_rate end  as approvedRate ,localcharge_flag  as localchargFlag  FROM mrg_dtl_new q inner join surcharge_master s on s.sur_code=q.charge_type_code where mrg_no='"+bean.getmrgNo() +"'\r\n" + 
						"and container_type_code = '"+bean.getConType()+"' and \r\n" + 
						"charge_type_code in ('SC0030')  ";
//				else
//					query = query + "and charge_type_code not in ('SC0030') ";

			
			
			dtl =  jdbcTemplate.query(query,
					new Object[] { bean.getmrgNo() },
					new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
			rsBean.setLmrgBean(dtl);
			
			String cargoType = "General";
			if(bean.isHaz()) {
				cargoType = cargoType + ",HAZ";
			}if(bean.isRfr()) {
				cargoType = cargoType + ",RFR";
			}if(bean.isOog()) {
				cargoType = cargoType + ",OOG";
			}
			
			if(rsBean.getMrgBean().getOrigin() != null && rsBean.getMrgBean().getOrigin() != "" && !rsBean.getMrgBean().getOrigin().equalsIgnoreCase("")) {
				rsBean.setLmrgBeanorigin(getLocalchargesList(rsBean.getMrgBean().getOrigin(),cargoType,"Export",bean.getConType(),rsBean.getMrgBean().getDestination1()));

			}else {
				rsBean.setLmrgBeanorigin(getLocalchargesList(rsBean.getMrgBean().getPol1(),cargoType,"Export",bean.getConType(),rsBean.getMrgBean().getDestination1()));

			}
			if(rsBean.getMrgBean().getDestination1() != null && rsBean.getMrgBean().getDestination1() != "" && !rsBean.getMrgBean().getDestination1().equalsIgnoreCase("")) {
				rsBean.setLmrgBeandestination(getLocalchargesList(rsBean.getMrgBean().getOrigin(),cargoType,"Import",bean.getConType(),rsBean.getMrgBean().getDestination1()));

			}else {
				rsBean.setLmrgBeandestination(getLocalchargesList(rsBean.getMrgBean().getOrigin(),cargoType,"Import",bean.getConType(),rsBean.getMrgBean().getDestination1()));

			}
			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rsBean;
	
	}catch(Exception e) {
		e.printStackTrace();
	}
	return rsbean;
}	

public List<MrgBean> getLocalchargesList(String pol, String crnyName, String type,String contype, String pod) {
	
	List<MrgBean> listBean = new ArrayList<MrgBean>(); 
	
	try{
			String query = "";
			
			String cargoName = jdbcTemplate.queryForObject("select string_agg(commodity,',') from commodity  where active = 'Y' ",String.class);
			
		if(type.equalsIgnoreCase("Export")) {
			query = "select surname as chargeType,localcurrency as currencyName,containertype as conType,amount as quotedRate,hazardous,oog,cargoType as cargoType from local_cost_matrix_origin(?,?) where containertype in ('"+contype+"')  or containertype is null";
		}else if(type.equalsIgnoreCase("Import")){
			query = "select surname as chargeType,localcurrency as currencyName,containertype as conType,amount as quotedRate,hazardous,oog,cargoType as cargoType from local_cost_matrix_destination_with_cont_type(?,?,'"+contype+"','"+pod+"') ";
		}
		
		listBean = jdbcTemplate.query(query, new Object[] {pol,crnyName},new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
		
		
		
	}catch(Exception e){
		e.printStackTrace();
	}		
	
	return listBean;
}

@Override
public MrgResultBean updateValidity(List<MrgBean> mrgBean) {
	MrgResultBean rsbean = new MrgResultBean();
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	try {
		boolean success = true;
		
//		for(MrgBean bean:mrgBean) {
//		String query = MrgQueryutil.GET_PORT_PAIR_COUNT_VALID_NEW;
//		query = query + " and pol_id = '"+bean.getPolId()+"' and pod_id = '"+bean.getPodId()+"'  and to_date('"+bean.getToDate()+"','dd/mm/yyyy')  between mrg_date  and valid_till ";
//		
//		int count = jdbcTemplate.queryForObject(query, Integer.class);
//		if (count > 0) {
//			success = false;
//			rsbean.setMessage("Validity date for same port pair already Exists !    "+bean.getMrgHdrNo());
//		} 
//		}
		if(success) {
			for(MrgBean bean:mrgBean) {
			MrgResultBean oldbean = getEdit(bean.getMrgHdrNo());

			jdbcTemplate.update(MrgQueryutil.UPDATE_MRG_VALIDITY,new Object[] {bean.getToDate(), bean.getMrgHdrNo()});
			 
			UserLog userLogss = userlogDao.userLogForUpdate(oldbean.getMrgBean(),bean, bean.getMrgHdrNo(), userDetails.getUserId());

			
			}
		
		}
		
		if(success) {
			rsbean.setSuccess(true);
		}else {
			rsbean.setSuccess(false);
		}
	}catch(Exception e) {
		e.printStackTrace();
	}
	return rsbean;
	
}


@Override
public MrgBean reviewflo(MrgBean bean) throws Exception {
	// TODO Auto-generated method stub
	Boolean isSuccess = false;
	MrgBean beanlist = new MrgBean();
	MrgBean oldbean = new MrgBean();

	

       UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	try {
		
		

				int count=jdbcTemplate.queryForObject(MrgQueryutil.get_count_flo,new Object[] { bean.getmrgNo()},Integer.class);
if(count==0) {
		int i=jdbcTemplate.update(MrgQueryutil.INSERT_REVIEW_FLO,
				bean.getmrgNo(),userDetails.getUserId(),
				"REVIEWED",bean.getFloperson1(),bean.getFloperson2(),bean.getReviewdateflo(),bean.getReviewdateflo1(),bean.getRevesion1(),bean.getRevesion2());
 }else {

int i=jdbcTemplate.update(MrgQueryutil.UPDATE_REVIEW_FLO,
		userDetails.getUserId(),bean.getFloperson1(),bean.getFloperson2(),bean.getReviewdateflo(),bean.getReviewdateflo1(),bean.getRevesion1(),bean.getRevesion2(),bean.getmrgNo());
  }
		isSuccess = true;
		beanlist.setSuccess(isSuccess);
	}catch (DataAccessException e) {
		e.printStackTrace();
		isSuccess = false;
		beanlist.setMessage("Error in review :" + e.getMessage());
	}	
	return beanlist;
}




@Override
public MrgBean review(MrgBean bean) throws Exception {
	// TODO Auto-generated method stub
	Boolean isSuccess = false;
	MrgBean beanlist = new MrgBean();
	MrgBean oldbean = new MrgBean();

	
       UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	try {
		
		
		int count=jdbcTemplate.queryForObject(MrgQueryutil.get_count_agent,new Object[] { bean.getmrgNo()},Integer.class);
	    if(count==0) {

		int i=jdbcTemplate.update(MrgQueryutil.INSERT_REVIEW,
				bean.getmrgNo(),userDetails.getUserId(),
				"REVIEWED",bean.getAgentperson1(),bean.getAgentperson2(),bean.getAgentreviewdate(),bean.getAgentreviewdate1());
	    }else {
	    	int i=jdbcTemplate.update(MrgQueryutil.UPDATE_REVIEW,
	    			userDetails.getUserId(),bean.getAgentperson1(),bean.getAgentperson2(),bean.getAgentreviewdate(),bean.getAgentreviewdate1(),bean.getmrgNo());
	          }
	    


		isSuccess = true;
		beanlist.setSuccess(isSuccess);
	}catch (DataAccessException e) {
		e.printStackTrace();
		isSuccess = false;
		beanlist.setMessage("Error in review :" + e.getMessage());
	}	
	return beanlist;
}



@Override
	public List<MrgBean> unreviewlist() throws Exception {
	List<MrgBean> bean = new ArrayList<MrgBean>();

	try {
	
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();



	
	bean = jdbcTemplate.query(MrgQueryutil.UN_REVIEW_LIST,
	new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
	
	} catch (Exception e) {
	e.printStackTrace();
	}
	return bean;
	}



@Override
public List<MrgBean> reviewlist(MrgBean beanval) {
List<MrgBean> bean = new ArrayList<MrgBean>();

try {

UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

String query = "";
query = MrgQueryutil.review;

bean = jdbcTemplate.query(query,new Object[] { beanval.getPort(),beanval.getRegion() }, new BeanPropertyRowMapper<MrgBean>(MrgBean.class));
//}
} catch (Exception e) {
e.printStackTrace();
}
return bean;
}   

}
