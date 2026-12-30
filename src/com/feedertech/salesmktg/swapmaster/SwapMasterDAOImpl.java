package com.feedertech.salesmktg.swapmaster;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.swapdeclarationNew.SwapDeclarationQueryUtilNew;

@Repository
public class SwapMasterDAOImpl implements SwapMasterDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public SwapMasterResultBean addSwapMaster(SwapMasterBean objbean) {
		// TODO Auto-generated method stub
		boolean issuccess = false;
		SwapMasterResultBean rBean = new SwapMasterResultBean();
		int value = 0;
		String swapID = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			int count = jdbcTemplate.queryForInt(SwapMasterQueryUtil.getSwapCount,objbean.getSwapDec());
			
			if(count == 0) {
			swapID = jdbcTemplate.queryForObject(SwapMasterQueryUtil.getIDAutoIncrement, String.class);

			value = jdbcTemplate.update(SwapMasterQueryUtil.addSwapMaster,
					new Object[] { swapID, objbean.getSwapDec(), objbean.getSwapType(), objbean.getPartners(), userDetails.getUserId() });

			if (value > 0) {
				issuccess = insertSwapDetail(swapID, objbean, userDetails.getUserId());
				rBean.setSuccess(issuccess);
			}
			}else {
				rBean.setSuccess(false);
				rBean.setMessage("Swap Name is already present in the system");
			}

		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	private boolean insertSwapDetail(String swapID, SwapMasterBean objbean, String userId) {
		// TODO Auto-generated method stub
		boolean issuccess = false;
		int value = 0;	
		int gfsid = 1;
		int partnerid = 1;
		int tempid = 0;
		try {
			ArrayList tableData = objbean.getSwapMasterList();

			for (int z = 0; z < tableData.size(); z++) {
				HashMap mapT = (HashMap) tableData.get(z);
				
				String cycles = mapT.get("gfsCycleFrom").toString();
				
				String fromCycle = mapT.get("cycleFrom").toString();
				String toCycle = mapT.get("cycleTo").toString();
				
				jdbcTemplate.update(SwapMasterQueryUtil.cycleMapping, new Object[] { swapID,cycles,fromCycle,toCycle});

				ArrayList charges = (ArrayList) mapT.get("charges");

				for (int i = 0; i < charges.size(); i++) {
					HashMap map = (HashMap) charges.get(i);
					ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
					ArrayList chargesDetailsNew = (ArrayList) map.get("chargesDetailsNew");

					for (int j = 0; j < chargesDetails.size(); j++) {
						HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
						ArrayList vesselgfs = (ArrayList) objchargesDetails.get("vesselDet");
						ArrayList polpodlist = (ArrayList) objchargesDetails.get("polPodList");
						

						int gfsV = 1;
						
						String sector = objchargesDetails.get("gfssector").toString();
						String allocation = objchargesDetails.get("gfsallocation").toString();
						String partners = objchargesDetails.get("gfsPartners").toString();
						Double con45 = Double.parseDouble(objchargesDetails.get("gfscon45").toString());
						String payer = objchargesDetails.get("gfscustPay").toString();
//						String gfspol = objchargesDetails.get("gfspol").toString();
//						String gfspod = objchargesDetails.get("gfspod").toString();
						
						jdbcTemplate.update(SwapMasterQueryUtil.addSwapMasterGFS, new Object[] { swapID, gfsid,sector, allocation,partners,con45,userId,cycles,payer});
						
						for (int x = 0; x < vesselgfs.size(); x++) {
							HashMap objset = (HashMap) vesselgfs.get(x);

						value = jdbcTemplate.update(SwapMasterQueryUtil.addSwapMasterGFSDet,
								new Object[] { swapID, gfsid,cycles,objset.get("gfsVessel").toString(),Double.parseDouble(objset.get("gfsVesselCap").toString()), Integer.parseInt(objset.get("gfsteus").toString()),
										Double.parseDouble(objset.get("gfston").toString()), Double.parseDouble(objset.get("gfsperTeu").toString()),partners,sector});
						
						int idCount = jdbcTemplate.queryForInt(SwapMasterQueryUtil.getidcount,swapID,cycles);
						
						if(idCount != gfsid) {

						for (int pol = 0; pol < polpodlist.size(); pol++) {
							HashMap objpol = (HashMap) polpodlist.get(pol);
							
							value = jdbcTemplate.update(SwapMasterQueryUtil.addSwapMasterGFSPOLDet,
									new Object[] { swapID, gfsid,cycles,objpol.get("gfspol").toString(),objpol.get("gfspod").toString()});

						}
						}
					}
						gfsid++;
					}

					for (int j = 0; j < chargesDetailsNew.size(); j++) {
						HashMap objchargesDetails = (HashMap) chargesDetailsNew.get(j);
						ArrayList vesselpartner = (ArrayList) objchargesDetails.get("vesselDetNew");
						ArrayList polpodlist = (ArrayList) objchargesDetails.get("polPodListNew");
						

						int partnerV = 1;
												
						String sector = objchargesDetails.get("nongfssector").toString();
						String allocation = objchargesDetails.get("nongfsallocation").toString();
						String partners = objchargesDetails.get("nongfsPartners").toString();
						Double con45 = Double.parseDouble(objchargesDetails.get("nongfscon45").toString());
						String payerNew = objchargesDetails.get("nongfscustPay").toString();
//						String nongfspol = objchargesDetails.get("nongfspol").toString();
//						String nongfspod = objchargesDetails.get("nongfspod").toString();
						
						if(tempid == 0) {
						partnerid = jdbcTemplate.queryForInt(SwapMasterQueryUtil.getswapgfsid,swapID,partners,cycles);
						}else {
							partnerid = jdbcTemplate.queryForInt(SwapMasterQueryUtil.getswapgfsid,swapID,partners,cycles);
							if(tempid == partnerid) {
								partnerid++;
							}
						}
						
						jdbcTemplate.update(SwapMasterQueryUtil.addSwapMasterPARTNER, new Object[] { swapID, partnerid,sector, allocation,partners,con45, userId,cycles,payerNew});
						
						for (int x = 0; x < vesselpartner.size(); x++) {
							HashMap objset = (HashMap) vesselpartner.get(x);

							value = jdbcTemplate.update(SwapMasterQueryUtil.addSwapMasterPartnerDet,
									new Object[] { swapID, partnerid,cycles,objset.get("nongfsVessel").toString(),Double.parseDouble(objset.get("nongfsVesselCap").toString()), Integer.parseInt(objset.get("nongfsteus").toString()),
											Double.parseDouble(objset.get("nongfston").toString()), Double.parseDouble(objset.get("nongfsperTeu").toString()),partners,sector});
							
							int idCount = jdbcTemplate.queryForInt(SwapMasterQueryUtil.getidcountnew,swapID,cycles);
							
							if(idCount != partnerid) {

							for (int pol = 0; pol < polpodlist.size(); pol++) {
								HashMap objpol = (HashMap) polpodlist.get(pol);
								
								value = jdbcTemplate.update(SwapMasterQueryUtil.addSwapMasterNONGFSPOLDet,
										new Object[] { swapID, partnerid,cycles,objpol.get("nongfspol").toString(),objpol.get("nongfspod").toString()});

							}
							}
							
					}
//						partnerid++;
					}
				}
			}
			
			if (value > 0) {
				issuccess = true;
			} else {
				issuccess = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			issuccess = false;
		}
		return issuccess;
	}

	@Override
	public SwapMasterResultBean listSwapMaster() {
		// TODO Auto-generated method stub
		List<SwapMasterBean> list = new ArrayList<>();
		SwapMasterResultBean rBean = new SwapMasterResultBean();
		try {
			// list = jdbcTemplate.query(SwapMasterQueryUtil.getList, new
			// BeanPropertyRowMapper<>(SwapMasterBean.class));

			List<Map<String, Object>> rowsGFS = jdbcTemplate.queryForList(SwapMasterQueryUtil.getList);

			for (Map row : rowsGFS) {
				SwapMasterBean gfsbean = new SwapMasterBean();
				gfsbean.setSwapId(row.get("swapId").toString());
				gfsbean.setSwapDec(row.get("swapDec").toString());
				gfsbean.setPartners(jdbcTemplate.queryForObject(
						"SELECT STRING_AGG(mlo_short_name, ', ') AS names FROM mlo_master where mlo_code in (" + row.get("partners").toString() + ")", String.class));
				gfsbean.setSwapType(row.get("swapType").toString());

				list.add(gfsbean);

			}

			rBean.setSwapList(list);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	@Override
	public SwapMasterResultBean editSwapMaster(String swapId) {
		// TODO Auto-generated method stub
		SwapMasterResultBean rBean = new SwapMasterResultBean();
		SwapMasterBean objbean = new SwapMasterBean();
		ArrayList<SwapMasterBean> swapDeclist = new ArrayList<>();

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwapHeader, new Object[] { swapId });

			for (Map row : rows) {
				objbean.setSwapDec(row.get("swap_dec").toString());
				objbean.setSwapType(row.get("swap_type").toString());
				objbean.setSwapId(row.get("swap_id").toString());
				objbean.setPartners(row.get("partners").toString().replaceAll("'", ""));
				objbean.setCycles(row.get("cycles").toString());
			}
			
			String [] cycleList = objbean.getCycles().split(",");
			
			for(String cycle:cycleList) {
				
				SwapMasterBean bean = new SwapMasterBean();
				SwapMasterBean chargebean = new SwapMasterBean();
				ArrayList<SwapMasterBean> chargeslist = new ArrayList<>();
				ArrayList<SwapMasterBean> gfslist = new ArrayList<>();
				ArrayList<SwapMasterBean> partnerslist = new ArrayList<>();
				int partnerId = 0;
				int gfId = 0;
				String gfsSec= "";
				String gfsPar= "";
				String gfscyc= "";
				String nongfsSec= "";
				String nongfsPar= "";
				String nongfscyc= "";

			List<Map<String, Object>> rowsGFS = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwapEdit, new Object[] { swapId,cycle });

			for (Map row : rowsGFS) {

				SwapMasterBean gfsbean = new SwapMasterBean();
				SwapMasterBean nongfsbean = new SwapMasterBean();
				ArrayList<SwapMasterBean> gfslistDet = new ArrayList<>();
				ArrayList<SwapMasterBean> partnerslistDet = new ArrayList<>();
				ArrayList<SwapMasterBean> gfslistPOL = new ArrayList<>();
				ArrayList<SwapMasterBean> partnerslistPOL = new ArrayList<>();

//				if (!row.get("gfs_sector").toString().equalsIgnoreCase(gfsSec) || !row.get("gfs_to_partner").toString().equalsIgnoreCase(gfsPar)) {

					gfsbean.setGfssector(row.get("gfs_sector").toString());
					gfsbean.setGfsallocation(row.get("gfs_allocation").toString());
					gfsbean.setGfsPartners(row.get("gfs_to_partner").toString());
					gfsbean.setGfscon45(Double.parseDouble(row.get("gfs_con_45").toString()));
					gfsbean.setGfscustPay(row.get("gfs_mapped_payer").toString());
					
					gfId = Integer.parseInt(row.get("swap_gfs_id").toString());
					gfsSec = row.get("gfs_sector").toString();
					gfsPar = row.get("gfs_to_partner").toString();
					gfscyc = cycle; 

					List<Map<String, Object>> rowsGFSSet = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwapGFSEditDet,
							new Object[] { swapId, row.get("swap_gfs_id").toString(),cycle,gfsSec });

					for (Map rowSet : rowsGFSSet) {
						SwapMasterBean beanGFS = new SwapMasterBean();

						beanGFS.setGfsVessel(rowSet.get("gfs_vessel").toString());
						beanGFS.setGfsVesselCap(Double.parseDouble(rowSet.get("gfs_vessel_cap").toString()));
						beanGFS.setGfsteus(BigInteger.valueOf((long) rowSet.get("gfs_teus")));
						beanGFS.setGfston(Double.parseDouble(rowSet.get("gfs_tonnage").toString()));
						beanGFS.setGfsperTeu(Double.parseDouble(rowSet.get("gfs_ton_per_teu").toString()));

						gfslistDet.add(beanGFS);

					}

					gfsbean.setVesselDet(gfslistDet);
					
					List<Map<String, Object>> rowsGFSPOL = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwapGFSEditDetPOL,
							new Object[] { swapId, row.get("swap_gfs_id").toString(),cycle });

					for (Map rowPOL : rowsGFSPOL) {
						SwapMasterBean beanGFS = new SwapMasterBean();

						beanGFS.setGfspol(rowPOL.get("gfs_pol").toString());
						beanGFS.setGfspod(rowPOL.get("gfs_pod").toString());

						gfslistPOL.add(beanGFS);

					}
					
					gfsbean.setPolPodList(gfslistPOL);

					gfslist.add(gfsbean);

//				}
				

				if ((!row.get("non_gfs_sector").toString().equalsIgnoreCase(nongfsSec) || !row.get("partner_to_gfs").toString().equalsIgnoreCase(nongfsPar)) ) {
					nongfsbean.setNongfssector(row.get("non_gfs_sector").toString());
					nongfsbean.setNongfsallocation(row.get("non_gfs_allocation").toString());
					nongfsbean.setNongfsPartners(row.get("partner_to_gfs").toString());
					nongfsbean.setNongfscon45(Double.parseDouble(row.get("non_gfs_con_45").toString()));
					nongfsbean.setNongfscustPay(row.get("non_gfs_mapped_payer").toString());
					
					partnerId = Integer.parseInt(row.get("swap_partner_id").toString());
					nongfsSec = row.get("non_gfs_sector").toString();
					nongfsPar = row.get("partner_to_gfs").toString();
					nongfscyc = cycle; 

					List<Map<String, Object>> rowsNONGFSSet = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwapPartnerEditDet,
							new Object[] { swapId, row.get("swap_partner_id").toString(),cycle,nongfsSec });

					for (Map rowNONSet : rowsNONGFSSet) {
						SwapMasterBean beanNONGFS = new SwapMasterBean();

						beanNONGFS.setNongfsVessel(rowNONSet.get("non_gfs_vessel").toString());
						beanNONGFS.setNongfsVesselCap(Double.parseDouble(rowNONSet.get("non_gfs_vessel_cap").toString()));
						beanNONGFS.setNongfsteus(BigInteger.valueOf((long) rowNONSet.get("non_gfs_teus")));
						beanNONGFS.setNongfston(Double.parseDouble(rowNONSet.get("non_gfs_tonnage").toString()));
						beanNONGFS.setNongfsperTeu(Double.parseDouble(rowNONSet.get("non_gfs_ton_per_teu").toString()));

						partnerslistDet.add(beanNONGFS);

					}

					nongfsbean.setVesselDetNew(partnerslistDet);
					
					List<Map<String, Object>> rowsNONGFSPOL = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwapNONGFSEditDetPOL,
							new Object[] { swapId, row.get("swap_partner_id").toString(),cycle });

					for (Map rowPOL : rowsNONGFSPOL) {
						SwapMasterBean beanNONGFS = new SwapMasterBean();

						beanNONGFS.setNongfspol(rowPOL.get("non_gfs_pol").toString());
						beanNONGFS.setNongfspod(rowPOL.get("non_gfs_pod").toString());

						partnerslistPOL.add(beanNONGFS);

					}
					
					nongfsbean.setPolPodListNew(partnerslistPOL);

					partnerslist.add(nongfsbean);
				}

			}

			chargebean.setChargesDetails(gfslist);
			chargebean.setChargesDetailsNew(partnerslist);

			chargeslist.add(chargebean);
			
			bean.setCharges(chargeslist);
			bean.setGfsCycleFrom(cycle);
			bean.setCycleFrom(jdbcTemplate.queryForObject(SwapMasterQueryUtil.getcycleFrom,new Object[] {swapId,cycle},String.class));
			bean.setCycleTo(jdbcTemplate.queryForObject(SwapMasterQueryUtil.getcycleTo,new Object[] {swapId,cycle},String.class));
			
			swapDeclist.add(bean);
			
			}		
		
			objbean.setSwapMasterList(swapDeclist);

			rBean.setMasterBean(objbean);

			if (rBean.getMasterBean() != null) {
				rBean.setSuccess(true);
			} else {
				rBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}
	@Transactional
	@Override
	public boolean updateSwapMaster(SwapMasterBean objbean) {
		// TODO Auto-generated method stub
		boolean issuccess = false;
		int value = 0;
		String swapID = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			swapID = objbean.getSwapId();

			value = jdbcTemplate.update(SwapMasterQueryUtil.updateSwapMaster,
					new Object[] { objbean.getSwapDec(), objbean.getSwapType(), objbean.getPartners(), userDetails.getUserId(), swapID });

			if (value > 0) {
				jdbcTemplate.update(SwapMasterQueryUtil.deleteGFSSwapPOLDeatail, new Object[] { swapID });
				jdbcTemplate.update(SwapMasterQueryUtil.deletePartnerSwapPOLDeatail, new Object[] { swapID });
				jdbcTemplate.update(SwapMasterQueryUtil.deleteGFSSwapDeatail, new Object[] { swapID });
				jdbcTemplate.update(SwapMasterQueryUtil.deletePartnerSwapDeatail, new Object[] { swapID });
				jdbcTemplate.update(SwapMasterQueryUtil.deleteGFSSwapVesselDeatail, new Object[] { swapID });
				jdbcTemplate.update(SwapMasterQueryUtil.deletePartnerSwapVesselDeatail, new Object[] { swapID });
				jdbcTemplate.update(SwapMasterQueryUtil.deleteMasterCycleMapping, new Object[] { swapID });
				issuccess = insertSwapDetail(swapID, objbean, userDetails.getUserId());
			}

		} catch (Exception e) {
			e.printStackTrace();
			issuccess = false;
		}
		return issuccess;
	}

	public static String getSafeString(Map<String, Object> row, String key) {
	    if (row == null || key == null) {
	        return null;
	    }

	    Object value = row.get(key);

	    return value != null ? value.toString() : null;
	}
	
	
	@Override
	public SwapMasterResultBean getSwapMasterDet(String swapdec, String swaptype,String cycleS) {
		// TODO Auto-generated method stub
		SwapMasterBean bean = new SwapMasterBean();
		SwapMasterBean chargebean = new SwapMasterBean();
		SwapMasterResultBean rBean = new SwapMasterResultBean();
		ArrayList<SwapMasterBean> chargeslist = new ArrayList<>();
		ArrayList<SwapMasterBean> gfsseclist = new ArrayList<>();
		ArrayList<SwapMasterBean> partnersseclist = new ArrayList<>();
//		int cycleS = 0;
		try {
			
//			String [] cycleSplit = cycle.split(" - ");
//			cycleS = Integer.parseInt(cycleSplit[1]);

			List<Map<String, Object>> rowsSec = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwaPARTNERS, new Object[] { swapdec,cycleS,cycleS });

			for (Map rowS : rowsSec) {

				ArrayList<SwapMasterBean> gfslist = new ArrayList<>();
				ArrayList<SwapMasterBean> partnerslist = new ArrayList<>();
				ArrayList<SelectivityBean> vesselist = new ArrayList<>();
				ArrayList<SelectivityBean> nonvesselist = new ArrayList<>();
				String sector = "";
				String sectorP = "";

				SwapMasterBean gfssecbean = new SwapMasterBean();
				
				//gfssecbean.setGfsallocation(rowS.get("gfs_allocation").toString());
				gfssecbean.setGfsallocation(getSafeString(rowS, "gfs_allocation"));
				gfssecbean.setGfsPartners(
						jdbcTemplate.queryForObject(SwapMasterQueryUtil.getGFSPartnersShortName, new Object[] { rowS.get("gfs_to_partner").toString() }, String.class));
				gfssecbean.setDecGfsPartner(rowS.get("gfs_to_partner").toString());
				
				List<Map<String, Object>> rowsGFS = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwapGFS, new Object[] { swapdec,cycleS,cycleS, rowS.get("gfs_to_partner").toString()});

				for (Map row : rowsGFS) {
					SwapMasterBean gfsbean = new SwapMasterBean();
					SelectivityBean lBean = new SelectivityBean();
					if(!sector.equalsIgnoreCase(row.get("gfs_sector").toString())) {
					
						vesselist = new ArrayList<>();
						
					gfsbean.setGfssector(row.get("gfs_sector").toString());
					gfsbean.setGfsVessel(row.get("gfs_vessel").toString());
					gfsbean.setGfsVesselCap(Double.parseDouble(row.get("gfs_vessel_cap").toString()));
					gfsbean.setGfsteus(BigInteger.valueOf((long) row.get("gfs_teus")));
					gfsbean.setGfston(Double.parseDouble(row.get("gfs_tonnage").toString()));
					gfsbean.setGfsperTeu(Double.parseDouble(row.get("gfs_ton_per_teu").toString()));
					
					lBean.setId(row.get("gfs_vessel").toString());
					lBean.setText(row.get("gfs_vessel").toString());
					
					vesselist.add(lBean);
					sector = row.get("gfs_sector").toString();
					
					}else {
						lBean.setId(row.get("gfs_vessel").toString());
						lBean.setText(row.get("gfs_vessel").toString());
						
						vesselist.add(lBean);
						sector = row.get("gfs_sector").toString();
					}
					
					gfsbean.setGfsvesselList(vesselist);

					gfslist.add(gfsbean);
					
				}
				
				gfssecbean.setChargesDetails(gfslist);

				gfsseclist.add(gfssecbean);

				SwapMasterBean partsecbean = new SwapMasterBean();

				//partsecbean.setNongfsallocation(rowS.get("non_gfs_allocation").toString());
				partsecbean.setNongfsallocation(getSafeString(rowS, "non_gfs_allocation"));
				partsecbean.setNongfsPartners(
						jdbcTemplate.queryForObject(SwapMasterQueryUtil.getGFSPartnersShortName, new Object[] { getSafeString(rowS, "partner_to_gfs") }, String.class));
				partsecbean.setDecNonGfsPartner(getSafeString(rowS, "partner_to_gfs"));
				
				List<Map<String, Object>> rowsPartners = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwapPartner,
						new Object[] { swapdec,cycleS,cycleS, getSafeString(rowS, "partner_to_gfs") });

				for (Map row : rowsPartners) {
					SwapMasterBean partnerbean = new SwapMasterBean();
					SelectivityBean lBean = new SelectivityBean();
					if(!sectorP.equalsIgnoreCase(row.get("non_gfs_sector").toString())) {

						nonvesselist = new ArrayList<>();
						
					partnerbean.setNongfssector(row.get("non_gfs_sector").toString());
					partnerbean.setNongfsVessel(row.get("non_gfs_vessel").toString());
					partnerbean.setNongfsVesselCap(Double.parseDouble(row.get("non_gfs_vessel_cap").toString()));
					partnerbean.setNongfsteus(BigInteger.valueOf((long) row.get("non_gfs_teus")));
					partnerbean.setNongfston(Double.parseDouble(row.get("non_gfs_tonnage").toString()));
					partnerbean.setNongfsperTeu(Double.parseDouble(row.get("non_gfs_ton_per_teu").toString()));
					
					lBean.setId(row.get("non_gfs_vessel").toString());
					lBean.setText(row.get("non_gfs_vessel").toString());
					
					nonvesselist.add(lBean);
					sectorP = row.get("non_gfs_sector").toString();
					
					}else {
						lBean.setId(row.get("non_gfs_vessel").toString());
						lBean.setText(row.get("non_gfs_vessel").toString());
						
						nonvesselist.add(lBean);
						sectorP = row.get("non_gfs_sector").toString();
					}
					
					partnerbean.setVesselList(nonvesselist);

					partnerslist.add(partnerbean);
				}

				partsecbean.setChargesDetailsNew(partnerslist);

				partnersseclist.add(partsecbean);
				

			}

			chargebean.setGfscharges(gfsseclist);
			chargebean.setPartnerscharges(partnersseclist);

			chargeslist.add(chargebean);

			bean.setCharges(chargeslist);
			

			rBean.setMasterBean(bean);

			if (rBean.getMasterBean() != null) {
				rBean.setSuccess(true);
			} else {
				rBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@Override
	public SwapMasterResultBean deleteSwap(String swapId) {
		// TODO Auto-generated method stub
		SwapMasterResultBean rBean = new SwapMasterResultBean();
		try {

			String DecId = jdbcTemplate.queryForObject(SwapMasterQueryUtil.swapDeclaId, new Object[] { swapId }, String.class);

			if (DecId != null && DecId != "") {
				jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteGFSSwapDecChargesDetail, new Object[] { DecId });
			    jdbcTemplate.update(SwapDeclarationQueryUtilNew.deletePartnerSwapDecChargesDetail, new Object[] { DecId });
				jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteGFSSwapDecDetail, new Object[] { DecId });
				jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteGFSSwapvoyDetail, new Object[] { DecId });
				jdbcTemplate.update(SwapDeclarationQueryUtilNew.deletePartnerSwapDecDetail, new Object[] { DecId });
				jdbcTemplate.update(SwapDeclarationQueryUtilNew.deletePaartnerSwapvoyDetail, new Object[] { DecId });
				jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteGFSSwapDec, new Object[] { DecId });
			}
			jdbcTemplate.update(SwapMasterQueryUtil.deleteGFSSwapPOLDeatail, new Object[] { swapId });
			jdbcTemplate.update(SwapMasterQueryUtil.deletePartnerSwapPOLDeatail, new Object[] { swapId });
			jdbcTemplate.update(SwapMasterQueryUtil.deleteGFSSwapVesDeatail, new Object[] { swapId });
			jdbcTemplate.update(SwapMasterQueryUtil.deletePartnerSwapVesDeatail, new Object[] { swapId });
			jdbcTemplate.update(SwapMasterQueryUtil.deleteGFSSwapDeatail, new Object[] { swapId });
			jdbcTemplate.update(SwapMasterQueryUtil.deletePartnerSwapDeatail, new Object[] { swapId });
			jdbcTemplate.update(SwapMasterQueryUtil.deleteMasterCycleMapping, new Object[] { swapId });
			jdbcTemplate.update(SwapMasterQueryUtil.deleteSwap, new Object[] { swapId });
			rBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@Override
	public List<SelectivityBean> getPartnersList(String swapdec, String swaptype) {
		// TODO Auto-generated method stub
		List<SelectivityBean> listBean = new ArrayList<>();
		try {
			String rowsPartners = jdbcTemplate.queryForObject(SwapMasterQueryUtil.swapDeclaPartner, new Object[] { swapdec, swaptype }, String.class);
			String[] partner = rowsPartners.split(",");
			for (String row : partner) {
				SelectivityBean bean = new SelectivityBean();

				bean.setId(row.replaceAll("'", ""));
				bean.setText(jdbcTemplate.queryForObject(SwapMasterQueryUtil.mlo_name, new Object[] { row.replaceAll("'", "") }, String.class));

				listBean.add(bean);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return listBean;
	}

	@Override
	public SwapMasterBean getPartnerSwapList(String sector,String swapdec) {
		// TODO Auto-generated method stub
		SwapMasterBean objbean = new SwapMasterBean();
		List<SelectivityBean> newlist = new ArrayList<>();
		try {
			List<Map<String,Object>> rows = jdbcTemplate.queryForList(SwapMasterQueryUtil.swapGFSPartners,new Object[]{swapdec,sector});
			
			for (Map row : rows) {
				SelectivityBean bean = new SelectivityBean();

				bean.setId(row.get("id").toString());
				bean.setText(row.get("text").toString());

				newlist.add(bean);
			}
			
			objbean.setPartnersList(newlist);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}

	@Override
	public SwapMasterBean getPartnerSwapList(String sector, String swapdec, String partner) {
		// TODO Auto-generated method stub
		SwapMasterBean objbean = new SwapMasterBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapMasterQueryUtil.swapGFSTeusAlloc, new Object[] { swapdec, sector,partner });

			for (Map row : rows) {
				objbean.setGfsteus(BigInteger.valueOf((long) row.get("gfs_teus")));
				objbean.setGfsallocation(row.get("gfs_allocation").toString());
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}

	@Override
	public Double getVesselCapacity(String vessel) {
		// TODO Auto-generated method stub
		double capacity = 0.0;
		try {
			capacity = Double.parseDouble(String.valueOf(jdbcTemplate.queryForLong(SwapMasterQueryUtil.getvesselCapacity,vessel)));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return capacity;
	}

	@Override
	public List<CommonUtilityBean> getPort(String sector) {
		// TODO Auto-generated method stub
		List<CommonUtilityBean> portlist = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapMasterQueryUtil.GET_PORT_LIST, new Object[] { sector });
			
			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("port_iso_code"));
				bean.setText((String) row.get("port_iso_code"));

				portlist.add(bean);

			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return portlist;
	}

	@Override
	public SwapMasterBean getVesselDet(String swapId, String vessel, String cycle, String partner) {
		// TODO Auto-generated method stub
		SwapMasterBean bean = new SwapMasterBean();
		String [] cyclesplit = cycle.split(" - ");
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapMasterQueryUtil.GET_Vessel_Det, new Object[] { swapId,vessel,cyclesplit[1],cyclesplit[1],partner});
			
			for(Map row:rows) {
				
				bean.setGfsVesselCap(Integer.parseInt(row.get("gfs_vessel_cap").toString()));
				bean.setGfsteus(BigInteger.valueOf((long) row.get("gfs_teus")));
				
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@Override
	public SwapMasterBean getVesselDetNew(String swapId, String vessel, String cycle,String partner) {
		// TODO Auto-generated method stub
		SwapMasterBean bean = new SwapMasterBean();
		String [] cyclesplit = cycle.split(" - ");
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapMasterQueryUtil.GET_Vessel_Det_Partner, new Object[] { swapId,vessel,cyclesplit[1],cyclesplit[1],partner});
			
			for(Map row:rows) {
				
				bean.setNongfsVesselCap(Integer.parseInt(row.get("non_gfs_vessel_cap").toString()));
				bean.setNongfsteus(BigInteger.valueOf((long) row.get("non_gfs_teus")));
				
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<SelectivityBean> getPayerList(String cust) {
		// TODO Auto-generated method stub
		List<SelectivityBean> newlist = new ArrayList<>();
		try {
			List<Map<String,Object>> rows = jdbcTemplate.queryForList(SwapMasterQueryUtil.getPayerForSwap,new Object[]{cust});
			
			for (Map row : rows) {
				SelectivityBean bean = new SelectivityBean();

				bean.setId(row.get("id").toString());
				bean.setText(row.get("text").toString());

				newlist.add(bean);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return newlist;
	}

	@Override
	public List<SelectivityBean> getVendorList(String cust) {
		// TODO Auto-generated method stub
		List<SelectivityBean> newlist = new ArrayList<>();
		try {
			List<Map<String,Object>> rows = jdbcTemplate.queryForList(SwapMasterQueryUtil.GetVendorForSwap,new Object[]{});
			
			for (Map row : rows) {
				SelectivityBean bean = new SelectivityBean();

				bean.setId(row.get("id").toString());
				bean.setText(row.get("text").toString());

				newlist.add(bean);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return newlist;
	}

}
