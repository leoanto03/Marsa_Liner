package com.feedertech.salesmktg.swapdeclarationNew;

import java.math.BigInteger;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.deadFreightProvision.DeadFreightProvisionQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.salesmktg.swapmaster.SwapMasterBean;
import com.feedertech.salesmktg.swapmaster.SwapMasterQueryUtil;


@Transactional
@Repository
public class SwapDeclarationDAOImplNew implements SwapDeclarationDAONew {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<SelectivityBean> getswapList() {
		// TODO Auto-generated method stub
		List<SelectivityBean> listSwap = new ArrayList<>();
		try {
			listSwap = jdbcTemplate.query(SwapDeclarationQueryUtilNew.getswapList, new BeanPropertyRowMapper(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listSwap;
	}

	@Override
	@Transactional
	public SwapDeclarationResultBeanNew saveSwapDec(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		int value = 0;
		String swapDecID = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			swapDecID = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getIDAutoIncrement, String.class);

			value = jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaration,
					new Object[] { swapDecID, objBean.getSwapDec(), objBean.getSwapType(), objBean.getCycles(), userDetails.getUserId() });

			if (value > 0) {
				rBean = insertSwapDeclarationDetail(swapDecID, objBean, userDetails.getUserId(), "ADD");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	@Transactional
	private SwapDeclarationResultBeanNew insertSwapDeclarationDetail(String swapDecID, SwapDeclarationBeanNew objBean, String userId, String method) {
		// TODO Auto-generated method stub
		SwapDeclarationResultBeanNew rDtlbean = new SwapDeclarationResultBeanNew();
		int value = 0;
		int cycle = 1;
		int gfsid = 1;
		int partnerid = 1;
		try {
			ArrayList tableData = objBean.getSwapDeclarList();

			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);


				String cycles = map.get("gfsCycleFrom").toString();

				ArrayList charges = (ArrayList) map.get("charges");

				boolean newCycle = Boolean.parseBoolean(String.valueOf(map.get("newCycle")));
				double gfsTotTeus = Double.parseDouble(String.valueOf(map.get("gfsTotTeus")));
				double nongfsTotTeus = Double.parseDouble(String.valueOf(map.get("nongfsTotTeus")));
				double gfsTotSwap = Double.parseDouble(String.valueOf(map.get("gfsTotSwap")));
				double nongfsTotSwap = Double.parseDouble(String.valueOf(map.get("nongfsTotSwap")));
				double totDiff = Double.parseDouble(String.valueOf(map.get("totDiff")));
				double gfscompAmt = Double.parseDouble(String.valueOf(map.get("gfsTotComp")));
				double nongfscompAmt = Double.parseDouble(String.valueOf(map.get("nongfsTotComp")));

				for (int c = 0; c < charges.size(); c++) {

					HashMap mapCharges = (HashMap) charges.get(c);
					ArrayList gfscharges = (ArrayList) mapCharges.get("gfscharges");
					ArrayList partnerscharges = (ArrayList) mapCharges.get("partnerscharges");

					int gfspart = 1;
					int partgfs = 1;

					for (int marsa = 0; marsa < gfscharges.size(); marsa++) {

						HashMap mapgfsCharges = (HashMap) gfscharges.get(marsa);
						ArrayList chargesDetails = (ArrayList) mapgfsCharges.get("chargesDetails");

						double gfsProtot = Double.parseDouble(String.valueOf(mapgfsCharges.get("gfsProformaTot")));
						double gfsActtot = Double.parseDouble(String.valueOf(mapgfsCharges.get("gfsActualTot")));
						double gfsSwaptot = Double.parseDouble(String.valueOf(mapgfsCharges.get("gfsswapValueTot")));

						String gfsPartner = "";

						if (method.equalsIgnoreCase("ADD")) {
							gfsPartner = (String) mapgfsCharges.get("decGfsPartner");
						} else {
							gfsPartner = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getPartnerCode, new Object[] { (String) mapgfsCharges.get("gfsPartners") },
									String.class);
						}
						for (int j = 0; j < chargesDetails.size(); j++) {
							HashMap objchargesDetails = (HashMap) chargesDetails.get(j);

							String gfssector = (String) objchargesDetails.get("gfssector");
							String gfsVessel = (String) objchargesDetails.get("gfsVessel");
							ArrayList voyageDetails = (ArrayList) objchargesDetails.get("voyageDetails");
							
							System.out.print(cycles);
							System.out.print(gfsVessel);
							
							gfsid = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getuniqueGFSId,swapDecID,cycles,cycles,gfsVessel,gfsPartner);

							value = jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaGFSHdr,
									new Object[] { swapDecID, gfsid, gfspart, gfsPartner, gfssector, gfsVessel, cycles, gfsTotTeus, gfsTotSwap, totDiff, gfscompAmt, userId,gfsProtot,gfsActtot,gfsSwaptot,newCycle});

							for (int v = 0; v < voyageDetails.size(); v++) {
								HashMap objVoy = (HashMap) voyageDetails.get(v);

								String gfsVoyage = (String) objVoy.get("gfsvoyage");
								Double gfsProforma = checkDoubleData(objVoy.get("gfsproformaCost").toString());
								Double gfsActuals = checkDoubleData(objVoy.get("gfsactualCost").toString());
								String gfsComments = objVoy.get("gfscomments").toString();
								Double gfsCompAmt = checkDoubleData(objVoy.get("gfsamount").toString());
								Double gfsSwap = checkDoubleData(objVoy.get("gfsswapValue").toString());

								value = jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaGFSDTL,
										new Object[] { swapDecID, gfspart, cycles, gfsVoyage, gfsProforma, gfsActuals, gfsSwap, gfsCompAmt, gfsComments,gfsPartner,"N" });
								
								int count = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getSWAPJVCountUpdate, swapDecID, gfspart, cycles,gfsVoyage,gfsPartner);
								
								if(count ==0) {
								jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaForJV,new Object[] { swapDecID, gfspart, cycles,gfsVoyage,gfsPartner });
								}

							}
							gfspart++;
						}
					}

					for (int par = 0; par < partnerscharges.size(); par++) {

						HashMap mapgfsCharges = (HashMap) partnerscharges.get(par);
						ArrayList chargesDetailsNew = (ArrayList) mapgfsCharges.get("chargesDetailsNew");
						
						double nongfsSwaptot = Double.parseDouble(String.valueOf(mapgfsCharges.get("nongfsswapValueTot")));

						String nongfsPartner = "";

						if (method.equalsIgnoreCase("ADD")) {
							nongfsPartner = (String) mapgfsCharges.get("decNonGfsPartner");
						} else {
							nongfsPartner = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getPartnerCode, new Object[] { (String) mapgfsCharges.get("nongfsPartners") },
									String.class);
						}

						for (int j = 0; j < chargesDetailsNew.size(); j++) {
							HashMap objchargesDetails = (HashMap) chargesDetailsNew.get(j);

							String nongfssector = (String) objchargesDetails.get("nongfssector");
							String nongfsVessel = (String) objchargesDetails.get("nongfsVessel");
							ArrayList voyageDetailsNew = (ArrayList) objchargesDetails.get("voyageDetailsNew");
							
							System.out.print(cycles);
							System.out.print(nongfsVessel);

							partnerid = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getuniqueNONGFSId,swapDecID,cycles,cycles,nongfsVessel,nongfsPartner);

							value = jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaPartnerHdr, new Object[] { swapDecID, partnerid, partgfs, nongfsPartner,
									nongfssector, nongfsVessel, cycles, nongfsTotTeus, nongfsTotSwap, nongfscompAmt, userId,nongfsSwaptot });

							for (int v = 0; v < voyageDetailsNew.size(); v++) {
								HashMap objVoy = (HashMap) voyageDetailsNew.get(v);

								String nongfsVoyage = (String) objVoy.get("nongfsvoyage");
								Double nongfsProforma = checkDoubleData(objVoy.get("nongfsproformaCost").toString());
								Double nongfsActuals = checkDoubleData(objVoy.get("nongfsactualCost").toString());
								String nongfsComments = objVoy.get("nongfscomments").toString();
								Double nongfsCompAmt = checkDoubleData(objVoy.get("nongfsamount").toString());
								Double nongfsSwap = checkDoubleData(objVoy.get("nongfsswapValue").toString());

								value = jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaPartnerDTL,
										new Object[] { swapDecID, partgfs, cycles, nongfsVoyage, nongfsProforma, nongfsActuals, nongfsSwap, nongfsCompAmt, nongfsComments, nongfsPartner});
								
								int count = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getSWAPJVCountUpdate, swapDecID, partgfs, cycles, nongfsVoyage, nongfsPartner);

								if (count == 0) {
									jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaForJV, new Object[] { swapDecID, partgfs, cycles, nongfsVoyage, nongfsPartner });
								}

							}
							partgfs++;
						}
					}

				}
				cycle++;
			}

			if (value > 0) {
				rDtlbean.setSuccess(true);
			} else {
				rDtlbean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			rDtlbean.setSuccess(false);
		}
		return rDtlbean;
	}

	public double checkDoubleData(String value) {
		double val = 0.0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	@Override
	public SwapDeclarationResultBeanNew getswapmasterList() {
		// TODO Auto-generated method stub
		SwapDeclarationResultBeanNew rbean = new SwapDeclarationResultBeanNew();
		List<SwapDeclarationBeanNew> listSwap = new ArrayList<>();
		try {
			listSwap = jdbcTemplate.query(SwapDeclarationQueryUtilNew.getswapDecList, new BeanPropertyRowMapper(SwapDeclarationBeanNew.class));
			rbean.setSwapDecList(listSwap);
			if (!rbean.getSwapDecList().isEmpty()) {
				rbean.setSuccess(true);
			} else {
				rbean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			rbean.setSuccess(false);
		}
		return rbean;
	}

	@Override
	public SwapDeclarationResultBeanNew swapEditList(String swapDecId) {
	    SwapDeclarationBeanNew swapBean = new SwapDeclarationBeanNew();
	    SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
	    ArrayList<SwapDeclarationBeanNew> swapDeclist = new ArrayList<>();
	    int cycleS = 0;
	    try {

	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.getSwapDeclaHeader, new Object[] { swapDecId });

	        for (Map row : rows) {
	            swapBean.setSwapDec(getString(row.get("swap_dec")));
	            swapBean.setSwapType(getString(row.get("swap_type")));
	            swapBean.setCycles(getString(row.get("cycles")));
	        }

	        List<Map<String, Object>> rowsCycle = jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.getSwapDecCycle, new Object[] { swapDecId });

	        for (Map rowC : rowsCycle) {

	            SwapDeclarationBeanNew bean = new SwapDeclarationBeanNew();
	            SwapMasterBean chargebean = new SwapMasterBean();
	            ArrayList<SwapMasterBean> chargeslist = new ArrayList<>();
	            ArrayList<SwapMasterBean> gfsseclist = new ArrayList<>();
	            ArrayList<SwapMasterBean> partnersseclist = new ArrayList<>();
	            ArrayList<SwapMasterBean> alloclist = new ArrayList<>();

	            bean.setGfsTotSwap(getDouble(rowC.get("gfs_tot_swap_value")));
	            bean.setNongfsTotSwap(getDouble(rowC.get("non_gfs_tot_swap_value")));
	            bean.setGfsTotTeus(getDouble(rowC.get("gfs_tot_teus")));
	            bean.setNongfsTotTeus(getDouble(rowC.get("non_gfs_tot_teus")));
	            bean.setTotDiff(getDouble(rowC.get("difference")));
	            bean.setGfsTotComp(getDouble(rowC.get("gfs_tot_comp")));
	            bean.setNongfsTotComp(getDouble(rowC.get("non_gfs_tot_comp_amt")));
	            bean.setGfsCycleFrom(getString(rowC.get("gfs_cycle")));
	            bean.setNewCycle(Boolean.parseBoolean(getString(rowC.get("new_cycle"))));
	            
	            List<Map<String, Object>> allocation = jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.getallocationSummary,
	                    new Object[] { swapDecId, bean.getGfsCycleFrom(), swapDecId, bean.getGfsCycleFrom() });

	            int alloLen = allocation.size();
	            int len = 1;
	            int veCap = 0;
	            int totteus = 0;

	            for (Map alloc : allocation) {

	                SwapMasterBean allocbean = new SwapMasterBean();

	                allocbean.setVoyage(getString(alloc.get("voyage")));

	                if (!allocbean.getVoyage().equalsIgnoreCase("BLANK SAILING")) {

	                    allocbean.setVesselCap(getInt(alloc.get("vesselcap")));
	                    allocbean.setAllocteus(getInt(alloc.get("alloted")));

	                    veCap = veCap + allocbean.getVesselCap();
	                    totteus = totteus + allocbean.getAllocteus();
	                }

	                alloclist.add(allocbean);

	                if (len == alloLen) {
	                    allocbean = new SwapMasterBean();

	                    allocbean.setVoyage("TOTAL");
	                    allocbean.setVesselCap(veCap);
	                    allocbean.setAllocteus(totteus);
	                    alloclist.add(allocbean);
	                }

	                len++;
	            }
	            bean.setAllocationDet(alloclist);
	            
	            String [] cycleSplit = bean.getGfsCycleFrom().split(" - ");
	            if(cycleSplit.length > 1) {
	                cycleS = Integer.parseInt(cycleSplit[1]);
	            }
	            
	            int flag = 1;
	            int cnt = 0;

	            List<Map<String, Object>> rowsSec = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwaPARTNERS,
	                    new Object[] { swapBean.getSwapDec(), cycleS,cycleS });

	            for (Map rowS : rowsSec) {

	                ArrayList<SwapMasterBean> gfslist = new ArrayList<>();
	                ArrayList<SwapMasterBean> partnerslist = new ArrayList<>();
	                ArrayList<SelectivityBean> vesselist = new ArrayList<>();
	                ArrayList<SelectivityBean> nonvesselist = new ArrayList<>();
	                String partner = "";

	                SwapMasterBean gfssecbean = new SwapMasterBean();

	                gfssecbean.setGfsallocation(getString(rowS.get("gfs_allocation")));
	                
	                Object gfsToPartnerObj = rowS.get("gfs_to_partner");
	                if(gfsToPartnerObj != null) {
	                    gfssecbean.setGfsPartners(jdbcTemplate.queryForObject(SwapMasterQueryUtil.getGFSPartnersShortName, new Object[] { gfsToPartnerObj.toString() }, String.class));
	                } else {
	                    gfssecbean.setGfsPartners("");
	                }
	                gfssecbean.setDecGfsPartner(getString(rowS.get("gfs_to_partner")));

	                List<Map<String, Object>> rowsGFS = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwapGFS,
	                        new Object[] { swapBean.getSwapDec(),cycleS,cycleS, gfssecbean.getDecGfsPartner() });

	                for (Map row : rowsGFS) {
	                    SwapMasterBean gfsbean = new SwapMasterBean();
	                    ArrayList<SwapMasterBean> voylist = new ArrayList<>();
	                    SelectivityBean lBean = new SelectivityBean();

	                    if (!partner.equalsIgnoreCase(gfssecbean.getDecGfsPartner())) {
	                        vesselist = new ArrayList<>();
	                        partner = gfssecbean.getDecGfsPartner();
	                    }

	                    gfsbean.setGfssector(getString(row.get("gfs_sector")));
	                    gfsbean.setGfsVessel(getString(row.get("gfs_vessel")));
	                    gfsbean.setGfsVesselCap(getDouble(row.get("gfs_vessel_cap")));
	                    gfsbean.setGfsteus(getBigInt(row.get("gfs_teus")));
	                    gfsbean.setGfston(getDouble(row.get("gfs_tonnage")));
	                    gfsbean.setGfsperTeu(getDouble(row.get("gfs_ton_per_teu")));

	                    lBean.setId(getString(row.get("gfs_vessel")));
	                    lBean.setText(getString(row.get("gfs_vessel")));

	                    vesselist.add(lBean);

	                    gfsbean.setGfsvesselList(vesselist);
	                    
	                    cnt = cnt + 1;

	                    List<Map<String, Object>> rowsGFSVoy = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwapGFSVoy, new Object[] { swapDecId,cnt, bean.getGfsCycleFrom() });

	                    if (!rowsGFSVoy.isEmpty()) {
	                        for (Map rowVoy : rowsGFSVoy) {
	                            SwapMasterBean gfsbeanVoy = new SwapMasterBean();

	                            gfsbeanVoy.setGfsvoyage(getString(rowVoy.get("gfs_voyage")));
	                            gfsbeanVoy.setGfsproformaCost(getDouble(rowVoy.get("gfs_proforma")));
	                            gfsbeanVoy.setGfsactualCost(getDouble(rowVoy.get("gfs_actual")));
	                            gfsbeanVoy.setGfsswapValue(getDouble(rowVoy.get("gfs_swap_val")));
	                            gfsbeanVoy.setOldgfsswapValue(getDouble(rowVoy.get("gfs_swap_val")));
	                            gfsbeanVoy.setGfsamount(getDouble(rowVoy.get("gfs_comp_amt")));
	                            gfsbeanVoy.setGfscomments(getString(rowVoy.get("gfs_comments")));
	                            gfsbeanVoy.setButtonFlag(false);
	                            gfsbeanVoy.setVoyageClose(Boolean.parseBoolean(getString(rowVoy.get("voyageclose"))));
	                            gfsbeanVoy.setGfsjv(getString(rowVoy.get("gfsjv")));
	                            
	                            if(Boolean.parseBoolean(getString(rowVoy.get("diffFlag")))){
	                                bean.setAmtDiffFlag(true);
	                                gfsbeanVoy.setJvAmtDiff(true);
	                            }else {
	                                if(!bean.isAmtDiffFlag()) {
	                                    bean.setAmtDiffFlag(false);
	                                    gfsbeanVoy.setJvAmtDiff(false);
	                                }
	                            }
	                            
	                            if(gfsbeanVoy.getGfsvoyage().equalsIgnoreCase("BLANK VOYAGE")) {
	                                bean.setCompamt(true);
	                            }

	                            voylist.add(gfsbeanVoy);
	                            
	                            String isReversed = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.jvReversed,new Object[] {swapDecId,bean.getGfsCycleFrom(),gfsbeanVoy.getGfsvoyage(),gfssecbean.getDecGfsPartner()},String.class);
	                            
	                            if(getString(isReversed).equalsIgnoreCase("Y")) {
	                                jdbcTemplate.update(SwapDeclarationQueryUtilNew.removeJV,swapDecId,bean.getGfsCycleFrom(),gfsbeanVoy.getGfsvoyage());
	                            }
	                            
	                        }
	                    } else {
	                        SwapMasterBean gfsbeanVoy = new SwapMasterBean();
	                        gfsbeanVoy.setGfsvoyage("");
	                        gfsbeanVoy.setGfsproformaCost(0);
	                        gfsbeanVoy.setGfsactualCost(0);
	                        gfsbeanVoy.setGfsswapValue(0);
	                        gfsbeanVoy.setGfsamount(0);
	                        gfsbeanVoy.setGfscomments("");
	                        gfsbeanVoy.setButtonFlag(false);
	                        gfsbeanVoy.setVoyageClose(false);
	                        voylist.add(gfsbeanVoy);
	                    }
	                    gfsbean.setVoyageDetails(voylist);
	                    gfslist.add(gfsbean);
	                }

	                gfssecbean.setChargesDetails(gfslist);
	                gfsseclist.add(gfssecbean);

	                SwapMasterBean partsecbean = new SwapMasterBean();

	                partsecbean.setNongfsallocation(getString(rowS.get("non_gfs_allocation")));
	                
	                Object partToGfsObj = rowS.get("partner_to_gfs");
	                if(partToGfsObj != null) {
	                    partsecbean.setNongfsPartners(jdbcTemplate.queryForObject(SwapMasterQueryUtil.getGFSPartnersShortName, new Object[] { partToGfsObj.toString() }, String.class));
	                } else {
	                    partsecbean.setNongfsPartners("");
	                }
	                partsecbean.setDecNonGfsPartner(getString(partToGfsObj));

	                List<Map<String, Object>> rowsPartners = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwapPartner,
	                        new Object[] { swapBean.getSwapDec(),cycleS,cycleS, partsecbean.getDecNonGfsPartner() });

	                for (Map row : rowsPartners) {
	                    SwapMasterBean partnerbean = new SwapMasterBean();
	                    ArrayList<SwapMasterBean> voylistNew = new ArrayList<>();
	                    SelectivityBean lBean = new SelectivityBean();

	                    if (!partner.equalsIgnoreCase(partsecbean.getDecNonGfsPartner())) {
	                        nonvesselist = new ArrayList<>();
	                        partner = partsecbean.getDecNonGfsPartner();
	                    }

	                    partnerbean.setNongfssector(getString(row.get("non_gfs_sector")));
	                    partnerbean.setNongfsVessel(getString(row.get("non_gfs_vessel")));
	                    partnerbean.setNongfsVesselCap(getDouble(row.get("non_gfs_vessel_cap")));
	                    partnerbean.setNongfsteus(getBigInt(row.get("non_gfs_teus")));
	                    partnerbean.setNongfston(getDouble(row.get("non_gfs_tonnage")));
	                    partnerbean.setNongfsperTeu(getDouble(row.get("non_gfs_ton_per_teu")));

	                    lBean.setId(partnerbean.getNongfsVessel());
	                    lBean.setText(partnerbean.getNongfsVessel());

	                    nonvesselist.add(lBean);
	                    partnerbean.setVesselList(nonvesselist);

	                    List<Map<String, Object>> rowsGFSVoy = jdbcTemplate.queryForList(SwapMasterQueryUtil.getSwapNONGFSVoy, new Object[] { swapDecId,flag, bean.getGfsCycleFrom() });

	                    if (!rowsGFSVoy.isEmpty()) {
	                        for (Map rowVoy : rowsGFSVoy) {
	                            SwapMasterBean gfsbeanVoy = new SwapMasterBean();

	                            gfsbeanVoy.setNongfsvoyage(getString(rowVoy.get("non_gfs_voyage")));
	                            gfsbeanVoy.setNongfsproformaCost(getDouble(rowVoy.get("non_gfs_proforma")));
	                            gfsbeanVoy.setNongfsactualCost(getDouble(rowVoy.get("non_gfs_actual")));
	                            gfsbeanVoy.setNongfsswapValue(getDouble(rowVoy.get("non_gfs_swap_val")));
	                            gfsbeanVoy.setNongfsamount(getDouble(rowVoy.get("non_gfs_comp_amt")));
	                            gfsbeanVoy.setNongfscomments(getString(rowVoy.get("non_gfs_comments")));
	                            gfsbeanVoy.setButtonFlag(false);
	                            gfsbeanVoy.setVoyageClose(Boolean.parseBoolean(getString(rowVoy.get("voyageclose"))));
	                            gfsbeanVoy.setNongfsjv(getString(rowVoy.get("nongfsjv")));
	                            
	                            if(Boolean.parseBoolean(getString(rowVoy.get("diff_flag")))){
	                                bean.setAmtDiffFlag(true);
	                                gfsbeanVoy.setJvAmtDiff(true);
	                            }else {
	                                if(!bean.isAmtDiffFlag()) {
	                                    bean.setAmtDiffFlag(false);
	                                    gfsbeanVoy.setJvAmtDiff(false);
	                                }
	                            }

	                            if(gfsbeanVoy.getNongfsvoyage().equalsIgnoreCase("BLANK VOYAGE")) {
	                                bean.setCompamt(true);
	                            }
	                            
	                            voylistNew.add(gfsbeanVoy);
	                        }
	                    } else {
	                        SwapMasterBean gfsbeanVoy = new SwapMasterBean();
	                        gfsbeanVoy.setNongfsvoyage("");
	                        gfsbeanVoy.setNongfsproformaCost(0);
	                        gfsbeanVoy.setNongfsactualCost(0);
	                        gfsbeanVoy.setNongfsswapValue(0);
	                        gfsbeanVoy.setNongfsamount(0);
	                        gfsbeanVoy.setNongfscomments("");
	                        gfsbeanVoy.setButtonFlag(false);
	                        gfsbeanVoy.setVoyageClose(false);
	                        voylistNew.add(gfsbeanVoy);
	                    }

	                    partnerbean.setVoyageDetailsNew(voylistNew);
	                    partnerslist.add(partnerbean);
	                    flag++;
	                }

	                partsecbean.setChargesDetailsNew(partnerslist);
	                partnersseclist.add(partsecbean);
	            }

	            chargebean.setGfscharges(gfsseclist);
	            chargebean.setPartnerscharges(partnersseclist);
	            chargeslist.add(chargebean);
	            bean.setCharges(chargeslist);
	            swapDeclist.add(bean);
	            swapBean.setSwapDeclarList(swapDeclist);
	        }

	        rBean.setSwapDecBean(swapBean);
	        rBean.setSuccess(rBean.getSwapDecBean() != null);

	    } catch (Exception e) {
	        e.printStackTrace();
	        rBean.setSuccess(false);
	    }
	    return rBean;
	}

	// HELPER METHODS
	private String getString(Object obj) {
	    return (obj == null) ? "" : obj.toString();
	}

	private double getDouble(Object obj) {
	    if (obj == null) return 0.0;
	    try {
	        return Double.parseDouble(obj.toString());
	    } catch (Exception e) {
	        return 0.0;
	    }
	}

	private int getInt(Object obj) {
	    if (obj == null) return 0;
	    try {
	        return Integer.parseInt(obj.toString());
	    } catch (Exception e) {
	        return 0;
	    }
	}

	private BigInteger getBigInt(Object obj) {
	    if (obj == null) return BigInteger.ZERO;
	    try {
	        if (obj instanceof Number) {
	            return BigInteger.valueOf(((Number) obj).longValue());
	        }
	        return new BigInteger(obj.toString());
	    } catch (Exception e) {
	        return BigInteger.ZERO;
	    }
	}
	
	
	
	@Transactional
	@Override
	public SwapDeclarationResultBeanNew updateSwapDec(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		int value = 0;
		String swapDecID = objBean.getSwapDecId();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {

			value = jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateSwapDeclaration,
					new Object[] { objBean.getSwapDec(), objBean.getSwapType(), objBean.getCycles(), userDetails.getUserId(), swapDecID });

			if (value > 0) {
				jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteGFSSwapDecDetail, new Object[] { swapDecID });
				jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteGFSSwapvoyDetail, new Object[] { swapDecID });
				jdbcTemplate.update(SwapDeclarationQueryUtilNew.deletePartnerSwapDecDetail, new Object[] { swapDecID });
				jdbcTemplate.update(SwapDeclarationQueryUtilNew.deletePaartnerSwapvoyDetail, new Object[] { swapDecID });
				//rBean = insertSwapDeclarationDetail(swapDecID, objBean, userDetails.getUserId(), "UPDATE");
				
				
				value = 0;
				int cycle = 1;
				int gfsid = 1;
				int partnerid = 1;
				try {
					ArrayList tableData = objBean.getSwapDeclarList();

					for (int i = 0; i < tableData.size(); i++) {
						HashMap map = (HashMap) tableData.get(i);


						String cycles = map.get("gfsCycleFrom").toString();

						ArrayList charges = (ArrayList) map.get("charges");

						boolean newCycle = Boolean.parseBoolean(String.valueOf(map.get("newCycle")));
						double gfsTotTeus = Double.parseDouble(String.valueOf(map.get("gfsTotTeus")));
						double nongfsTotTeus = Double.parseDouble(String.valueOf(map.get("nongfsTotTeus")));
						double gfsTotSwap = Double.parseDouble(String.valueOf(map.get("gfsTotSwap")));
						double nongfsTotSwap = Double.parseDouble(String.valueOf(map.get("nongfsTotSwap")));
						double totDiff = Double.parseDouble(String.valueOf(map.get("totDiff")));
						double gfscompAmt = Double.parseDouble(String.valueOf(map.get("gfsTotComp")));
						double nongfscompAmt = Double.parseDouble(String.valueOf(map.get("nongfsTotComp")));

						for (int c = 0; c < charges.size(); c++) {

							HashMap mapCharges = (HashMap) charges.get(c);
							ArrayList gfscharges = (ArrayList) mapCharges.get("gfscharges");
							ArrayList partnerscharges = (ArrayList) mapCharges.get("partnerscharges");

							int gfspart = 1;
							int partgfs = 1;

							for (int marsa = 0; marsa < gfscharges.size(); marsa++) {

								HashMap mapgfsCharges = (HashMap) gfscharges.get(marsa);
								ArrayList chargesDetails = (ArrayList) mapgfsCharges.get("chargesDetails");

								double gfsProtot = Double.parseDouble(String.valueOf(mapgfsCharges.get("gfsProformaTot")));
								double gfsActtot = Double.parseDouble(String.valueOf(mapgfsCharges.get("gfsActualTot")));
								double gfsSwaptot = Double.parseDouble(String.valueOf(mapgfsCharges.get("gfsswapValueTot")));

								String gfsPartner = "";
								
									gfsPartner = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getPartnerCode, new Object[] { (String) mapgfsCharges.get("gfsPartners") },
											String.class);
								
								for (int j = 0; j < chargesDetails.size(); j++) {
									HashMap objchargesDetails = (HashMap) chargesDetails.get(j);

									String gfssector = (String) objchargesDetails.get("gfssector");
									String gfsVessel = (String) objchargesDetails.get("gfsVessel");
									ArrayList voyageDetails = (ArrayList) objchargesDetails.get("voyageDetails");
									
									System.out.print(cycles);
									System.out.print(gfsVessel);
									String chkno = "";
									
									if(chkno.isEmpty()) {									
									gfsid = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getuniqueGFSId,swapDecID,cycles,cycles,gfsVessel,gfsPartner);
									chkno = String.valueOf(gfsid);
									}else {		
										if(chkno.equals(String.valueOf(gfsid))) {
										chkno = "'"+gfsid+"'";
										} else {
											chkno = chkno+",'"+gfsid+"'";
										}
									gfsid = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getuniqueGFSIdwithNotIn,swapDecID,cycles,cycles,gfsVessel,gfsPartner,chkno);

									}
									value = jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaGFSHdr,
											new Object[] { swapDecID, gfsid, gfspart, gfsPartner, gfssector, gfsVessel, cycles, gfsTotTeus, gfsTotSwap, totDiff, gfscompAmt, userId,gfsProtot,gfsActtot,gfsSwaptot,newCycle});

									for (int v = 0; v < voyageDetails.size(); v++) {
										HashMap objVoy = (HashMap) voyageDetails.get(v);

										String gfsVoyage = (String) objVoy.get("gfsvoyage");
										Double gfsProforma = checkDoubleData(objVoy.get("gfsproformaCost").toString());
										Double gfsActuals = checkDoubleData(objVoy.get("gfsactualCost").toString());
										String gfsComments = objVoy.get("gfscomments").toString();
										Double gfsCompAmt = checkDoubleData(objVoy.get("gfsamount").toString());
										Double gfsSwap = checkDoubleData(objVoy.get("gfsswapValue").toString());
										
										if(objVoy.get("gfsswapValue").toString().equalsIgnoreCase(objVoy.get("oldgfsswapValue").toString())) {
											value = jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaGFSDTL,
													new Object[] { swapDecID, gfspart, cycles, gfsVoyage, gfsProforma, gfsActuals, gfsSwap, gfsCompAmt, gfsComments,gfsPartner,"N" });
										}else {
											value = jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaGFSDTL,
													new Object[] { swapDecID, gfspart, cycles, gfsVoyage, gfsProforma, gfsActuals, gfsSwap, gfsCompAmt, gfsComments,gfsPartner,"Y" });
										}

										int count = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getSWAPJVCountUpdate, swapDecID, gfspart, cycles,gfsVoyage,gfsPartner);
										
										if(count ==0) {
										jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaForJV,new Object[] { swapDecID, gfspart, cycles,gfsVoyage,gfsPartner });
										}

									}
									gfspart++;
								}
							}

							for (int par = 0; par < partnerscharges.size(); par++) {

								HashMap mapgfsCharges = (HashMap) partnerscharges.get(par);
								ArrayList chargesDetailsNew = (ArrayList) mapgfsCharges.get("chargesDetailsNew");
								
								double nongfsSwaptot = Double.parseDouble(String.valueOf(mapgfsCharges.get("nongfsswapValueTot")));

								String nongfsPartner = "";

								nongfsPartner = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getPartnerCode,
										new Object[] { (String) mapgfsCharges.get("nongfsPartners") }, String.class);

								for (int j = 0; j < chargesDetailsNew.size(); j++) {
									HashMap objchargesDetails = (HashMap) chargesDetailsNew.get(j);

									String nongfssector = (String) objchargesDetails.get("nongfssector");
									String nongfsVessel = (String) objchargesDetails.get("nongfsVessel");
									ArrayList voyageDetailsNew = (ArrayList) objchargesDetails.get("voyageDetailsNew");
									
									System.out.print(cycles);
									System.out.print(nongfsVessel);

									partnerid = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getuniqueNONGFSId,swapDecID,cycles,cycles,nongfsVessel,nongfsPartner);

									value = jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaPartnerHdr, new Object[] { swapDecID, partnerid, partgfs, nongfsPartner,
											nongfssector, nongfsVessel, cycles, nongfsTotTeus, nongfsTotSwap, nongfscompAmt, userId,nongfsSwaptot });

									for (int v = 0; v < voyageDetailsNew.size(); v++) {
										HashMap objVoy = (HashMap) voyageDetailsNew.get(v);

										String nongfsVoyage = (String) objVoy.get("nongfsvoyage");
										Double nongfsProforma = checkDoubleData(objVoy.get("nongfsproformaCost").toString());
										Double nongfsActuals = checkDoubleData(objVoy.get("nongfsactualCost").toString());
										String nongfsComments = objVoy.get("nongfscomments").toString();
										Double nongfsCompAmt = checkDoubleData(objVoy.get("nongfsamount").toString());
										Double nongfsSwap = checkDoubleData(objVoy.get("nongfsswapValue").toString());

										value = jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaPartnerDTL,
												new Object[] { swapDecID, partgfs, cycles, nongfsVoyage, nongfsProforma, nongfsActuals, nongfsSwap, nongfsCompAmt, nongfsComments, nongfsPartner});

										int count = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getSWAPJVCountUpdate, new Object [] {swapDecID, partgfs, cycles, nongfsVoyage, nongfsPartner}, Integer.class);

										if (count == 0) {
											int voycount = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getSWAPJVVoyCount, new Object[] {swapDecID, cycles, nongfsVoyage, nongfsPartner},Integer.class);
											
											if(voycount == 0) {
											jdbcTemplate.update(SwapDeclarationQueryUtilNew.addSwapDeclaForJV, new Object[] { swapDecID, partgfs, cycles, nongfsVoyage, nongfsPartner });
											} else {
												jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateSwapDeclaForJV, new Object[] { partgfs,swapDecID, cycles, nongfsVoyage, nongfsPartner });
											}
										}

									}
									partgfs++;
								}
							}

						}
						cycle++;
					}

					if (value > 0) {
						rBean.setSuccess(true);
					} else {
						rBean.setSuccess(false);
					}
					
				} catch (Exception e) {
					e.printStackTrace();
					rBean.setSuccess(false);
					throw new RuntimeException(e);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
			throw new RuntimeException(e);
		}
		return rBean;
	}

	@Override
	public SwapDeclarationResultBeanNew getSwapListExcess(String swapDecId) {
		// TODO Auto-generated method stub
		SwapDeclarationBeanNew swapBean = new SwapDeclarationBeanNew();
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		List<SelectivityBean> beanList = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.getSwapDeclaForExcess, new Object[] { swapDecId });

			int count = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getCountGFS, swapDecId);

			if (count == 0) {

				for (Map row : rows) {
					swapBean.setSwapDec(row.get("swap_dec").toString());
					swapBean.setSwapType(row.get("swap_type").toString());
					String[] cycle = row.get("cycles").toString().split(",");

					for (String cyclerow : cycle) {
						SelectivityBean bean = new SelectivityBean();
						bean.setId(cyclerow);
						bean.setText(cyclerow);
						beanList.add(bean);
					}
					swapBean.setCycleList(beanList);
					swapBean.setCycles(row.get("cycles").toString());
				}

			} else {

				for (Map row : rows) {
					swapBean.setSwapDec(row.get("swap_dec").toString());
					swapBean.setSwapType(row.get("swap_type").toString());
					String[] cycle = row.get("cycles").toString().split(",");

					for (String cyclerow : cycle) {
						SelectivityBean bean = new SelectivityBean();
						bean.setId(cyclerow);
						bean.setText(cyclerow);
						beanList.add(bean);
					}
					swapBean.setCycleList(beanList);
					swapBean.setCycles(row.get("gfs_cycle").toString());
				}

				editQuotationHandSon(swapDecId, swapBean);

			}

			rBean.setSwapDecBean(swapBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	public void editQuotationHandSon(String swapDecId, SwapDeclarationBeanNew swapBean) {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		ArrayList charges = new ArrayList<>();
		int qppId = 1;
		List<Map<String, Object>> secpolpod = null;
		try {

			String surname = "";

			HashMap map = new HashMap();
			
			int countgfs = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getgfsqpp,swapDecId);
			int countnongfs = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getnongfsqpp,swapDecId);

			if(countgfs > countnongfs) {
			secpolpod = jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.getSecPolPodDec, new Object[] { swapDecId });
			}else {
				secpolpod = jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.getSecPolPodDecNON, new Object[] { swapDecId });
			}

			for (Map rowsecpol : secpolpod) {

				SwapDeclarationBeanNew handBean = new SwapDeclarationBeanNew();
				SwapDeclarationBeanNew Bean = new SwapDeclarationBeanNew();
				ArrayList hanson = new ArrayList<>();
				ArrayList hansonswap = new ArrayList<>();
				ArrayList chargesList = new ArrayList<>();

				Bean.setGfssector(rowsecpol.get("gfs_sector") == null ? "" : rowsecpol.get("gfs_sector").toString());
				Bean.setGfsvoyage(rowsecpol.get("gfsvoyage") == null ? "" : rowsecpol.get("gfsvoyage").toString());
				Bean.setGfsPol(rowsecpol.get("gfs_pol") == null ? "" : rowsecpol.get("gfs_pol").toString());
				Bean.setGfsPod(rowsecpol.get("gfs_pod") == null ? "" : rowsecpol.get("gfs_pod").toString());
				Bean.setNongfssector(rowsecpol.get("partners_sector") == null ? "" : rowsecpol.get("partners_sector").toString());
				Bean.setNongfsvoyage(rowsecpol.get("nongfsvoyage") == null ? "" : rowsecpol.get("nongfsvoyage").toString());
				Bean.setNongfsPol(rowsecpol.get("partners_pol") == null ? "" : rowsecpol.get("partners_pol").toString());
				Bean.setNongfsPod(rowsecpol.get("partners_pod") == null ? "" : rowsecpol.get("partners_pod").toString());

				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.GET_CHARGES_GFS, new Object[] { swapDecId, qppId });

				for (Map row : rows1) {
					map = new HashMap();
					surname = (String) row.get("sur_name");
					map.put("Type", row.get("sur_name"));

					map.put("M20", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ? "NIL" : row.get("M20"));
					map.put("M40", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ? "NIL" : row.get("M40"));
					map.put("D20", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ? "NIL" : row.get("D20"));
					map.put("D40", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ? "NIL" : row.get("D40"));
					map.put("nilvalues", checkData((String) row.get("NIL_VAL")));

					hanson.add(map);
				}

				handBean.setHandson(hanson);
				chargesList.add(handBean);
				Bean.setChargesDetails(chargesList);

				chargesList = new ArrayList<>();

				List<Map<String, Object>> rowsswap = jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.GET_CHARGES_Partners, new Object[] { swapDecId, qppId });

				for (Map rowswap1 : rowsswap) {
					map = new HashMap();
					surname = (String) rowswap1.get("sur_name");
					map.put("Type", rowswap1.get("sur_name"));

					map.put("M20", checkData((String) rowswap1.get("NIL_VAL")).equalsIgnoreCase("NIL") ? "NIL" : rowswap1.get("M20"));
					map.put("M40", checkData((String) rowswap1.get("NIL_VAL")).equalsIgnoreCase("NIL") ? "NIL" : rowswap1.get("M40"));
					map.put("D20", checkData((String) rowswap1.get("NIL_VAL")).equalsIgnoreCase("NIL") ? "NIL" : rowswap1.get("D20"));
					map.put("D40", checkData((String) rowswap1.get("NIL_VAL")).equalsIgnoreCase("NIL") ? "NIL" : rowswap1.get("D40"));
					map.put("nilvalues", checkData((String) rowswap1.get("NIL_VAL")));

					hansonswap.add(map);
				}

				handBean.setHandsonswap(hansonswap);
				chargesList.add(handBean);
				Bean.setChargesDetailsNew(chargesList);

				charges.add(Bean);
				qppId++;
			}

			swapBean.setCharges(charges);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public SwapDeclarationResultBeanNew saveSwapDecExcess(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		SwapDeclarationResultBeanNew rDtlbean = new SwapDeclarationResultBeanNew();
		int value = 0;
		int qppId = 1;
		int qppId1 = 1;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			int count = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getCountGFS, objBean.getSwapDecId());

			if (count > 0) {
				try {
					jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteGFSSwapExcessDetail, new Object[] { objBean.getSwapDecId() });
					jdbcTemplate.update(SwapDeclarationQueryUtilNew.deletePartnerSwapExcessDetail, new Object[] { objBean.getSwapDecId() });
				} catch (Exception e) {
					e.printStackTrace();
				}

			}

			ArrayList tableData = objBean.getCharges();

			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
				ArrayList chargesDetailsNew = (ArrayList) map.get("chargesDetailsNew");
				String gfspol = (String) map.get("gfsPol");
				String gfspod = (String) map.get("gfsPod");
				String gfsSector = (String) map.get("gfssector");
				String partnerspol = (String) map.get("nongfsPol");
				String partnerspod = (String) map.get("nongfsPod");
				String partnersSector = (String) map.get("nongfssector");
				String gfsvoyage = (String) map.get("gfsvoyage");
				String nongfsvoyage = (String) map.get("nongfsvoyage");
				int gfsid = 1;
				int partnerid = 1;

				for (int j = 0; j < chargesDetails.size(); j++) {
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");

					for (int h = 0; h < handsonData.size(); h++) {
						HashMap handMap = (HashMap) handsonData.get(h);

						String surName = (String) handMap.get("Type");
						String surchargeCode = findSurchargeCode(checkData(surName));

						if (!checkData(surName).isEmpty() && !checkData(surchargeCode).isEmpty()) {

							double quantityValue_M20 = checkDoubleData(String.valueOf(handMap.get("M20")));
							double quantityValue_M40 = checkDoubleData(String.valueOf(handMap.get("M40")));
							double quantityValue_M45 = checkDoubleData(String.valueOf(handMap.get("M45")));
							double quantityValue_D20 = checkDoubleData(String.valueOf(handMap.get("D20")));
							double quantityValue_D40 = checkDoubleData(String.valueOf(handMap.get("D40")));
							double quantityValue_D45 = checkDoubleData(String.valueOf(handMap.get("D45")));

							//if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_D20 != 0.0) || (quantityValue_D40 != 0.0)) {

								value = jdbcTemplate.update(SwapDeclarationQueryUtilNew.insertSwapDecExcessGFS,
										new Object[] { objBean.getSwapDecId(), objBean.getSwapDec(), objBean.getCycles(), gfsid++, surchargeCode, quantityValue_M20,
												quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45, userDetails.getUserId(), gfspol,
												gfspod, gfsSector, qppId,gfsvoyage });
							//}

						}

					}

				}

				for (int j = 0; j < chargesDetailsNew.size(); j++) {
					HashMap objchargesDetails = (HashMap) chargesDetailsNew.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handsonswap");

					for (int h = 0; h < handsonData.size(); h++) {
						HashMap handMap = (HashMap) handsonData.get(h);

						String surName = (String) handMap.get("Type");
						String surchargeCode = findSurchargeCode(checkData(surName));

						if (!checkData(surName).isEmpty() && !checkData(surchargeCode).isEmpty()) {

							double quantityValue_M20 = checkDoubleData(String.valueOf(handMap.get("M20")));
							double quantityValue_M40 = checkDoubleData(String.valueOf(handMap.get("M40")));
							double quantityValue_M45 = checkDoubleData(String.valueOf(handMap.get("M45")));
							double quantityValue_D20 = checkDoubleData(String.valueOf(handMap.get("D20")));
							double quantityValue_D40 = checkDoubleData(String.valueOf(handMap.get("D40")));
							double quantityValue_D45 = checkDoubleData(String.valueOf(handMap.get("D45")));

						//	if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_D20 != 0.0) || (quantityValue_D40 != 0.0)) {

								value = jdbcTemplate.update(SwapDeclarationQueryUtilNew.insertSwapDecExcessPARTNERS,
										new Object[] { objBean.getSwapDecId(), objBean.getSwapDec(), objBean.getCycles(), partnerid++, surchargeCode, quantityValue_M20,
												quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45, userDetails.getUserId(), partnerspol,
												partnerspod, partnersSector, qppId1,nongfsvoyage });

						//	}

						}

					}

				}

				qppId++;
				qppId1++;

			}

			if (value > 0) {
				rDtlbean.setSuccess(true);
			} else {
				rDtlbean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			rDtlbean.setSuccess(false);
		}
		return rDtlbean;
	}

	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.findSurchargeCode, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value == "null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public SwapDeclarationResultBeanNew swapDecExcessUpdate(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		// SwapDeclarationResultBeanNew rDtlbean = new
		// SwapDeclarationResultBeanNew();
		// int value = 0;
		// int gfsid = 1;
		// int partnerid = 1;
		// UserDetail userDetails = (UserDetail)
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// try {
		//
		//
		// ArrayList tableData = objBean.getCharges();
		//
		// for (int i = 0; i < tableData.size(); i++) {
		// HashMap map = (HashMap) tableData.get(i);
		// ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
		// ArrayList chargesDetailsNew = (ArrayList)
		// map.get("chargesDetailsNew");
		//
		// for (int j = 0; j < chargesDetails.size(); j++) {
		// HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
		// ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
		//
		// for (int h = 0; h < handsonData.size(); h++) {
		// HashMap handMap = (HashMap) handsonData.get(h);
		//
		// String surName = (String) handMap.get("Type");
		// String surchargeCode = findSurchargeCode(checkData(surName));
		//
		// if (!checkData(surName).isEmpty() &&
		// !checkData(surchargeCode).isEmpty()) {
		//
		// double quantityValue_M20 =
		// checkDoubleData(String.valueOf(handMap.get("M20")));
		// double quantityValue_M40 =
		// checkDoubleData(String.valueOf(handMap.get("M40")));
		// double quantityValue_M45 =
		// checkDoubleData(String.valueOf(handMap.get("M45")));
		// double quantityValue_D20 =
		// checkDoubleData(String.valueOf(handMap.get("D20")));
		// double quantityValue_D40 =
		// checkDoubleData(String.valueOf(handMap.get("D40")));
		// double quantityValue_D45 =
		// checkDoubleData(String.valueOf(handMap.get("D45")));
		//
		// if((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) ||
		// (quantityValue_D20 != 0.0) || (quantityValue_D40 != 0.0)) {
		//
		// value =
		// jdbcTemplate.update(SwapDeclarationQueryUtilNew.insertSwapDecExcessGFS,
		// new Object[] {
		// objBean.getSwapDecId(),objBean.getSwapDec(),objBean.getCycles(),gfsid++,
		// surchargeCode,
		// quantityValue_M20, quantityValue_M40, quantityValue_M45,
		// quantityValue_D20, quantityValue_D40,
		// quantityValue_D45,userDetails.getUserId() });
		// }
		//
		// }
		//
		// }
		//
		// }
		//
		// for (int j = 0; j < chargesDetailsNew.size(); j++) {
		// HashMap objchargesDetails = (HashMap) chargesDetailsNew.get(j);
		// ArrayList handsonData = (ArrayList)
		// objchargesDetails.get("handsonswap");
		//
		// for (int h = 0; h < handsonData.size(); h++) {
		// HashMap handMap = (HashMap) handsonData.get(h);
		//
		// String surName = (String) handMap.get("Type");
		// String surchargeCode = findSurchargeCode(checkData(surName));
		//
		// if (!checkData(surName).isEmpty() &&
		// !checkData(surchargeCode).isEmpty()) {
		//
		// double quantityValue_M20 =
		// checkDoubleData(String.valueOf(handMap.get("M20")));
		// double quantityValue_M40 =
		// checkDoubleData(String.valueOf(handMap.get("M40")));
		// double quantityValue_M45 =
		// checkDoubleData(String.valueOf(handMap.get("M45")));
		// double quantityValue_D20 =
		// checkDoubleData(String.valueOf(handMap.get("D20")));
		// double quantityValue_D40 =
		// checkDoubleData(String.valueOf(handMap.get("D40")));
		// double quantityValue_D45 =
		// checkDoubleData(String.valueOf(handMap.get("D45")));
		//
		// if((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) ||
		// (quantityValue_D20 != 0.0) || (quantityValue_D40 != 0.0)) {
		//
		// value =
		// jdbcTemplate.update(SwapDeclarationQueryUtilNew.insertSwapDecExcessPARTNERS,
		// new Object[] {
		// objBean.getSwapDecId(),objBean.getSwapDec(),objBean.getCycles(),partnerid++,
		// surchargeCode,
		// quantityValue_M20, quantityValue_M40, quantityValue_M45,
		// quantityValue_D20, quantityValue_D40,
		// quantityValue_D45,userDetails.getUserId() });
		//
		// }
		//
		// }
		//
		// }
		//
		// }
		// }
		//
		// if (value > 0) {
		// rDtlbean.setSuccess(true);
		// } else {
		// rDtlbean.setSuccess(false);
		// }
		//
		// } catch (Exception e) {
		// e.printStackTrace();
		// rDtlbean.setSuccess(false);
		// }
		return null;
	}

	@Override
	public SwapDeclarationResultBeanNew getSwapCyclePartnerList(String swapId, String swapBased) {
		// TODO Auto-generated method stub
		List<SelectivityBean> cycles = new ArrayList<>();
		List<SelectivityBean> partners = new ArrayList<>();
		List<CommonUtilityBean> secList = new ArrayList<>();
		List<SelectivityBean> voyList = new ArrayList<>();
		String sector = "";
		String voyage = "";
		String cyclesRef = "";
		SwapDeclarationResultBeanNew rbean = new SwapDeclarationResultBeanNew();
		try {
			System.out.print(swapId);

			String cyc = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.cycleList, new Object[] { swapId }, String.class);

			String[] cycle = cyc.split(",");

			for (String cyclerow : cycle) {
				if (!cyclesRef.equalsIgnoreCase(cyclerow)) {
					SelectivityBean bean = new SelectivityBean();
					bean.setId(cyclerow);
					bean.setText(cyclerow);
					cyclesRef = cyclerow;
					cycles.add(bean);
				}
			}
			rbean.setCyclesList(cycles);

			// Based on seperation
			if (swapBased.equalsIgnoreCase("MARSALINER")) {

				 List<Map<String,Object>> row =
				 jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.partnersList,swapId);
				
				 for (Map partnerrow : row) {
				 SelectivityBean bean = new SelectivityBean();
				 bean.setId(partnerrow.get("element").toString());
				 bean.setText(partnerrow.get("mlo_short_name").toString());
				 partners.add(bean);
				 }
				 rbean.setPartnersList(partners);

				List<Map<String, Object>> rowsss = jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.sectorNDvoyageList, swapId);

				for (Map secvoy : rowsss) {

					if (!sector.equalsIgnoreCase(secvoy.get("gfs_sector").toString())) {
						CommonUtilityBean bean = new CommonUtilityBean();
						bean.setId(secvoy.get("gfs_sector").toString());
						bean.setText(secvoy.get("sector").toString());
						secList.add(bean);
						sector = secvoy.get("gfs_sector").toString();
					}

					if (!voyage.equalsIgnoreCase(secvoy.get("gfs_voyage").toString())) {
						SelectivityBean voybean = new SelectivityBean();
						voybean.setId(secvoy.get("gfs_voyage").toString());
						voybean.setText(secvoy.get("gfs_voyage").toString());
						voyList.add(voybean);
						voyage = secvoy.get("gfs_voyage").toString();
					}

				}
				rbean.setSecList(secList);
				rbean.setVoyList(voyList);
			} else {

				 List<Map<String,Object>> row =
				 jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.partnersList,swapId);
				
				 for (Map partnerrow : row) {
				 SelectivityBean bean = new SelectivityBean();
				 bean.setId(partnerrow.get("element").toString());
				 bean.setText(partnerrow.get("mlo_short_name").toString());
				 partners.add(bean);
				 }
				 rbean.setPartnersList(partners);

				List<Map<String, Object>> rowsss = jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.partnersectorNDvoyageList, swapId);

				for (Map secvoy : rowsss) {

					if (!sector.equalsIgnoreCase(secvoy.get("non_gfs_sector").toString())) {
						CommonUtilityBean bean = new CommonUtilityBean();
						bean.setId(secvoy.get("non_gfs_sector").toString());
						bean.setText(secvoy.get("sector").toString());
						secList.add(bean);
						sector = secvoy.get("non_gfs_sector").toString();
					}

					if (!voyage.equalsIgnoreCase(secvoy.get("non_gfs_voyage").toString())) {
						SelectivityBean voybean = new SelectivityBean();
						voybean.setId(secvoy.get("non_gfs_voyage").toString());
						voybean.setText(secvoy.get("non_gfs_voyage").toString());
						voyList.add(voybean);
						voyage = secvoy.get("non_gfs_voyage").toString();
					}

				}
				rbean.setSecList(secList);
				rbean.setVoyList(voyList);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}

	@Override
	public SwapDeclarationResultBeanNew deleteSwap(String swapDecId) {
		// TODO Auto-generated method stub
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		try {

			jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteGFSSwapDecChargesDetail, new Object[] { swapDecId });
			jdbcTemplate.update(SwapDeclarationQueryUtilNew.deletePartnerSwapDecChargesDetail, new Object[] { swapDecId });
			jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteGFSSwapDecDetail, new Object[] { swapDecId });
			jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteGFSSwapvoyDetail, new Object[] { swapDecId });
			jdbcTemplate.update(SwapDeclarationQueryUtilNew.deletePartnerSwapDecDetail, new Object[] { swapDecId });
			jdbcTemplate.update(SwapDeclarationQueryUtilNew.deletePaartnerSwapvoyDetail, new Object[] { swapDecId });
			jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteGFSSwapDec, new Object[] { swapDecId });

			rBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@Override
	public SwapDeclarationBeanNew getPartnerSwapProAct(String voyage) {
		// TODO Auto-generated method stub
		SwapDeclarationBeanNew bean = new SwapDeclarationBeanNew();
		try {

			int count = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getvoyageclosecount, voyage);

			if (count > 0) {
				bean.setVoyageClose(true);
			} else {
				bean.setVoyageClose(false);
			}

			List<Map<String, Object>> row = jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.getProAct, voyage, voyage, voyage, voyage);

			for (Map rows : row) {
				bean.setGfsproformaCost(Double.parseDouble(rows.get("proforma_cost").toString()));
			}

			String varname1 = "select amt from actual_for_swap('"+voyage+"')";

			double actamt = jdbcTemplate.queryForObject(varname1, Double.class);

			bean.setGfsactualCost(actamt);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public SwapDeclarationResultBeanNew compJvPost(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<SwapDeclarationBeanNew> newList = new ArrayList<>();
		List<SwapDeclarationBeanNew> nonnewList = new ArrayList<>();
		try {
			
			ArrayList tableData = objBean.getSwapDeclarList();
			String cycle = objBean.getJvCycle();

			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);

				String tempcycle = map.get("gfsCycleFrom").toString();
				
				if(tempcycle.equalsIgnoreCase(cycle)) {

				ArrayList charges = (ArrayList) map.get("charges");

//				double gfsTotTeus = Double.parseDouble(String.valueOf(map.get("gfsTotTeus")));
//				double nongfsTotTeus = Double.parseDouble(String.valueOf(map.get("nongfsTotTeus")));
//				double gfsTotSwap = Double.parseDouble(String.valueOf(map.get("gfsTotSwap")));
//				double nongfsTotSwap = Double.parseDouble(String.valueOf(map.get("nongfsTotSwap")));
//				double totDiff = Double.parseDouble(String.valueOf(map.get("totDiff")));
				double gfscompAmt = Double.parseDouble(String.valueOf(map.get("gfsTotComp")));
				double nongfscompAmt = Double.parseDouble(String.valueOf(map.get("nongfsTotComp")));

				for (int c = 0; c < charges.size(); c++) {

					HashMap mapCharges = (HashMap) charges.get(c);
					ArrayList gfscharges = (ArrayList) mapCharges.get("gfscharges");
					ArrayList partnerscharges = (ArrayList) mapCharges.get("partnerscharges");

					for (int marsa = 0; marsa < gfscharges.size(); marsa++) {

						HashMap mapgfsCharges = (HashMap) gfscharges.get(marsa);
						ArrayList chargesDetails = (ArrayList) mapgfsCharges.get("chargesDetails");
						String gfsPar = (String) mapgfsCharges.get("gfsPartners");

						for (int j = 0; j < chargesDetails.size(); j++) {
							HashMap objchargesDetails = (HashMap) chargesDetails.get(j);

							String gfssector = (String) objchargesDetails.get("gfssector");
							String gfsVessel = (String) objchargesDetails.get("gfsVessel");
							int gfsAlloc = (int) objchargesDetails.get("gfsVesselCap");
							int gfsteus = (int) objchargesDetails.get("gfsteus");
							ArrayList voyageDetails = (ArrayList) objchargesDetails.get("voyageDetails");

							for (int v = 0; v < voyageDetails.size(); v++) {
								HashMap objVoy = (HashMap) voyageDetails.get(v);
								int slno = 0;

								if (objVoy.get("gfsvoyage").toString().equalsIgnoreCase("BLANK VOYAGE")) {

									SwapDeclarationBeanNew newBean = new SwapDeclarationBeanNew();

									newBean.setGfsvoyage(objVoy.get("gfsvoyage").toString());
									newBean.setGfsamount(checkDoubleData(objVoy.get("gfsamount").toString()));
									newBean.setGfscomments(objVoy.get("gfscomments").toString());
									newBean.setGfssector(gfssector);
									newBean.setGfsteus(gfsteus);
									newBean.setGfsallocation(String.valueOf(gfsAlloc));
									newBean.setGfsVessel(gfsVessel);
									newBean.setRefCode("MARSALINER");
									newBean.setGfsPartners(gfsPar);
									newBean.setTeustotgfs(jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.gettotTeus,objBean.getSwapDec(),gfsPar));
									newList.add(newBean);
								}else {
									SwapDeclarationBeanNew newBean = new SwapDeclarationBeanNew();

									newBean.setGfsvoyage(objVoy.get("gfsvoyage").toString());
									newBean.setGfssector(gfssector);
									newBean.setGfsteus(gfsteus);
									newBean.setGfsallocation(String.valueOf(gfsAlloc));
									newBean.setGfsVessel(gfsVessel);
									newBean.setRefCode("MARSALINER");
									newBean.setGfsPartners(gfsPar);
									newBean.setTeustotgfs(jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.gettotTeus,objBean.getSwapDec(),gfsPar));
									newList.add(newBean);
								}
							}
						}
					}

					for (int par = 0; par < partnerscharges.size(); par++) {

						HashMap mapgfsCharges = (HashMap) partnerscharges.get(par);
						ArrayList chargesDetailsNew = (ArrayList) mapgfsCharges.get("chargesDetailsNew");
						String gfsPar = (String) mapgfsCharges.get("nongfsPartners");

						for (int j = 0; j < chargesDetailsNew.size(); j++) {
							HashMap objchargesDetails = (HashMap) chargesDetailsNew.get(j);

							String nongfssector = (String) objchargesDetails.get("nongfssector");
							String nongfsVessel = (String) objchargesDetails.get("nongfsVessel");
							int nongfsAlloc = (int) objchargesDetails.get("nongfsVesselCap");
							int nongfsteus = (int) objchargesDetails.get("nongfsteus");
							ArrayList voyageDetailsNew = (ArrayList) objchargesDetails.get("voyageDetailsNew");
							
							for (int v = 0; v < voyageDetailsNew.size(); v++) {
								HashMap objVoy = (HashMap) voyageDetailsNew.get(v);
								int slno = 0;
								
								if (objVoy.get("nongfsvoyage").toString().equalsIgnoreCase("BLANK VOYAGE")) {

								SwapDeclarationBeanNew nonnewBean = new SwapDeclarationBeanNew();		

								nonnewBean.setNongfsvoyage(objVoy.get("nongfsvoyage").toString());
								nonnewBean.setNongfsamount(checkDoubleData(objVoy.get("nongfsamount").toString()));
								nonnewBean.setNongfscomments(objVoy.get("nongfscomments").toString());
								nonnewBean.setNongfssector(nongfssector);
								nonnewBean.setNongfsteus(nongfsteus);
								nonnewBean.setNongfsallocation(String.valueOf(nongfsteus));
								nonnewBean.setNongfsVessel(nongfsVessel);
								nonnewBean.setRefCode("NONGFS");
								nonnewBean.setNongfsPartners(gfsPar);
								nonnewList.add(nonnewBean);
								} else {
									
									SwapDeclarationBeanNew nonnewBean = new SwapDeclarationBeanNew();		

									nonnewBean.setNongfsvoyage(objVoy.get("nongfsvoyage").toString());
									nonnewBean.setNongfssector(nongfssector);
									nonnewBean.setNongfsteus(nongfsteus);
									nonnewBean.setNongfsallocation(String.valueOf(nongfsteus));
									nonnewBean.setNongfsVessel(nongfsVessel);
									nonnewBean.setRefCode("NONGFS");
									nonnewBean.setNongfsPartners(gfsPar);
										nonnewList.add(nonnewBean);
										
								}
							}
						}
					}
				} 
				
				if (!newList.isEmpty() && !nonnewList.isEmpty()) {

					int jv = 0;
					String SwapDec = "";
					String gfspartner = "";
					String nongfspartner = "";
					String refernceNo = "";
					String journalVoucherNo = "";

					int slno = 0;
					if(gfscompAmt > 0) {
						
						String query = "";
						String company = "";
						String rem = "";

						String str = objBean.getJvDate();

						DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
						Date date = formatter.parse(CommonExcelUtils.checkEmptyString(str));
						SimpleDateFormat df = new SimpleDateFormat("yyyy");
						String jvYear = df.format(date);
						String jvDate = jvYear.substring(2);
						
						for (int n = 0; n < newList.size(); n++) {
							if(!newList.get(n).getGfsvoyage().equalsIgnoreCase("BLANK VOYAGE")) {
							query = "select company_wise from voyage where voyage_id  = '" + newList.get(n).getGfsvoyage() + "' ";
							company = jdbcTemplate.queryForObject(query, String.class);
							}else {
								rem += newList.get(n).getGfscomments();
							}
						}
						
						if(company.equals("")) {
							for (int n = 0; n < nonnewList.size(); n++) {
								if(!nonnewList.get(n).getNongfsvoyage().equalsIgnoreCase("BLANK VOYAGE")) {
									query = "select company_wise from voyage where voyage_id  = '" + nonnewList.get(n).getNongfsvoyage() + "' ";
									company = jdbcTemplate.queryForObject(query, String.class);
									}else {
										rem += nonnewList.get(n).getNongfscomments();
									}
							}
						}

						if (jv == 0) {
							journalVoucherNo = generateJournalNumber_New(company, str);
							refernceNo = getRefernce(company, journalVoucherNo, jvDate);
							System.out.println(":journalVoucherNo:::::::" + journalVoucherNo);
							SwapDec = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getswapDec, new Object[] { objBean.getSwapDec() }, String.class);
							String narration = "Swap Compensation - " + cycle + " - " + SwapDec + " swap type - " + objBean.getSwapType();

							jv = jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVHdr, journalVoucherNo, str, narration+" - "+rem, company, "M001", refernceNo,userDetails.getUserId());
						}

						if (jv > 0) {
							
							double gfstot = 0;
							for (int n = 0; n < newList.size(); n++) {
								//if (newList.get(v).getGfsPartners().equalsIgnoreCase(nonnewList.get(n).getNongfsPartners())) {
									gfstot = gfstot + newList.get(n).getGfsteus();
								//}
							}
							
							for (int v = 0; v < newList.size(); v++) {
								
							String remarks = "Swap Compensation - " + cycle + " - " + SwapDec + " - " + newList.get(v).getGfsPartners();

							// int count =
							// jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getSWAPJVCount,
							// objBean.getSwapDecId(), v+1, cycle,
							// newList.get(v).getGfsvoyage(),newList.get(v).getGfsPartners());
							// if (count > 0) {
							if(!newList.get(v).getGfsvoyage().equalsIgnoreCase("BLANK VOYAGE")) {
								
							double amt = (gfscompAmt / gfstot) * newList.get(v).getGfsteus();

							jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, amt * 1, 0, remarks+" - "+rem, "",
									newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "5007", "", amt, 0, ++slno, company, refernceNo,newList.get(v).getGfsvoyage());

							jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050003", "USD", 1, 0, amt * 1, remarks+" - "+rem, "",
									newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "2005", "", 0, amt, ++slno, company, refernceNo,newList.get(v).getGfsvoyage());

							gfspartner = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getswapPayer, new Object[] { objBean.getSwapDec(),objBean.getSwapDec(),newList.get(v).getGfssector(),newList.get(v).getGfsPartners(),cycle,cycle }, String.class);
							
							jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateCompJV, objBean.getSwapDecId(), cycle,newList.get(v).getGfsvoyage(),journalVoucherNo, amt, userDetails.getUserId(),str, newList.get(v).getGfsPartners(),gfspartner,"PAY");
							
							}
							}

							double nongfstot = 0;
							for (int n = 0; n < nonnewList.size(); n++) {
								//if (newList.get(v).getGfsPartners().equalsIgnoreCase(nonnewList.get(n).getNongfsPartners())) {
									nongfstot = nongfstot + nonnewList.get(n).getNongfsteus();
								//}
							}

							for (int u = 0; u < nonnewList.size(); u++) {
								
								String remarks = "Swap Compensation - " + cycle + " - " + SwapDec + " - " + nonnewList.get(u).getNongfsPartners();
								
								double pamt = (gfscompAmt / nongfstot) * nonnewList.get(u).getNongfsteus();

									jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, pamt * 1, 0, remarks+" - "+rem, "",
											nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(), nonnewList.get(u).getNongfssector(), "5007", "", pamt, 0,
											++slno, company, refernceNo,nonnewList.get(u).getNongfsvoyage());

									jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050003", "USD", 1, 0, pamt * 1, remarks+" - "+rem, "",
											nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(), nonnewList.get(u).getNongfssector(), "2005", "", 0, pamt,
											++slno, company, refernceNo,nonnewList.get(u).getNongfsvoyage());
									
							nongfspartner = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getnongfsswapPayer, new Object[] { objBean.getSwapDec(),objBean.getSwapDec(),nonnewList.get(u).getNongfssector(),nonnewList.get(u).getNongfsPartners(),cycle,cycle }, String.class);
							
							jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateCompJV, objBean.getSwapDecId(), cycle,nonnewList.get(u).getNongfsvoyage(),journalVoucherNo, pamt, userDetails.getUserId(),str, nonnewList.get(u).getNongfsPartners(),nongfspartner,"PAY");
								
							}
						

					}
					} else {
					
						String query = "";
						String company = "";
						String rem="";

						String str = objBean.getJvDate();

						DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
						Date date = formatter.parse(CommonExcelUtils.checkEmptyString(str));
						SimpleDateFormat df = new SimpleDateFormat("yyyy");
						String jvYear = df.format(date);
						String jvDate = jvYear.substring(2);
						
						for (int n = 0; n < newList.size(); n++) {
							if(!newList.get(n).getGfsvoyage().equalsIgnoreCase("BLANK VOYAGE")) {
							query = "select company_wise from voyage where voyage_id  = '" + newList.get(n).getGfsvoyage() + "' ";
							company = jdbcTemplate.queryForObject(query, String.class);
							}else {
								rem += newList.get(n).getGfscomments();
							}
						}
						
						if(company.equals("")) {
							for (int n = 0; n < nonnewList.size(); n++) {
								if(!nonnewList.get(n).getNongfsvoyage().equalsIgnoreCase("BLANK VOYAGE")) {
									query = "select company_wise from voyage where voyage_id  = '" + nonnewList.get(n).getNongfsvoyage() + "' ";
									company = jdbcTemplate.queryForObject(query, String.class);
									}else {
										rem += nonnewList.get(n).getNongfscomments();
									}
							}
						}

						if (jv == 0) {
							journalVoucherNo = generateJournalNumber_New(company, str);
							refernceNo = getRefernce(company, journalVoucherNo, jvDate);
							System.out.println(":journalVoucherNo:::::::" + journalVoucherNo);
							SwapDec = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getswapDec, new Object[] { objBean.getSwapDec() }, String.class);

							String narration = "Swap Compensation - " + cycle + " - " + SwapDec + " swap type - " + objBean.getSwapType();

							jv = jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVHdr, journalVoucherNo, str, narration, company, "M001", refernceNo,userDetails.getUserId());
						}

						if (jv > 0) {
							
							double gfstot = 0;
							for (int n = 0; n < newList.size(); n++) {
								//if (newList.get(v).getGfsPartners().equalsIgnoreCase(nonnewList.get(n).getNongfsPartners())) {
									gfstot = gfstot + newList.get(n).getGfsteus();
								//}
							}
							
							for (int v = 0; v < newList.size(); v++) {
								
							String remarks = "Swap Compensation - " + cycle + " - " + SwapDec + " - " + newList.get(v).getGfsPartners();

							// int count =
							// jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getSWAPJVCount,
							// objBean.getSwapDecId(), v+1, cycle,
							// newList.get(v).getGfsvoyage(),newList.get(v).getGfsPartners());
							// if (count > 0) {
							
								
							double amt = (nongfscompAmt / gfstot) * newList.get(v).getGfsteus();

							jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "10090018", "USD", 1, amt * 1, 0, remarks+" - "+rem, "",
									newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "1009", "", amt, 0, ++slno, company, refernceNo,newList.get(v).getGfsvoyage());

							jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, 0, amt * 1, remarks+" - "+rem, "",
									newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "5007", "", 0, amt, ++slno, company, refernceNo,newList.get(v).getGfsvoyage());

							gfspartner = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getswapPayer,
									new Object[] { objBean.getSwapDec(), objBean.getSwapDec(), newList.get(v).getGfssector(), newList.get(v).getGfsPartners(), cycle, cycle },
									String.class);

							jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateCompJV, objBean.getSwapDecId(), cycle, newList.get(v).getGfsvoyage(), journalVoucherNo, amt,
									userDetails.getUserId(),str, newList.get(v).getGfsPartners(), gfspartner,"NONPAY");

							}

							double nongfstot = 0;
							for (int n = 0; n < nonnewList.size(); n++) {
								//if (newList.get(v).getGfsPartners().equalsIgnoreCase(nonnewList.get(n).getNongfsPartners())) {
									nongfstot = nongfstot + nonnewList.get(n).getNongfsteus();
								//}
							}

							for (int u = 0; u < nonnewList.size(); u++) {
								
								String remarks = "Swap Compensation - " + cycle + " - " + SwapDec + " - " + nonnewList.get(u).getNongfsPartners();
								if(!nonnewList.get(u).getNongfsvoyage().equalsIgnoreCase("BLANK VOYAGE")) {
								double pamt = (nongfscompAmt / nongfstot) * nonnewList.get(u).getNongfsteus();

									jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "10090018", "USD", 1, pamt * 1, 0, remarks+" - "+rem, "",
											nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(), nonnewList.get(u).getNongfssector(), "1009", "", pamt, 0,
											++slno, company, refernceNo,nonnewList.get(u).getNongfsvoyage());

									jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, 0, pamt * 1, remarks+" - "+rem, "",
											nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(), nonnewList.get(u).getNongfssector(), "5007", "", 0, pamt,
											++slno, company, refernceNo,nonnewList.get(u).getNongfsvoyage());
									
									nongfspartner = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getnongfsswapPayer, new Object[] { objBean.getSwapDec(),
											objBean.getSwapDec(), nonnewList.get(u).getNongfssector(), nonnewList.get(u).getNongfsPartners(), cycle, cycle }, String.class);

									jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateCompJV, objBean.getSwapDecId(), cycle, nonnewList.get(u).getNongfsvoyage(),
											journalVoucherNo, pamt, userDetails.getUserId(),str, nonnewList.get(u).getNongfsPartners(), nongfspartner,"NONPAY");
										
							}
							}
						

					}
					}
					
					
					rBean.setJvNo(journalVoucherNo);
					
				}
						
				
			}
			}


			rBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@Transactional
	@Override
	public SwapDeclarationResultBeanNew swapJvPost(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<SwapDeclarationBeanNew> newList = new ArrayList<>();
		String  msg = "";
		String partner = "";
		String journalVoucherNo = "";
		int rowind = 0;
		try {

			ArrayList tableData = objBean.getSwapDeclarList();
			String cycle = objBean.getJvCycle();

			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);

				String tempcycle = map.get("gfsCycleFrom").toString();

				if (tempcycle.equalsIgnoreCase(cycle)) {

					ArrayList charges = (ArrayList) map.get("charges");

					for (int c = 0; c < charges.size(); c++) {

						HashMap mapCharges = (HashMap) charges.get(c);
						ArrayList gfscharges = (ArrayList) mapCharges.get("gfscharges");
						ArrayList partnerscharges = (ArrayList) mapCharges.get("partnerscharges");

						for (int marsa = 0; marsa < gfscharges.size(); marsa++) {

							HashMap mapgfsCharges = (HashMap) gfscharges.get(marsa);
							ArrayList chargesDetails = (ArrayList) mapgfsCharges.get("chargesDetails");
							String gfsPar = (String) mapgfsCharges.get("gfsPartners");

							if (objBean.getRowInd() == marsa) {

								for (int j = 0; j < chargesDetails.size(); j++) {
									HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
									
									rowind = rowind + 1;

									String gfssector = (String) objchargesDetails.get("gfssector");
									String gfsVessel = (String) objchargesDetails.get("gfsVessel");
									int gfsAlloc = (int) objchargesDetails.get("gfsVesselCap");
									int gfsteus = (int) objchargesDetails.get("gfsteus");
									ArrayList voyageDetails = (ArrayList) objchargesDetails.get("voyageDetails");

									for (int v = 0; v < voyageDetails.size(); v++) {
										HashMap objVoy = (HashMap) voyageDetails.get(v);
										int slno = 0;

										if (Boolean.parseBoolean(objVoy.get("buttonFlag").toString()) == true) {

											partner = gfsPar;

											if (!objVoy.get("gfsvoyage").toString().equalsIgnoreCase("BLANK VOYAGE")) {

												SwapDeclarationBeanNew newBean = new SwapDeclarationBeanNew();

												newBean.setGfsvoyage(objVoy.get("gfsvoyage").toString());
												newBean.setGfsactualCost(checkDoubleData(objVoy.get("gfsactualCost").toString()));
												newBean.setGfsproformaCost(checkDoubleData(objVoy.get("gfsproformaCost").toString()));
												newBean.setGfsswapValue(checkDoubleData(objVoy.get("gfsswapValue").toString()));
												newBean.setGfssector(gfssector);
												newBean.setGfsteus(gfsteus);
												newBean.setGfsallocation(String.valueOf(gfsAlloc));
												newBean.setGfsVessel(gfsVessel);
												newBean.setRefCode("MARSALINER");
												newBean.setRowInd(rowind);
												newBean.setGfsPartners(gfsPar);
												newBean.setTeustotgfs(jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.gettotTeus, objBean.getSwapDec(), gfsPar));
												newList.add(newBean);

											}
										}
									}
								}
							}else {
								rowind = rowind + chargesDetails.size();
							}
						}
					}

					if (!newList.isEmpty()) {

						int jv = 0;
						String SwapDec = "";
						String refernceNo = "";

						int slno = 0;
						for (int v = 0; v < newList.size(); v++) {

							if (partner.equalsIgnoreCase(newList.get(v).getGfsPartners())) {
								String str = objBean.getJvDate();

								DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
								Date date = formatter.parse(CommonExcelUtils.checkEmptyString(str));
								SimpleDateFormat df = new SimpleDateFormat("yyyy");
								String jvYear = df.format(date);
								String jvDate = jvYear.substring(2);

								String query = "select company_wise from voyage where voyage_id  = '" + newList.get(v).getGfsvoyage() + "' ";

								String company = jdbcTemplate.queryForObject(query, String.class);

								if (jv == 0) {
									journalVoucherNo = generateJournalNumber_New(company, str);
									refernceNo = getRefernce(company, journalVoucherNo, jvDate);
									System.out.println(":journalVoucherNo:::::::" + journalVoucherNo);
									SwapDec = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getswapDec, new Object[] { objBean.getSwapDec() }, String.class);

									String narration = "Swap Voyage - " + cycle + " - " + SwapDec + " swap type - " + objBean.getSwapType();

									jv = jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVHdr, journalVoucherNo, str, narration, company, "M001",
											refernceNo,userDetails.getUserId());
								}

								int count = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getSWAPJVCount, objBean.getSwapDecId(), newList.get(v).getRowInd(), cycle,
										newList.get(v).getGfsvoyage(), newList.get(v).getGfsPartners());
								if (count > 0) {

									String flag = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getSwapamount,
											new Object[] { objBean.getSwapDecId(), newList.get(v).getGfsPartners(), cycle, newList.get(v).getGfsvoyage(), newList.get(v).getRowInd(),
													objBean.getSwapDecId(), newList.get(v).getGfsPartners(), cycle, newList.get(v).getGfsvoyage(),newList.get(v).getRowInd() },
											String.class);

									if (flag.equalsIgnoreCase("Y")) {

										if (jv > 0) {

											String remarks = "Swap Voyage - " + cycle + " - " + SwapDec + " - " + newList.get(v).getGfsPartners();
											double totPostedAmount = 0;
											double postedamt = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getamount,
													new Object[] { objBean.getSwapDecId(), newList.get(v).getGfsPartners(), cycle, newList.get(v).getGfsvoyage(), newList.get(v).getRowInd() },
													Double.class);

											if (postedamt > 0) {

												double amt = newList.get(v).getGfsswapValue() - postedamt;

												if (amt != 0) {
													if (amt < 0) {

														jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, 0, Math.abs(amt) * 1, remarks, "",
																newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "2005", "", 0, Math.abs(amt), ++slno,
																company, refernceNo, newList.get(v).getGfsvoyage());

														jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, Math.abs(amt) * 1, 0, remarks, "",
																newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "5007", "", Math.abs(amt), 0, ++slno,
																company, refernceNo, newList.get(v).getGfsvoyage());

														if (Math.abs(
																amt) < jdbcTemplate
																		.queryForObject(
																				SwapDeclarationQueryUtilNew.get_lastposted_jv_amt, new Object[] { objBean.getSwapDecId(),
																						newList.get(v).getGfsPartners(), cycle, newList.get(v).getGfsvoyage(), newList.get(v).getRowInd() },
																				Double.class)) {
															totPostedAmount = postedamt - Math.abs(amt);
														} else {
															totPostedAmount = postedamt + Math.abs(amt);
														}

														jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateJVinSWAP, journalVoucherNo, Math.abs(amt), userDetails.getUserId(),
																totPostedAmount, objBean.getSwapDecId(), cycle, newList.get(v).getGfsvoyage(), newList.get(v).getGfsPartners());

													} else {

														jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, amt * 1, 0, remarks, "",
																newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "2005", "", amt, 0, ++slno,
																company, refernceNo, newList.get(v).getGfsvoyage());

														jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, 0, amt * 1, remarks, "",
																newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "5007", "", 0, amt, ++slno,
																company, refernceNo, newList.get(v).getGfsvoyage());

														if (Math.abs(
																amt) < jdbcTemplate
																		.queryForObject(
																				SwapDeclarationQueryUtilNew.get_lastposted_jv_amt, new Object[] { objBean.getSwapDecId(),
																						newList.get(v).getGfsPartners(), cycle, newList.get(v).getGfsvoyage(), newList.get(v).getRowInd()},
																				Double.class)) {
															totPostedAmount = postedamt - Math.abs(amt);
														} else {
															totPostedAmount = postedamt + Math.abs(amt);
														}

														jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateJVinSWAP, journalVoucherNo, amt, userDetails.getUserId(),
																totPostedAmount, objBean.getSwapDecId(), cycle, newList.get(v).getGfsvoyage(), newList.get(v).getGfsPartners());

													}
												}
											} else {

												double amt = newList.get(v).getGfsswapValue();
												
												if (amt != 0) {

												jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, amt * 1, 0, remarks, "",
														newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "2005", "", amt, 0, ++slno,
														company, refernceNo, newList.get(v).getGfsvoyage());

												jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, 0, amt * 1, remarks, "",
														newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "5007", "", 0, amt, ++slno,
														company, refernceNo, newList.get(v).getGfsvoyage());

												jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateJVinSWAP, journalVoucherNo, amt, userDetails.getUserId(), amt,
														objBean.getSwapDecId(), cycle, newList.get(v).getGfsvoyage(), newList.get(v).getGfsPartners());
												
												}

											}
										}

									}

								} else {

									if (jv > 0) {

										String remarks = "Swap Voyage - " + cycle + " - " + SwapDec + " - " + newList.get(v).getGfsPartners();

										double amt = newList.get(v).getGfsswapValue();

										if (amt != 0) {
										
										jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, amt * 1, 0, remarks, "",
												newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "2005", "", amt, 0, ++slno, company,
												refernceNo, newList.get(v).getGfsvoyage());

										jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, 0, amt * 1, remarks, "",
												newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "5007", "", 0, amt, ++slno, company,
												refernceNo, newList.get(v).getGfsvoyage());

										jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateJVinSWAP, journalVoucherNo, amt, userDetails.getUserId(), amt, objBean.getSwapDecId(),
												cycle, newList.get(v).getGfsvoyage(), newList.get(v).getGfsPartners());
										
										}

									}
								}
							}
						}

					}
				}
			}

			if (msg.equals("")) {
				rBean.setSuccess(true);
				rBean.setJvNo(journalVoucherNo);
			} else {
				rBean.setSuccess(true);
				rBean.setMessage(msg);
				rBean.setJvNo(journalVoucherNo);
			}

		} catch (Exception e) {
			e.printStackTrace();
			jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteJV, journalVoucherNo);
			rBean.setSuccess(false);
		}
		return rBean;
	}
	
	@Transactional
	@Override
	public SwapDeclarationResultBeanNew parSwapJvPost(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<SwapDeclarationBeanNew> nonnewList = new ArrayList<>();
		String msg = "";
		String partner = "";
		String journalVoucherNo = "";
		int rowind = 0;
		try {

			ArrayList tableData = objBean.getSwapDeclarList();
			String cycle = objBean.getJvCycle();

			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);

				String tempcycle = map.get("gfsCycleFrom").toString();

				if (tempcycle.equalsIgnoreCase(cycle)) {

					ArrayList charges = (ArrayList) map.get("charges");

					for (int c = 0; c < charges.size(); c++) {

						HashMap mapCharges = (HashMap) charges.get(c);
						ArrayList partnerscharges = (ArrayList) mapCharges.get("partnerscharges");

						for (int par = 0; par < partnerscharges.size(); par++) {

							HashMap mapgfsCharges = (HashMap) partnerscharges.get(par);
							ArrayList chargesDetailsNew = (ArrayList) mapgfsCharges.get("chargesDetailsNew");
							String gfsPar = (String) mapgfsCharges.get("nongfsPartners");
							
							if (objBean.getRowInd() == par) {

								for (int j = 0; j < chargesDetailsNew.size(); j++) {
									HashMap objchargesDetails = (HashMap) chargesDetailsNew.get(j);
									
									rowind = rowind + 1;

									String nongfssector = (String) objchargesDetails.get("nongfssector");
									String nongfsVessel = (String) objchargesDetails.get("nongfsVessel");
									int nongfsAlloc = (int) objchargesDetails.get("nongfsVesselCap");
									int nongfsteus = (int) objchargesDetails.get("nongfsteus");
									ArrayList voyageDetailsNew = (ArrayList) objchargesDetails.get("voyageDetailsNew");

									for (int v = 0; v < voyageDetailsNew.size(); v++) {
										HashMap objVoy = (HashMap) voyageDetailsNew.get(v);
										int slno = 0;
										
										if(Boolean.parseBoolean(objVoy.get("buttonFlag").toString()) == true) {
											
											partner = gfsPar;

										if (!objVoy.get("nongfsvoyage").toString().equalsIgnoreCase("BLANK VOYAGE")) {

											SwapDeclarationBeanNew nonnewBean = new SwapDeclarationBeanNew();

											nonnewBean.setNongfsvoyage(objVoy.get("nongfsvoyage").toString());
											nonnewBean.setNongfsactualCost(checkDoubleData(objVoy.get("nongfsactualCost").toString()));
											nonnewBean.setNongfsproformaCost(checkDoubleData(objVoy.get("nongfsproformaCost").toString()));
											nonnewBean.setNongfsswapValue(checkDoubleData(objVoy.get("nongfsswapValue").toString()));
											nonnewBean.setNongfssector(nongfssector);
											nonnewBean.setNongfsteus(nongfsteus);
											nonnewBean.setNongfsallocation(String.valueOf(nongfsteus));
											nonnewBean.setNongfsVessel(nongfsVessel);
											nonnewBean.setRefCode("NONGFS");
											nonnewBean.setRowInd(rowind);
											nonnewBean.setNongfsPartners(gfsPar);
											nonnewList.add(nonnewBean);

										}
										}
									}
								}
							}else {
								rowind = rowind + chargesDetailsNew.size();
							}
						}
					}

					if (!nonnewList.isEmpty()) {

						int jv = 0;
						String SwapDec = "";
						String refernceNo = "";

						int slno = 0;
						for (int v = 0; v < nonnewList.size(); v++) {

							if (partner.equalsIgnoreCase(nonnewList.get(v).getNongfsPartners())) {
								String str = objBean.getJvDate();

								DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
								Date date = formatter.parse(CommonExcelUtils.checkEmptyString(str));
								SimpleDateFormat df = new SimpleDateFormat("yyyy");
								String jvYear = df.format(date);
								String jvDate = jvYear.substring(2);

								String query = "select company_wise from voyage where voyage_id  = '" + nonnewList.get(v).getNongfsvoyage() + "' ";

								String company = jdbcTemplate.queryForObject(query, String.class);

								if (jv == 0) {
									journalVoucherNo = generateJournalNumber_New(company, str);
									refernceNo = getRefernce(company, journalVoucherNo, jvDate);
									System.out.println(":journalVoucherNo:::::::" + journalVoucherNo);
									SwapDec = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getswapDec, new Object[] { objBean.getSwapDec() }, String.class);

									String narration = "Partners Swap Voyage - " + cycle + " - " + SwapDec + " swap type - " + objBean.getSwapType();

									jv = jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVHdr, journalVoucherNo, str, narration, company, "M001",
											refernceNo,userDetails.getUserId());
//									jv = 1;
									rBean.setJvNo(journalVoucherNo);
								}
								
								try {
								
								int count = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getSWAPJVCount, objBean.getSwapDecId(), nonnewList.get(v).getRowInd(), cycle,
										nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getNongfsPartners());
								if (count > 0) {

									String flag = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getNONGFSSwapamount,
											new Object[] { objBean.getSwapDecId(), nonnewList.get(v).getNongfsPartners(), cycle, nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getRowInd(),
													objBean.getSwapDecId(), nonnewList.get(v).getNongfsPartners(), cycle, nonnewList.get(v).getNongfsvoyage(),nonnewList.get(v).getRowInd() },
											String.class);

									if (flag.equalsIgnoreCase("Y")) {

										if (jv > 0) {

											String remarks = "Swap Voyage - " + cycle + " - " + SwapDec + " - " + nonnewList.get(v).getNongfsPartners();
											double totPostedAmount = 0;
											double postedamt = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getamount,
													new Object[] { objBean.getSwapDecId(), nonnewList.get(v).getNongfsPartners(), cycle, nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getRowInd() },
													Double.class);

											if (postedamt > 0) {

												double pamt = nonnewList.get(v).getNongfsswapValue() - postedamt;

												if (pamt != 0) {
													if (pamt < 0) {

														jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, 0, Math.abs(pamt) * 1, remarks, "",
																nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getNongfsVessel(), nonnewList.get(v).getNongfssector(), "5007", "", 0, Math.abs(pamt),
																++slno, company, refernceNo, nonnewList.get(v).getNongfsvoyage());

														jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, Math.abs(pamt) * 1, 0, remarks, "",
																nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getNongfsVessel(), nonnewList.get(v).getNongfssector(), "2005", "", Math.abs(pamt), 0,
																++slno, company, refernceNo, nonnewList.get(v).getNongfsvoyage());

														if (Math.abs(
																pamt) < jdbcTemplate
																		.queryForObject(
																				SwapDeclarationQueryUtilNew.get_lastposted_jv_amt, new Object[] { objBean.getSwapDecId(),
																						nonnewList.get(v).getNongfsPartners(), cycle, nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getRowInd() },
																				Double.class)) {
															totPostedAmount = postedamt - Math.abs(pamt);
														} else {
															totPostedAmount = postedamt + Math.abs(pamt);
														}

														jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateJVinSWAP, journalVoucherNo, Math.abs(pamt), userDetails.getUserId(),
																totPostedAmount, objBean.getSwapDecId(), cycle, nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getNongfsPartners());

													} else {

														jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, pamt * 1, 0, remarks, "",
																nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getNongfsVessel(), nonnewList.get(v).getNongfssector(), "5007", "", pamt, 0,
																++slno, company, refernceNo, nonnewList.get(v).getNongfsvoyage());

														jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, 0, pamt * 1, remarks, "",
																nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getNongfsVessel(), nonnewList.get(v).getNongfssector(), "2005", "", 0, pamt,
																++slno, company, refernceNo, nonnewList.get(v).getNongfsvoyage());

//														if (Math.abs(
//																pamt) < jdbcTemplate
//																		.queryForObject(
//																				SwapDeclarationQueryUtilNew.get_lastposted_jv_amt, new Object[] { objBean.getSwapDecId(),
//																						nonnewList.get(v).getNongfsPartners(), cycle, nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getRowInd()},
//																				Double.class)) {
//															totPostedAmount = postedamt - Math.abs(pamt);
//														} else {
															totPostedAmount = postedamt + Math.abs(pamt);
//														}

														jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateJVinSWAP, journalVoucherNo, pamt, userDetails.getUserId(),
																totPostedAmount, objBean.getSwapDecId(), cycle, nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getNongfsPartners());

													}
												}
											} else {

												double pamt = nonnewList.get(v).getNongfsswapValue();
												
												if(pamt != 0) {

												jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, pamt * 1, 0, remarks, "",
														nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getNongfsVessel(), nonnewList.get(v).getNongfssector(), "5007", "", pamt, 0,
														++slno, company, refernceNo, nonnewList.get(v).getNongfsvoyage());

												jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, 0, pamt * 1, remarks, "",
														nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getNongfsVessel(), nonnewList.get(v).getNongfssector(), "2005", "", 0, pamt,
														++slno, company, refernceNo, nonnewList.get(v).getNongfsvoyage());

												jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateJVinSWAP, journalVoucherNo, pamt, userDetails.getUserId(), pamt,
														objBean.getSwapDecId(), cycle, nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getNongfsPartners());
												
												}

											}
										}

									}

								} else {

								if (jv > 0) {

									String remarks = "Partners Swap Voyage - " + cycle + " - " + SwapDec + " - " + nonnewList.get(v).getNongfsPartners();

									double pamt = nonnewList.get(v).getNongfsswapValue();
									
									if(pamt != 0) {

									jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, pamt * 1, 0, remarks, "",
											nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getNongfsVessel(), nonnewList.get(v).getNongfssector(), "5007", "", pamt, 0,
											++slno, company, refernceNo, nonnewList.get(v).getNongfsvoyage());

									jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, 0, pamt * 1, remarks, "",
											nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getNongfsVessel(), nonnewList.get(v).getNongfssector(), "2005", "", 0, pamt,
											++slno, company, refernceNo, nonnewList.get(v).getNongfsvoyage());

									jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateJVinSWAP, journalVoucherNo, pamt, userDetails.getUserId(), pamt, objBean.getSwapDecId(),
											cycle, nonnewList.get(v).getNongfsvoyage(), nonnewList.get(v).getNongfsPartners());
									
									}

								}
								}
								} catch (Exception e){
									e.printStackTrace();
									jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteJV, journalVoucherNo);
									rBean.setSuccess(false);
								}
							}
								
						}

					}
				}
			}

			if (msg.equals("")) {
				rBean.setSuccess(true);
				rBean.setJvNo(journalVoucherNo);
			} else {
				rBean.setSuccess(true);
				rBean.setMessage(msg);
				rBean.setJvNo(journalVoucherNo);
			}

		} catch (Exception e) {
			e.printStackTrace();
			jdbcTemplate.update(SwapDeclarationQueryUtilNew.deleteJV, journalVoucherNo);
			rBean.setSuccess(false);
		}
		return rBean;
	}

	public String getRefernce(String sCompanyCode, String journalNumber, String year) throws CustomException {
		String refno = "";
		String ref = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			ref = "FJV" + year;
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER_JV, new Object[] { ref, ref + "%" }, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			ref = "OJV" + year;
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS_JV, new Object[] { ref, ref + "%" }, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}

	public String generateJournalNumber_New(String sCompanyCode, String receiptDate) throws ParseException {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("location");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
		try {
			/*
			 * String sCurrentYear =
			 * String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 * sCurrentYear = sCurrentYear.substring(2);
			 */
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String recDate = receiptDateyear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				if(sLocnName.equalsIgnoreCase("SI")){
					sJVYearWithLike =  "GSIJV" + recDate + "%";
					sJVLocn =   "GSIJV";
					sJVYear =   "GSIJV" + recDate;
					sJVstartingNo = "GSIJV" + recDate + "00001";	
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("CH")){
					sJVYearWithLike =  "GCHJV" + recDate + "%";
					sJVLocn =   "GCHJV";
					sJVYear =   "GCHJV" + recDate;
					sJVstartingNo = "GCHJV" + recDate + "00001";	
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_CHINA, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("MA")){
					sJVYearWithLike = "GMAJV" + recDate + "%";
					sJVLocn = "GMAJV";
					sJVYear = "GMAJV" + recDate;
					sJVstartingNo = "GMAJV" + recDate + "00001";
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN_MALAYSIA, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				
				
			} else {
				sJVYearWithLike = "MJV" + recDate + "%";
				sJVYear = "MJV" + recDate;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + recDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW, new Object[] { sJVstartingNo, sJVLocn,
						sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	@Override
	public SwapDeclarationResultBeanNew getPortsForSwapExcess(String swapid, String sector, String refId) {
		// TODO Auto-generated method stub
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		List<SelectivityBean> portlist = new ArrayList<>();
		List<SelectivityBean> portlistNew = new ArrayList<>();
		try {
			if(refId.equalsIgnoreCase("MARSALINER")) {
				List<Map<String,Object>> row = jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.getGfsPort,swapid,sector);
				for(Map rows:row) {
					SelectivityBean bean = new SelectivityBean();
					bean.setId(rows.get("id").toString());
					bean.setText(rows.get("text").toString());
					portlist.add(bean);
				}
				rBean.setPortList(portlist);
			}else {
				List<Map<String,Object>> row = jdbcTemplate.queryForList(SwapDeclarationQueryUtilNew.getNONGfsPort,swapid,sector);
				for(Map rows:row) {
					SelectivityBean bean = new SelectivityBean();
					bean.setId(rows.get("id").toString());
					bean.setText(rows.get("text").toString());
					portlistNew.add(bean);
				}
				rBean.setPortListNew(portlistNew);
			}

			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	@Override
	public String getcycleTo(String swapId,String cycleNo) {
		// TODO Auto-generated method stub
		String cycleTo = "";
		try {
		cycleTo = jdbcTemplate.queryForObject(SwapMasterQueryUtil.getMastercycle,new Object[] {swapId,cycleNo,cycleNo},String.class);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return cycleTo;
	}
	
	@Transactional
	@Override
	public SwapDeclarationResultBeanNew swapJvPostOld(SwapDeclarationBeanNew objBean) {
		// TODO Auto-generated method stub
		SwapDeclarationResultBeanNew rBean = new SwapDeclarationResultBeanNew();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<SwapDeclarationBeanNew> newList = new ArrayList<>();
		List<SwapDeclarationBeanNew> nonnewList = new ArrayList<>();
		String msg = "";
		String journalVoucherNo = "";
		try {

			ArrayList tableData = objBean.getSwapDeclarList();
			String cycle = objBean.getJvCycle();

			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);

				String tempcycle = map.get("gfsCycleFrom").toString();

				if (tempcycle.equalsIgnoreCase(cycle)) {

					ArrayList charges = (ArrayList) map.get("charges");

					for (int c = 0; c < charges.size(); c++) {

						HashMap mapCharges = (HashMap) charges.get(c);
						ArrayList gfscharges = (ArrayList) mapCharges.get("gfscharges");
						ArrayList partnerscharges = (ArrayList) mapCharges.get("partnerscharges");

						for (int marsa = 0; marsa < gfscharges.size(); marsa++) {

							HashMap mapgfsCharges = (HashMap) gfscharges.get(marsa);
							ArrayList chargesDetails = (ArrayList) mapgfsCharges.get("chargesDetails");
							String gfsPar = (String) mapgfsCharges.get("gfsPartners");

							for (int j = 0; j < chargesDetails.size(); j++) {
								HashMap objchargesDetails = (HashMap) chargesDetails.get(j);

								String gfssector = (String) objchargesDetails.get("gfssector");
								String gfsVessel = (String) objchargesDetails.get("gfsVessel");
								int gfsAlloc = (int) objchargesDetails.get("gfsVesselCap");
								int gfsteus = (int) objchargesDetails.get("gfsteus");
								ArrayList voyageDetails = (ArrayList) objchargesDetails.get("voyageDetails");

								for (int v = 0; v < voyageDetails.size(); v++) {
									HashMap objVoy = (HashMap) voyageDetails.get(v);
									int slno = 0;

									if (!objVoy.get("gfsvoyage").toString().equalsIgnoreCase("BLANK VOYAGE")) {

										SwapDeclarationBeanNew newBean = new SwapDeclarationBeanNew();

										newBean.setGfsvoyage(objVoy.get("gfsvoyage").toString());
										newBean.setGfsactualCost(checkDoubleData(objVoy.get("gfsactualCost").toString()));
										newBean.setGfsproformaCost(checkDoubleData(objVoy.get("gfsproformaCost").toString()));
										newBean.setGfsswapValue(checkDoubleData(objVoy.get("gfsswapValue").toString()));
										newBean.setGfssector(gfssector);
										newBean.setGfsteus(gfsteus);
										newBean.setGfsallocation(String.valueOf(gfsAlloc));
										newBean.setGfsVessel(gfsVessel);
										newBean.setRefCode("MARSALINER");
										newBean.setGfsPartners(gfsPar);
										newBean.setTeustotgfs(jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.gettotTeus, objBean.getSwapDec(), gfsPar));
										newList.add(newBean);

									}
								}
							}
						}

						for (int par = 0; par < partnerscharges.size(); par++) {

							HashMap mapgfsCharges = (HashMap) partnerscharges.get(par);
							ArrayList chargesDetailsNew = (ArrayList) mapgfsCharges.get("chargesDetailsNew");
							String gfsPar = (String) mapgfsCharges.get("nongfsPartners");

							for (int j = 0; j < chargesDetailsNew.size(); j++) {
								HashMap objchargesDetails = (HashMap) chargesDetailsNew.get(j);

								String nongfssector = (String) objchargesDetails.get("nongfssector");
								String nongfsVessel = (String) objchargesDetails.get("nongfsVessel");
								int nongfsAlloc = (int) objchargesDetails.get("nongfsVesselCap");
								int nongfsteus = (int) objchargesDetails.get("nongfsteus");
								ArrayList voyageDetailsNew = (ArrayList) objchargesDetails.get("voyageDetailsNew");

								for (int v = 0; v < voyageDetailsNew.size(); v++) {
									HashMap objVoy = (HashMap) voyageDetailsNew.get(v);
									int slno = 0;

									if (!objVoy.get("nongfsvoyage").toString().equalsIgnoreCase("BLANK VOYAGE")) {

										SwapDeclarationBeanNew nonnewBean = new SwapDeclarationBeanNew();

										nonnewBean.setNongfsvoyage(objVoy.get("nongfsvoyage").toString());
										nonnewBean.setNongfsactualCost(checkDoubleData(objVoy.get("nongfsactualCost").toString()));
										nonnewBean.setNongfsproformaCost(checkDoubleData(objVoy.get("nongfsproformaCost").toString()));
										nonnewBean.setNongfsswapValue(checkDoubleData(objVoy.get("nongfsswapValue").toString()));
										nonnewBean.setNongfssector(nongfssector);
										nonnewBean.setNongfsteus(nongfsteus);
										nonnewBean.setNongfsallocation(String.valueOf(nongfsteus));
										nonnewBean.setNongfsVessel(nongfsVessel);
										nonnewBean.setRefCode("NONGFS");
										nonnewBean.setNongfsPartners(gfsPar);
										nonnewList.add(nonnewBean);

									}
								}
							}
						}
					}

					if (!newList.isEmpty() && !nonnewList.isEmpty()) {

						int jv = 0;
						String SwapDec = "";
						String refernceNo = "";

						if (objBean.getSwapType().equalsIgnoreCase("RVC")) {
							int slno = 0;
							for (int v = 0; v < newList.size(); v++) {

								String str = objBean.getJvDate();

								DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
								Date date = formatter.parse(CommonExcelUtils.checkEmptyString(str));
								SimpleDateFormat df = new SimpleDateFormat("yyyy");
								String jvYear = df.format(date);
								String jvDate = jvYear.substring(2);

								String query = "select company_wise from voyage where voyage_id  = '" + newList.get(v).getGfsvoyage() + "' ";

								String company = jdbcTemplate.queryForObject(query, String.class);

								int count = jdbcTemplate.queryForInt(SwapDeclarationQueryUtilNew.getSWAPJVCount, objBean.getSwapDecId(), v + 1, cycle,
										newList.get(v).getGfsvoyage(), newList.get(v).getGfsPartners());
								if (count > 0) {

									String flag = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getSwapamount,
											new Object[] { objBean.getSwapDecId(), newList.get(v).getGfsPartners(), cycle, newList.get(v).getGfsvoyage(), v + 1,
													objBean.getSwapDecId(), newList.get(v).getGfsPartners(), cycle, newList.get(v).getGfsvoyage(),v + 1 },
											String.class);

									if (flag.equalsIgnoreCase("Y")) {

										if (jv == 0) {
											journalVoucherNo = generateJournalNumber_New(company, str);
											refernceNo = getRefernce(company, journalVoucherNo, jvDate);
											System.out.println(":journalVoucherNo:::::::" + journalVoucherNo);
											SwapDec = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getswapDec, new Object[] { objBean.getSwapDec() }, String.class);

											String narration = "Swap Voyage - " + cycle + " - " + SwapDec + " swap type - " + objBean.getSwapType();

											jv = jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVHdr, journalVoucherNo, str, narration, company, "M001",
													refernceNo,userDetails.getUserId());
										}

										if (jv > 0) {

											String remarks = "Swap Voyage - " + cycle + " - " + SwapDec + " - " + newList.get(v).getGfsPartners();
											double totPostedAmount = 0;
											double postedamt = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getamount,
													new Object[] { objBean.getSwapDecId(), newList.get(v).getGfsPartners(), cycle, newList.get(v).getGfsvoyage(), v + 1 },
													Double.class);
											if (postedamt > 0) {

												double amt = newList.get(v).getGfsswapValue() - postedamt;

												if (amt != 0) {
													if (amt < 0) {

														jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, Math.abs(amt) * 1, 0,
																remarks, "", newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "5007",
																"", Math.abs(amt), 0, ++slno, company, refernceNo, newList.get(v).getGfsvoyage());

														if (Math.abs(
																amt) < jdbcTemplate
																		.queryForObject(
																				SwapDeclarationQueryUtilNew.get_lastposted_jv_amt, new Object[] { objBean.getSwapDecId(),
																						newList.get(v).getGfsPartners(), cycle, newList.get(v).getGfsvoyage(), v + 1 },
																				Double.class)) {
															totPostedAmount = postedamt - Math.abs(amt);
														} else {
															totPostedAmount = postedamt + Math.abs(amt);
														}

														jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateJVinSWAP, journalVoucherNo, Math.abs(amt), userDetails.getUserId(),
																totPostedAmount, objBean.getSwapDecId(), cycle, newList.get(v).getGfsvoyage(), newList.get(v).getGfsPartners());

														double nongfstot = 0;
														for (int n = 0; n < nonnewList.size(); n++) {
															if (newList.get(v).getGfsPartners().equalsIgnoreCase(nonnewList.get(n).getNongfsPartners())) {
																nongfstot = nongfstot + nonnewList.get(n).getNongfsteus();
															}
														}

														for (int u = 0; u < nonnewList.size(); u++) {
															if (newList.get(v).getGfsPartners().equalsIgnoreCase(nonnewList.get(u).getNongfsPartners())) {

																double pamt = (Math.abs(amt) / nongfstot) * nonnewList.get(u).getNongfsteus();

																jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, 0, pamt * 1,
																		remarks, "", nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(),
																		nonnewList.get(u).getNongfssector(), "5007", "", 0, pamt, ++slno, company, refernceNo,
																		nonnewList.get(u).getNongfsvoyage());

															}
														}
													} else {

														jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, 0, amt * 1, remarks,
																"", newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "5007", "", 0, amt,
																++slno, company, refernceNo, newList.get(v).getGfsvoyage());

//														if (Math.abs(
//																amt) < jdbcTemplate
//																		.queryForObject(
//																				SwapDeclarationQueryUtilNew.get_lastposted_jv_amt, new Object[] { objBean.getSwapDecId(),
//																						newList.get(v).getGfsPartners(), cycle, newList.get(v).getGfsvoyage(), v + 1 },
//																				Double.class)) {
//															totPostedAmount = postedamt - Math.abs(amt);
//														} else {
															totPostedAmount = postedamt + Math.abs(amt);
//														}

														jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateJVinSWAP, journalVoucherNo, amt, userDetails.getUserId(),
																totPostedAmount, objBean.getSwapDecId(), cycle, newList.get(v).getGfsvoyage(), newList.get(v).getGfsPartners());

														double nongfstot = 0;
														for (int n = 0; n < nonnewList.size(); n++) {
															if (newList.get(v).getGfsPartners().equalsIgnoreCase(nonnewList.get(n).getNongfsPartners())) {
																nongfstot = nongfstot + nonnewList.get(n).getNongfsteus();
															}
														}

														for (int u = 0; u < nonnewList.size(); u++) {
															if (newList.get(v).getGfsPartners().equalsIgnoreCase(nonnewList.get(u).getNongfsPartners())) {

																double pamt = (amt / nongfstot) * nonnewList.get(u).getNongfsteus();

																jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, pamt * 1, 0,
																		remarks, "", nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(),
																		nonnewList.get(u).getNongfssector(), "5007", "", pamt, 0, ++slno, company, refernceNo,
																		nonnewList.get(u).getNongfsvoyage());

															}
														}
													}
												}
											} else {
												double amt = newList.get(v).getGfsswapValue();

												jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, amt * 1, 0, remarks, "",
														newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "2005", "", amt, 0, ++slno,
														company, refernceNo, newList.get(v).getGfsvoyage());

												jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, 0, amt * 1, remarks, "",
														newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "5007", "", 0, amt, ++slno,
														company, refernceNo, newList.get(v).getGfsvoyage());

												jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateJVinSWAP, journalVoucherNo, amt, userDetails.getUserId(), amt,
														objBean.getSwapDecId(), cycle, newList.get(v).getGfsvoyage(), newList.get(v).getGfsPartners());

												double nongfstot = 0;
												for (int n = 0; n < nonnewList.size(); n++) {
													if (newList.get(v).getGfsPartners().equalsIgnoreCase(nonnewList.get(n).getNongfsPartners())) {
														nongfstot = nongfstot + nonnewList.get(n).getNongfsteus();
													}
												}

												for (int u = 0; u < nonnewList.size(); u++) {
													if (newList.get(v).getGfsPartners().equalsIgnoreCase(nonnewList.get(u).getNongfsPartners())) {

														double pamt = (amt / nongfstot) * nonnewList.get(u).getNongfsteus();

														jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, pamt * 1, 0, remarks,
																"", nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(), nonnewList.get(u).getNongfssector(),
																"5007", "", pamt, 0, ++slno, company, refernceNo, nonnewList.get(u).getNongfsvoyage());

														jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, 0, pamt * 1, remarks,
																"", nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(), nonnewList.get(u).getNongfssector(),
																"2005", "", 0, pamt, ++slno, company, refernceNo, nonnewList.get(u).getNongfsvoyage());

													}
												}
											}
											// }
											// }

										}
									} else {
										msg = "Please update the modified Value and try to post JV";
									}
								} else {

									String remarks = "Swap Voyage - " + cycle + " - " + SwapDec + " - " + newList.get(v).getGfsPartners();

									double amt = newList.get(v).getGfsswapValue();

									jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, amt * 1, 0, remarks, "",
											newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "2005", "", amt, 0, ++slno, company,
											refernceNo, newList.get(v).getGfsvoyage());

									jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, 0, amt * 1, remarks, "",
											newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "5007", "", 0, amt, ++slno, company,
											refernceNo, newList.get(v).getGfsvoyage());

									jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateJVinSWAP, journalVoucherNo, amt, userDetails.getUserId(), amt, objBean.getSwapDecId(),
											cycle, newList.get(v).getGfsvoyage(), newList.get(v).getGfsPartners());

									double nongfstot = 0;
									for (int n = 0; n < nonnewList.size(); n++) {
										if (newList.get(v).getGfsPartners().equalsIgnoreCase(nonnewList.get(n).getNongfsPartners())) {
											nongfstot = nongfstot + nonnewList.get(n).getNongfsteus();
										}
									}

									for (int u = 0; u < nonnewList.size(); u++) {
										if (newList.get(v).getGfsPartners().equalsIgnoreCase(nonnewList.get(u).getNongfsPartners())) {

											double pamt = (amt / nongfstot) * nonnewList.get(u).getNongfsteus();

											jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, pamt * 1, 0, remarks, "",
													nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(), nonnewList.get(u).getNongfssector(), "5007", "", pamt,
													0, ++slno, company, refernceNo, nonnewList.get(u).getNongfsvoyage());

											jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, 0, pamt * 1, remarks, "",
													nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(), nonnewList.get(u).getNongfssector(), "2005", "", 0,
													pamt, ++slno, company, refernceNo, nonnewList.get(u).getNongfsvoyage());

										}
									}
								}
							}
						} else {

							int slno = 0;
							boolean flag = false;
							for (int v = 0; v < newList.size(); v++) {

								String str = objBean.getJvDate();

								DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
								Date date = formatter.parse(CommonExcelUtils.checkEmptyString(str));
								SimpleDateFormat df = new SimpleDateFormat("yyyy");
								String jvYear = df.format(date);
								String jvDate = jvYear.substring(2);

								String query = "select company_wise from voyage where voyage_id  = '" + newList.get(v).getGfsvoyage() + "' ";

								String company = jdbcTemplate.queryForObject(query, String.class);

								if (jv == 0) {
									journalVoucherNo = generateJournalNumber_New(company, str);
									refernceNo = getRefernce(company, journalVoucherNo, jvDate);
									System.out.println(":journalVoucherNo:::::::" + journalVoucherNo);
									SwapDec = jdbcTemplate.queryForObject(SwapDeclarationQueryUtilNew.getswapDec, new Object[] { objBean.getSwapDec() }, String.class);

									String narration = "Swap Voyage - " + cycle + " - " + SwapDec + " swap type - " + objBean.getSwapType();

									jv = jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVHdr, journalVoucherNo, str, narration, company, "M001",
											refernceNo,userDetails.getUserId());

								}

								if (jv > 0) {

									String remarks = "Swap Voyage - " + cycle + " - " + SwapDec + " - " + newList.get(v).getGfsPartners();

									double amt = newList.get(v).getGfsswapValue();

									jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, amt * 1, 0, remarks, "",
											newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "2005", "", amt, 0, ++slno, company,
											refernceNo, newList.get(v).getGfsvoyage());

									jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, 0, amt * 1, remarks, "",
											newList.get(v).getGfsvoyage(), newList.get(v).getGfsVessel(), newList.get(v).getGfssector(), "5007", "", 0, amt, ++slno, company,
											refernceNo, newList.get(v).getGfsvoyage());

									jdbcTemplate.update(SwapDeclarationQueryUtilNew.updateJVinSWAP, journalVoucherNo, amt, userDetails.getUserId(), amt, objBean.getSwapDecId(),
											cycle, newList.get(v).getGfsvoyage(), newList.get(v).getGfsPartners());

									for (int u = 0; u < nonnewList.size(); u++) {
										if (newList.get(v).getGfsPartners().equalsIgnoreCase(nonnewList.get(u).getNongfsPartners())) {
											if (!flag) {
												if (newList.size() > nonnewList.size()) {

													double pamt = nonnewList.get(u).getNongfsswapValue();
													if (u == nonnewList.size() - 1) {
														flag = true;
													}

													jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, pamt * 1, 0, remarks, "",
															nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(), nonnewList.get(u).getNongfssector(), "5007",
															"", pamt, 0, ++slno, company, refernceNo, nonnewList.get(u).getNongfsvoyage());

													jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, 0, pamt * 1, remarks, "",
															nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(), nonnewList.get(u).getNongfssector(), "2005",
															"", 0, pamt, ++slno, company, refernceNo, nonnewList.get(u).getNongfsvoyage());
												} else {
													double pamt = nonnewList.get(u).getNongfsswapValue();
													flag = false;

													jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "50070007", "USD", 1, pamt * 1, 0, remarks, "",
															nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(), nonnewList.get(u).getNongfssector(), "5007",
															"", pamt, 0, ++slno, company, refernceNo, nonnewList.get(u).getNongfsvoyage());

													jdbcTemplate.update(DeadFreightProvisionQueryUtil.insertJVDtl, journalVoucherNo, "20050020", "USD", 1, 0, pamt * 1, remarks, "",
															nonnewList.get(u).getNongfsvoyage(), nonnewList.get(u).getNongfsVessel(), nonnewList.get(u).getNongfssector(), "2005",
															"", 0, pamt, ++slno, company, refernceNo, nonnewList.get(u).getNongfsvoyage());
												}
											}

										}
									}
								}

							}
						}

					}
				}
			}

			if (msg.equals("")) {
				rBean.setSuccess(true);
				rBean.setJvNo(journalVoucherNo);
			} else {
				rBean.setSuccess(true);
				rBean.setMessage(msg);
				rBean.setJvNo(journalVoucherNo);
			}

		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}
	

}
