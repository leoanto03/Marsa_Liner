package com.feedertech.salesmktg.bkgreport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CommonExcelUtils;

@Repository
public class BookingReportDAOImpl implements BookingReportDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public BookingReportResultBean getBookingReportService(String voyage,int findex,int id) {
		// TODO Auto-generated method stub
		BookingReportResultBean objReportResultBean=new BookingReportResultBean();
		List<BookingReportDTOBean> lsobjReportDTOBean=new ArrayList<BookingReportDTOBean>();
		List<BookingReportPortBean> alPolList =null;
		List<BookingReportPortBean> alRobPodList =null;
		List<BookingReportPortBean> alPodList =null;
		BookingReportBean objReportBean=null;
		List<BookingReportBean> lsPolWiseReportDtls=null;
		BookingReportBean objPodWiseReportBean=null;
		List<BookingReportBean> lsPodWise=null;
		String HDrColumns[]={"Empty","LADEN","OOG"};
		try{
			
			// Port Details
			 alPolList=jdbcTemplate.query(BookingReportQueryUtil.GET_PORT_DETAILS,
					new Object[]{voyage}, new BeanPropertyRowMapper<BookingReportPortBean>(BookingReportPortBean.class) );
			 // Rob Details
			 alRobPodList=jdbcTemplate.query(BookingReportQueryUtil.GET_ROB_PORT_DETAILS,
						new Object[]{voyage}, new BeanPropertyRowMapper<BookingReportPortBean>(BookingReportPortBean.class) );
			List<Map<String,Object>> robVoyagels=jdbcTemplate.queryForList(BookingReportQueryUtil.GET_ROB_Voyage_DETAILS,	new Object[]{voyage});
			String robVoyage="";
			 for(Map<String,Object> rows:robVoyagels){
				 robVoyage=CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("PRE_VOYAGE")));
			 }
			
			 alPodList=alPolList;
			 objReportResultBean.setHeaderList(alPodList);
			 objReportResultBean.setRobHeaderList(alRobPodList);
			 
			 if(id == 0){
			
			
			//Voyage
			List<BookingReportBean> alPolPodWiseWgtAndTeus=jdbcTemplate.query(BookingReportQueryUtil.GET_TOTAL_TEUS_WEIGHT, new Object[]{voyage},
			 new BeanPropertyRowMapper<BookingReportBean>(BookingReportBean.class) );
			
			//Final Total Based Pod
			
			List<BookingReportBean> alFinalTotalPodWiseWgtAndTeus=jdbcTemplate.query(BookingReportQueryUtil.GET_TOTAL_TEUS_WEIGHT_POD, new Object[]{voyage},
					 new BeanPropertyRowMapper<BookingReportBean>(BookingReportBean.class) );

			// Empty Laden Total
			List<BookingReportBean> alContWiseDtl=jdbcTemplate.query(BookingReportQueryUtil.GET_CONTAINER_DETAILS, new Object[]{voyage},
					 new BeanPropertyRowMapper<BookingReportBean>(BookingReportBean.class) ); 
			
			BookingReportDTOBean objReportDTOBean =new BookingReportDTOBean();
			objReportDTOBean.setTypeName("Total");
			
			
			 
			 /**
			  *  POL DETAILS
			  */
			 lsPolWiseReportDtls=new ArrayList<BookingReportBean>();
			 for(BookingReportPortBean rowPolList : alPolList){
				 objReportBean =new BookingReportBean();
				 objReportBean.setPortSeq(rowPolList.getPortSeq());
				 objReportBean.setEta(rowPolList.getEta());
				 objReportBean.setPol(rowPolList.getPort());
				 lsPodWise =new ArrayList<BookingReportBean>();
				 for(BookingReportPortBean rowPodList : alPodList){
					 objPodWiseReportBean =new BookingReportBean();
					 if(!rowPolList.getPort().equalsIgnoreCase(rowPodList.getPort()) 
							 && !rowPolList.getPortSeq().equalsIgnoreCase(rowPodList.getPortSeq())){
						 for(BookingReportBean objPolPodWiseWgtAndTeus : alPolPodWiseWgtAndTeus){
							 if(rowPolList.getPort().equalsIgnoreCase(objPolPodWiseWgtAndTeus.getPol()) 
									 && rowPolList.getPortSeq().equalsIgnoreCase(objPolPodWiseWgtAndTeus.getPortSeq()) 
									 	&& rowPodList.getPort().equalsIgnoreCase(objPolPodWiseWgtAndTeus.getPod())
									 		&& rowPodList.getPortSeq().equalsIgnoreCase(objPolPodWiseWgtAndTeus.getPodSeq())){
								 objPodWiseReportBean.setTeus(objPolPodWiseWgtAndTeus.getTeus());
								 objPodWiseReportBean.setWeight(objPolPodWiseWgtAndTeus.getWeight());
								 objPodWiseReportBean.setPod(rowPodList.getPort());
								 objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
								 break;
							 }else{
								 objPodWiseReportBean.setTeus(0);
								 objPodWiseReportBean.setWeight(0.0);
								 objPodWiseReportBean.setPod(rowPodList.getPort());
								 objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
							 }
						 }
						 
					 }else if(rowPolList.getPort().equalsIgnoreCase(rowPodList.getPort()) && rowPolList.getPortSeq().equalsIgnoreCase(rowPodList.getPortSeq())){
						 objPodWiseReportBean.setTeus(null);
						 objPodWiseReportBean.setWeight(null);
						 objPodWiseReportBean.setPod(rowPodList.getPort());
						 objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
					 }
					 lsPodWise.add(objPodWiseReportBean);
				 }
				 	 objReportBean.setLsPodWiseDtls(lsPodWise);
				 	lsPolWiseReportDtls.add(objReportBean);
				 }
				 
			 objReportDTOBean.setLsPolWiseBookingRpt(lsPolWiseReportDtls);
			 
			 List<BookingReportBean> lsfinalPodWise =new ArrayList<BookingReportBean>();
				 for(BookingReportPortBean rowPodList : alPodList){
					 objPodWiseReportBean =new BookingReportBean();
					 for(BookingReportBean finalTotPodWise : alFinalTotalPodWiseWgtAndTeus){
						 if(finalTotPodWise.getPod().equals(rowPodList.getPort()) 
								 && finalTotPodWise.getPodSeq().equals(rowPodList.getPortSeq())){
							 objPodWiseReportBean.setTeus(finalTotPodWise.getTeus());
							 objPodWiseReportBean.setWeight(finalTotPodWise.getWeight());
							 objPodWiseReportBean.setPod(rowPodList.getPort());
							 objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
							 break;
						 }
					 }
					 lsfinalPodWise.add(objPodWiseReportBean);
				}
				 objReportDTOBean.setFinalTotlPodWiseBooking(lsfinalPodWise);
			 
			 /**
			  * Rob Details
			  */
			 	 if(!robVoyage.equals("")){
					 alFinalTotalPodWiseWgtAndTeus=jdbcTemplate.query(BookingReportQueryUtil.GET_TOTAL_TEUS_WEIGHT_POD, new Object[]{robVoyage},
							 new BeanPropertyRowMapper<BookingReportBean>(BookingReportBean.class) );
					 List<BookingReportBean> lsFinalRob =new ArrayList<BookingReportBean>();
					 for(BookingReportPortBean rowPodList : alRobPodList){
						 objPodWiseReportBean =new BookingReportBean();
						 for(BookingReportBean finalRobTotPodWise : alFinalTotalPodWiseWgtAndTeus){
							 if(finalRobTotPodWise.getPod().equals(rowPodList.getPort()) 
									 && finalRobTotPodWise.getPodSeq().equals(rowPodList.getPortSeq())){
								 objPodWiseReportBean.setTeus(finalRobTotPodWise.getTeus());
								 objPodWiseReportBean.setWeight(finalRobTotPodWise.getWeight());
								 objPodWiseReportBean.setPod(rowPodList.getPort());
								 objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
								 break;
							 }
						 }
						 lsFinalRob.add(objPodWiseReportBean);
					}
					 objReportDTOBean.setFinalRobBookingRpt(lsFinalRob);
				 }
			 
			 	 
			 // Empty Laden
			 
			 List<BookingReportBean> lsEmptyLadenPolWise =new ArrayList<BookingReportBean>();
			 for(BookingReportPortBean rowPolList : alPolList){
				 objReportBean =new BookingReportBean();
				 objReportBean.setPol(rowPolList.getPort());
				 objReportBean.setPortSeq(rowPolList.getPortSeq());
				 List<BookingReportBean> lsEmptyWise =new ArrayList<BookingReportBean>();
				 for(BookingReportBean containerDetails : alContWiseDtl){
					 if(containerDetails.getPol().equals(rowPolList.getPort()) &&  containerDetails.getPortSeq().equals(rowPolList.getPortSeq())){
						 for(String hdrColmn : HDrColumns) {
							 BookingReportBean	 objTypeWiseReportBean =new BookingReportBean();
							 if(hdrColmn.equals("Empty")){
								 objTypeWiseReportBean.setColumnName(hdrColmn);
								 objTypeWiseReportBean.setTwenty(containerDetails.getM20());
								 objTypeWiseReportBean.setForty(containerDetails.getM40());
								 objTypeWiseReportBean.setFortyfive(containerDetails.getM45());
								 objTypeWiseReportBean.setTotal(containerDetails.getM20() + (2 * containerDetails.getM40()) + (3*containerDetails.getM45()));
								 lsEmptyWise.add(objTypeWiseReportBean);
							 }
							 if(hdrColmn.equals("LADEN")){
								 objTypeWiseReportBean.setColumnName(hdrColmn);
								 objTypeWiseReportBean.setTwenty(containerDetails.getLaden20());
								 objTypeWiseReportBean.setForty(containerDetails.getLaden40());
								 objTypeWiseReportBean.setFortyfive(containerDetails.getLaden45());
								 objTypeWiseReportBean.setTotal(containerDetails.getLaden20() + (2 * containerDetails.getLaden40()) + (3 * containerDetails.getLaden45()));
								 lsEmptyWise.add(objTypeWiseReportBean);
							 }
							 if(hdrColmn.equals("OOG")){
								 objTypeWiseReportBean.setColumnName(hdrColmn);
								 objTypeWiseReportBean.setTwenty(containerDetails.getOog20());
								 objTypeWiseReportBean.setForty(containerDetails.getOog40());
								 objTypeWiseReportBean.setTotal(containerDetails.getOogsl());
								 lsEmptyWise.add(objTypeWiseReportBean);
								}
						 }
						 //objReportBean.setLsContWiseDtls(lsEmptyWise);
						 objReportBean.setWeight(containerDetails.getWeight());
						 objReportBean.setAvgWgt(containerDetails.getAvgWgt());
						 objReportBean.setTeus(containerDetails.getTeus());
						 objReportBean.setTotMoves(containerDetails.getTotMoves());
						 Map<String,Object>  rowAllocVal=jdbcTemplate.queryForMap(BookingReportQueryUtil.GET_VOYAGE_ALLOCATION,
										 new Object[]{voyage,rowPolList.getPort() });
						 objReportBean.setAllocTeus(Integer.parseInt(String.valueOf(rowAllocVal.get("teus"))));
						 objReportBean.setAllocWeight(Double.parseDouble(String.valueOf(rowAllocVal.get("weight"))));
						 objReportBean.setAllocTotMoves(0);
						 
					 }
				}
				 if(lsEmptyWise.isEmpty()){
					 for(String hdrColmn : HDrColumns) {
					 BookingReportBean	 objTypeWiseReportBean =new BookingReportBean();
					 objTypeWiseReportBean.setColumnName(hdrColmn);
					 objTypeWiseReportBean.setTwenty(0);
					 objTypeWiseReportBean.setForty(0);
					 objTypeWiseReportBean.setFortyfive(0);
					 objTypeWiseReportBean.setTotal(0);
					 lsEmptyWise.add(objTypeWiseReportBean);
					 }
					 
				 }objReportBean.setLsContWiseDtls(lsEmptyWise);
				 
					 lsEmptyLadenPolWise.add(objReportBean);
			 }
			 
			 	objReportDTOBean.setLsPolContainerWiseDtls(lsEmptyLadenPolWise);
			 	lsobjReportDTOBean.add(objReportDTOBean);
			 	List<BookingReportDTOBean> lsobjReportBean = getMloBasedList(voyage,findex,HDrColumns,robVoyage,alPolList,alPodList,alRobPodList);
			 	lsobjReportDTOBean.addAll(lsobjReportBean);
			 	
			 	@SuppressWarnings("deprecation")
				int totMlo=jdbcTemplate.queryForInt(BookingReportQueryUtil.GET_MLO_COUNT, new Object[]{voyage});
			 	objReportResultBean.setTotalMlo(totMlo);
			 	
			 	
			 }else{
				lsobjReportDTOBean =getMloBasedList(voyage,findex,HDrColumns,robVoyage,alPolList,alPodList,alRobPodList);
			 }
			 objReportResultBean.setLsBookingReport(lsobjReportDTOBean);
			 
		}catch(Exception e){
			e.printStackTrace();
		}
		
		
		return objReportResultBean;
	}
	
	public List<BookingReportDTOBean> getMloBasedList(String voyage,int startIndex, String[] hDrColumns, String robVoyage, List<BookingReportPortBean> alPolList
			,List<BookingReportPortBean> alPodList, List<BookingReportPortBean> alRobPodList) {
		// TODO Auto-generated method stub
		
		BookingReportDTOBean objReportDTOBean = null;
		BookingReportBean objReportBean = null;
		BookingReportBean objPodWiseReportBean = null;
		List<BookingReportBean> lsPolWiseReportDtls = null;
		List<BookingReportBean> lsPodWise = null;
		List<BookingReportDTOBean> lsobjReportDTOBean = new ArrayList<BookingReportDTOBean>();
		int lastIndex = startIndex + 10;
		System.out.println("Dao implFirst Index ---"+ startIndex+"----- Last Index"+lastIndex);

		try {
			List<Map<String, Object>> alMloList = jdbcTemplate.queryForList(BookingReportQueryUtil.GET_MLO_LIST, new Object[] { voyage, startIndex, lastIndex });

			// Voyage
			List<BookingReportBean> alPolPodWiseWgtAndTeus = jdbcTemplate.query(BookingReportQueryUtil.GET_TOTAL_TEUS_WEIGHT_MLO, new Object[] { voyage },
					new BeanPropertyRowMapper<BookingReportBean>(BookingReportBean.class));

			// Final Total Based Pod
			List<BookingReportBean> alFinalTotalPodWiseWgtAndTeus = jdbcTemplate.query(BookingReportQueryUtil.GET_TOTAL_TEUS_WEIGHT_POD_MLO, new Object[] { voyage },
					new BeanPropertyRowMapper<BookingReportBean>(BookingReportBean.class));

			// Empty Laden Total
			List<BookingReportBean> alContWiseDtl = jdbcTemplate.query(BookingReportQueryUtil.GET_CONTAINER_DETAILS_MLO, new Object[] { voyage },
					new BeanPropertyRowMapper<BookingReportBean>(BookingReportBean.class));

			if (alMloList.size() > 0) {
				for (Map<String, Object> itrmlo : alMloList) {
					objReportDTOBean = new BookingReportDTOBean();
					String mlo = String.valueOf(itrmlo.get("MLO"));
					objReportDTOBean.setTypeName(String.valueOf(itrmlo.get("MLO_NAME")));

					/**
					 * MLO WISE POL DETAILS
					 */
					lsPolWiseReportDtls = new ArrayList<BookingReportBean>();
					for (BookingReportPortBean rowPolList : alPolList) {
						objReportBean = new BookingReportBean();
						objReportBean.setPortSeq(rowPolList.getPortSeq());
						objReportBean.setEta(rowPolList.getEta());
						objReportBean.setPol(rowPolList.getPort());
						lsPodWise = new ArrayList<BookingReportBean>();
						for (BookingReportPortBean rowPodList : alPodList) {
							objPodWiseReportBean = new BookingReportBean();
							if (!rowPolList.getPort().equalsIgnoreCase(rowPodList.getPort()) && !rowPolList.getPortSeq().equalsIgnoreCase(rowPodList.getPortSeq())) {
								for (BookingReportBean objPolPodWiseWgtAndTeus : alPolPodWiseWgtAndTeus) {
									if (rowPolList.getPort().equalsIgnoreCase(objPolPodWiseWgtAndTeus.getPol())
											&& rowPolList.getPortSeq().equalsIgnoreCase(objPolPodWiseWgtAndTeus.getPortSeq())
											&& rowPodList.getPort().equalsIgnoreCase(objPolPodWiseWgtAndTeus.getPod())
											&& rowPodList.getPortSeq().equalsIgnoreCase(objPolPodWiseWgtAndTeus.getPodSeq()) && mlo.equals(objPolPodWiseWgtAndTeus.getMlo())) {
										objPodWiseReportBean.setTeus(objPolPodWiseWgtAndTeus.getTeus());
										objPodWiseReportBean.setWeight(objPolPodWiseWgtAndTeus.getWeight());
										objPodWiseReportBean.setPod(rowPodList.getPort());
										objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
										break;
									} else {
										objPodWiseReportBean.setTeus(0);
										objPodWiseReportBean.setWeight(0.0);
										objPodWiseReportBean.setPod(rowPodList.getPort());
										objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
									}
								}

							} else if (rowPolList.getPort().equalsIgnoreCase(rowPodList.getPort()) && rowPolList.getPortSeq().equalsIgnoreCase(rowPodList.getPortSeq())) {
								objPodWiseReportBean.setTeus(null);
								objPodWiseReportBean.setWeight(null);
								objPodWiseReportBean.setPod(rowPodList.getPort());
								objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
							}
							lsPodWise.add(objPodWiseReportBean);
						}
						objReportBean.setLsPodWiseDtls(lsPodWise);
						lsPolWiseReportDtls.add(objReportBean);
					}

					objReportDTOBean.setLsPolWiseBookingRpt(lsPolWiseReportDtls);

					List<BookingReportBean> lsfinalPodWise = new ArrayList<BookingReportBean>();
					for (BookingReportPortBean rowPodList : alPodList) {
						objPodWiseReportBean = new BookingReportBean();
						for (BookingReportBean finalTotPodWise : alFinalTotalPodWiseWgtAndTeus) {
							if (finalTotPodWise.getPod().equals(rowPodList.getPort()) && finalTotPodWise.getPodSeq().equals(rowPodList.getPortSeq())
									&& finalTotPodWise.getMlo().equals(mlo)) {
								objPodWiseReportBean.setTeus(finalTotPodWise.getTeus());
								objPodWiseReportBean.setWeight(finalTotPodWise.getWeight());
								objPodWiseReportBean.setPod(rowPodList.getPort());
								objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
								break;
							}
						}
						lsfinalPodWise.add(objPodWiseReportBean);
					}
					objReportDTOBean.setFinalTotlPodWiseBooking(lsfinalPodWise);

					/**
					 * Mlo wise Rob Details
					 */
					if (!robVoyage.equals("")) {
						List<BookingReportBean> alFinalTotalPodWiseWgtAndTeusRob = jdbcTemplate.query(BookingReportQueryUtil.GET_TOTAL_TEUS_WEIGHT_POD_MLO,
								new Object[] { robVoyage }, new BeanPropertyRowMapper<BookingReportBean>(BookingReportBean.class));
						List<BookingReportBean> lsFinalRob = new ArrayList<BookingReportBean>();
						for (BookingReportPortBean rowPodList : alRobPodList) {
							objPodWiseReportBean = new BookingReportBean();
							for (BookingReportBean finalRobTotPodWise : alFinalTotalPodWiseWgtAndTeusRob) {
								if (finalRobTotPodWise.getPod().equals(rowPodList.getPort()) && finalRobTotPodWise.getPodSeq().equals(rowPodList.getPortSeq())
										&& finalRobTotPodWise.getMlo().equals(mlo)) {
									objPodWiseReportBean.setTeus(finalRobTotPodWise.getTeus());
									objPodWiseReportBean.setWeight(finalRobTotPodWise.getWeight());
									objPodWiseReportBean.setPod(rowPodList.getPort());
									objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
									break;
								}
							}
							lsFinalRob.add(objPodWiseReportBean);
						}
						objReportDTOBean.setFinalRobBookingRpt(lsFinalRob);
					}

					// MLO WISE Empty Laden

					List<BookingReportBean> lsEmptyLadenPolWise = new ArrayList<BookingReportBean>();
					for (BookingReportPortBean rowPolList : alPolList) {
						objReportBean = new BookingReportBean();
						objReportBean.setPol(rowPolList.getPort());
						objReportBean.setPortSeq(rowPolList.getPortSeq());
						List<BookingReportBean> lsEmptyWise = new ArrayList<BookingReportBean>();
						for (BookingReportBean containerDetails : alContWiseDtl) {
							if (containerDetails.getPol().equals(rowPolList.getPort()) && containerDetails.getPortSeq().equals(rowPolList.getPortSeq())
									&& containerDetails.getMlo().equals(mlo)) {
								for (String hdrColmn : hDrColumns) {
									BookingReportBean objTypeWiseReportBean = new BookingReportBean();
									if (hdrColmn.equals("Empty")) {
										objTypeWiseReportBean.setColumnName(hdrColmn);
										objTypeWiseReportBean.setTwenty(containerDetails.getM20());
										objTypeWiseReportBean.setForty(containerDetails.getM40());
										objTypeWiseReportBean.setFortyfive(containerDetails.getM45());
										objTypeWiseReportBean.setTotal(containerDetails.getM20() + (2 * containerDetails.getM40()) + (3 * containerDetails.getM45()));
										lsEmptyWise.add(objTypeWiseReportBean);
									}
									if (hdrColmn.equals("LADEN")) {
										objTypeWiseReportBean.setColumnName(hdrColmn);
										objTypeWiseReportBean.setTwenty(containerDetails.getLaden20());
										objTypeWiseReportBean.setForty(containerDetails.getLaden40());
										objTypeWiseReportBean.setFortyfive(containerDetails.getLaden45());
										objTypeWiseReportBean.setTotal(containerDetails.getLaden20() + (2 * containerDetails.getLaden40()) + (3 * containerDetails.getLaden45()));
										lsEmptyWise.add(objTypeWiseReportBean);
									}
									if (hdrColmn.equals("OOG")) {
										objTypeWiseReportBean.setColumnName(hdrColmn);
										objTypeWiseReportBean.setTwenty(containerDetails.getOog20());
										objTypeWiseReportBean.setForty(containerDetails.getOog40());
										objTypeWiseReportBean.setTotal(containerDetails.getOogsl());
										lsEmptyWise.add(objTypeWiseReportBean);
									}
								}
								// objReportBean.setLsContWiseDtls(lsEmptyWise);
								objReportBean.setWeight(containerDetails.getWeight());
								objReportBean.setAvgWgt(containerDetails.getAvgWgt());
								objReportBean.setTeus(containerDetails.getTeus());
								objReportBean.setTotMoves(containerDetails.getTotMoves());
								objReportBean.setAllocTeus(0);
								objReportBean.setAllocWeight(0.0);
								objReportBean.setAllocTotMoves(0);

							}
						}
						if (lsEmptyWise.isEmpty()) {
							for (String hdrColmn : hDrColumns) {
								BookingReportBean objTypeWiseReportBean = new BookingReportBean();
								objTypeWiseReportBean.setColumnName(hdrColmn);
								objTypeWiseReportBean.setTwenty(0);
								objTypeWiseReportBean.setForty(0);
								objTypeWiseReportBean.setFortyfive(0);
								objTypeWiseReportBean.setTotal(0);
								lsEmptyWise.add(objTypeWiseReportBean);
							}

						}
						objReportBean.setLsContWiseDtls(lsEmptyWise);

						lsEmptyLadenPolWise.add(objReportBean);
					}

					objReportDTOBean.setLsPolContainerWiseDtls(lsEmptyLadenPolWise);

					lsobjReportDTOBean.add(objReportDTOBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return lsobjReportDTOBean;
	}
	
	/**
	 * 
			lsReportDtls=new ArrayList<BookingReportBean>();
			// Pol
			 alPolList=jdbcTemplate.query(BookingReportQueryUtil.GET_PORT_DETAILS,
					new Object[]{voyage}, new BeanPropertyRowMapper<BookingReportPortBean>(BookingReportPortBean.class) );
			 
			 alRobPodList=jdbcTemplate.query(BookingReportQueryUtil.GET_ROB_PORT_DETAILS,
						new Object[]{voyage}, new BeanPropertyRowMapper<BookingReportPortBean>(BookingReportPortBean.class) );
			List<Map<String,Object>> robVoyagels=jdbcTemplate.queryForList(BookingReportQueryUtil.GET_ROB_Voyage_DETAILS,	new Object[]{voyage});
			 //Voyage
			 
			List<BookingReportBean> alPolPodWiseWgtAndTeus=jdbcTemplate.query(BookingReportQueryUtil.GET_TOTA_TEUS_WEIGHT1, new Object[]{voyage},
			 new BeanPropertyRowMapper<BookingReportBean>(BookingReportBean.class) ); 
			
			
			 
			 alPodList=alPolList;
			 objReportResultBean.setHeaderList(alPodList);
			 objReportResultBean.setRobHeaderList(alRobPodList);
			 
			 for(BookingReportPortBean rowPolList : alPolList){
				 objReportBean =new BookingReportBean();
				 objReportBean.setPortSeq(rowPolList.getPortSeq());
				 objReportBean.setEta(rowPolList.getEta());
				 objReportBean.setPol(rowPolList.getPort());
				 lsPodWise =new ArrayList<BookingReportBean>();
				 for(BookingReportPortBean rowPodList : alPodList){
					 objPodWiseReportBean =new BookingReportBean();
					 if(!rowPolList.getPort().equalsIgnoreCase(rowPodList.getPort()) && !rowPolList.getPortSeq().equalsIgnoreCase(rowPodList.getPortSeq())){
						 Map<String,Object> valu=jdbcTemplate.queryForMap(BookingReportQueryUtil.GET_TOTA_TEUS_WEIGHT,
									 new Object[]{voyage,rowPolList.getPort(),Integer.parseInt(rowPolList.getPortSeq()),rowPodList.getPort(),Integer.parseInt(rowPodList.getPortSeq()) });
							 objPodWiseReportBean.setTeus(Integer.parseInt(String.valueOf(valu.get("teus"))));
							 objPodWiseReportBean.setWeight(Double.parseDouble(String.valueOf(valu.get("weight"))));
							 objPodWiseReportBean.setPod(rowPodList.getPort());
							 objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
							 
						 }else if(rowPolList.getPort().equalsIgnoreCase(rowPodList.getPort()) && rowPolList.getPortSeq().equalsIgnoreCase(rowPodList.getPortSeq())){
							 objPodWiseReportBean.setTeus(null);
							 objPodWiseReportBean.setWeight(null);
							 objPodWiseReportBean.setPod(rowPodList.getPort());
							 objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
						 }
						 lsPodWise.add(objPodWiseReportBean);
					 }
					 objReportBean.setLsPodWiseDtls(lsPodWise);
					 lsReportDtls.add(objReportBean);
				 }
				 
			 
			 List<BookingReportBean> lsfinalPodWise =new ArrayList<BookingReportBean>();
				 for(BookingReportPortBean rowPodList : alPodList){
					 objPodWiseReportBean =new BookingReportBean();
					 	 Map<String,Object> valu=jdbcTemplate.queryForMap(BookingReportQueryUtil.GET_TOTAl_TEUS_WEIGHT,
									 new Object[]{voyage,rowPodList.getPort(),Integer.parseInt(rowPodList.getPortSeq()) });
						 
						 objPodWiseReportBean.setTeus(Integer.parseInt(String.valueOf(valu.get("teus"))));
						 objPodWiseReportBean.setWeight(Double.parseDouble(String.valueOf(valu.get("weight"))));
						 objPodWiseReportBean.setPod(rowPodList.getPort());
						 objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
						 
					  lsfinalPodWise.add(objPodWiseReportBean);
				 }
				
				 
			 objReportResultBean.setFinalTotlsBookingReport(lsfinalPodWise);
			 
			 if(robVoyagels.size() > 0){
				 String robVoyage="";
				 for(Map<String,Object> rows:robVoyagels){
					 robVoyage=CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("PRE_VOYAGE")));
				 }
				 if(!robVoyage.equals("")){
					 List<BookingReportBean> lsFinalRob =new ArrayList<BookingReportBean>();
					 for(BookingReportPortBean rowPodList : alRobPodList){
						 objPodWiseReportBean =new BookingReportBean();
						 	 Map<String,Object> valu=jdbcTemplate.queryForMap(BookingReportQueryUtil.GET_TOTAl_TEUS_WEIGHT,
										 new Object[]{robVoyage,rowPodList.getPort(),Integer.parseInt(rowPodList.getPortSeq()) });
							 
							 objPodWiseReportBean.setTeus(Integer.parseInt(String.valueOf(valu.get("teus"))));
							 objPodWiseReportBean.setWeight(Double.parseDouble(String.valueOf(valu.get("weight"))));
							 objPodWiseReportBean.setPod(rowPodList.getPort());
							 objPodWiseReportBean.setPodSeq(rowPodList.getPortSeq());
							 
							 lsFinalRob.add(objPodWiseReportBean);
					 }
					 objReportResultBean.setFinalrobListView(lsFinalRob);
				 }
				 	 
			 }
			 	 
			 
			 objReportResultBean.setLsBookingReportBean(lsReportDtls);
			
		
	 */

}
