package com.feedertech.master.thcatuqr;

public class ThcAtUqrQueryUtil {
	public static String count="select count(*) FROM thc_at_uqr_cost where (shipment ='' or shipment ='FIFO') and port=? and (null_or_empty(thc_pol_dt(?,?,?)::text ,thc_pod_dt(?,?,?)::text))::date between valid_from and coalesce(valid_till,now())"; 
	public static String containertypenew="select container_type as containerType from container_type_master";
public static String voyagecount="select count(*) from voyage voy INNER JOIN sector_master sm on sm.sector_code=voy.sector_id where voy.third_party='T' and sm.sec_CompaNy_Code in('C0001','C0003') and voy.activity_Code='A0003' and upper(trim(voy.vessel_optr)) not in ('IWS') and voy.voyage_id= ?";
	public static String list="select  quotation_no as qno,voyage_id,sector_id,pol,pod,coalesce(m20,0)  m20 ,coalesce(m40,0)  m40,coalesce(m45,0)  m45,coalesce(d20,0)  d20,coalesce(d40,0)  d40,coalesce(d45,0)  d45,coalesce(r20,0)  r20,coalesce(r40,0) r40,coalesce(di20,0) di20,coalesce(di40,0) di40,coalesce(ri20,0) ri20,coalesce(ri40,0) ri40,coalesce(mi20,0) mi20,coalesce(mi40,0) mi40,coalesce(oog20,0) oog20,coalesce(oog40,0) oog40,coalesce(oog_slot_loss,0) oog_slot_loss,coalesce(flexi_20,0) flexi_20,coalesce(flexi_40,0) flexi_40,coalesce(imco_20,0) imco_20,coalesce(imco_40,0) imco_40,coalesce(m20_rate,0) m20_rate,coalesce(m40_rate,0) m40_rate,coalesce(m45_rate,0) m45_rate,coalesce(d20_rate,0) d20_rate,coalesce(d40_rate,0) d40_rate,coalesce(d45_rate,0) d45_rate,coalesce(r20_rate,0) r20_rate,coalesce(r40_rate,0) r40_rate,coalesce(di20_rate,0) di20_rate,coalesce(di40_rate,0) di40_rate,coalesce(ri20_rate,0) ri20_rate,coalesce(ri40_rate,0) ri40_rate,coalesce(mi20_rate,0) mi20_rate,coalesce(mi40_rate,0) mi40_rate,coalesce(oog20_rate,0) oog20_rate,coalesce(oog40_rate,0)oog40_rate,coalesce(oog_loss_rate,0) oog_loss_rate,coalesce(flexi20_rate,0) flexi20_rate,coalesce(flexi40_rate,0) flexi40_rate,coalesce(im20_rate,0) im20_rate,coalesce(im40_rate,0) im40_rate  from VW_PQ_Report(?) where pol = ? limit 1";
	public static String containertypeforts="select container_type as containerType from container_type where  container_type!= 'RI20'and container_type!= 'RI40'";
	public static String ratelistcount="select count(*)  FROM thc_at_uqr_cost where port=?  ";
	public static String containertype="select container_type as containerType from container_type_master where container_type!= 'OOG_SLOT_LOSS' and container_type!= 'FLEXI20'  and container_type!= 'FLEXI40' order by container_type_id";
	public static String containerlistcount="select count(*) from  loading_summary where  voyage_id=? and pod=? and  pod_seq=? group by voyage_id,pod,pod_seq";
	public static String containerlist="SELECT  voyage_id as voyageId,pod_seq as podSeq,pod as pod,sum(m20) as m20,sum(m40) as m40, sum(m45) as m45,sum(d20) as d20,sum(d40) as d40,sum(d45) as d45,sum(r20) as r20, sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40, sum(imco_20) as imco20,sum(imco_40) as imco40,sum(flexi_20) as flexi20,sum(flexi_40) as flexi40,sum(di20) as di20,sum(di40) as di40,sum(ri20) as ri20,sum(ri40) as ri40,sum(OOG_SLOT_LOSS) as oogLoss FROM loading_summary where  voyage_id=? and pod=? and  pod_seq=? group by voyage_id,pod,pod_seq 	union 	SELECT  voyage_id as voyageId,port_sequence as podSeq,pol as pod,sum(m20) as m20,sum(m40) as m40, sum(m45) as m45,sum(d20) as d20,sum(d40) as d40,sum(d45) as d45,sum(r20) as r20, sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40, sum(imco_20) as imco20,sum(imco_40) as imco40,sum(flexi_20) as flexi20,sum(flexi_40) as flexi40,sum(di20) as di20,sum(di40) as di40,sum(ri20) as ri20,sum(ri40) as ri40,sum(OOG_SLOT_LOSS) as oogLoss FROM loading_summary where  voyage_id=? and pol=? and  port_sequence=? group by voyage_id,pol,port_sequence ";
	
	public static String containerlistLoad="SELECT  voyage_id as voyageId,port_sequence as podSeq,pol as pod,sum(m20) as m20,sum(m40) as m40, sum(m45) as m45,sum(d20) as d20,sum(d40) as d40,sum(d45) as d45,sum(r20) as r20, sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40, sum(imco_20) as imco20,sum(imco_40) as imco40,sum(flexi_20) as flexi20,sum(flexi_40) as flexi40,sum(di20) as di20,sum(di40) as di40,sum(ri20) as ri20,sum(ri40) as ri40,sum(OOG_SLOT_LOSS) as oogLoss FROM loading_summary where flag >= '1' and voyage_id=? and pol=? and  port_sequence=? group by voyage_id,pol,port_sequence ";

	
	public static String containerlistDis="SELECT  voyage_id as voyageId,pod_seq as podSeq,pod as pod,sum(m20) as m20,sum(m40) as m40, sum(m45) as m45,sum(d20) as d20,sum(d40) as d40,sum(d45) as d45,sum(r20) as r20, sum(r40) as r40,sum(oog20) as oog20,sum(oog40) as oog40, sum(imco_20) as imco20,sum(imco_40) as imco40,sum(flexi_20) as flexi20,sum(flexi_40) as flexi40,sum(di20) as di20,sum(di40) as di40,sum(ri20) as ri20,sum(ri40) as ri40,sum(OOG_SLOT_LOSS) as oogLoss FROM loading_summary where flag >= '1' and voyage_id=? and pod=? and  pod_seq=? group by voyage_id,pod,pod_seq ";

	public static String ratecount=	"SELECT distinct thc_at_uqr_cost.port,mh40,dh40, rh40, di20, di40,mi20, mi40, m20, m40, m45, d20, d40, d45, r20, r40, oog20,oog40, ri20, ri40, imco20, imco40,oogi20,oogi40,thc_at_uqr_cost.currency currency,service_tax FROM thc_at_uqr_cost where port=trim($2) and (null_or_empty(thc_pol_dt($1,$2,$3)::text ,thc_pod_dt($1,$2,$3)::text))::date between valid_from and coalesce(valid_till,now())";
	public static String portcount1="SELECT distinct thc_at_uqr_cost.port,mh40,dh40, rh40, di20, di40,mi20, mi40, m20, m40, m45, d20, d40, d45, r20, r40, oog20,oog40, ri20, ri40, imco20, imco40,oogi20,oogi40,thc_at_uqr_cost.currency currency,service_tax FROM thc_at_uqr_cost where port=trim($2) and (null_or_empty(thc_pol_dt($1,$2,$3)::text ,thc_pod_dt($1,$2,$3)::text))::date between valid_from and coalesce(valid_till,now())";
	public static String portcount=	"SELECT  port,m20 as m20,m40 as m40, m45 as m45,d20 as d20,d40 as d40,d45 as d45,r20 as r20, r40 as r40,oog20 as oog20,oog40 as oog40, imco20 as imco20,imco40 as imco40, ri20 as ri20,ri40 as ri40 FROM thc_at_uqr_cost where port=? group by port,thc_at_uqr_cost.m20,thc_at_uqr_cost.m40,thc_at_uqr_cost.m45,thc_at_uqr_cost.d20,thc_at_uqr_cost.d40,thc_at_uqr_cost.d45 ,thc_at_uqr_cost.r20,thc_at_uqr_cost.r40,thc_at_uqr_cost.oog20,thc_at_uqr_cost.oog40,thc_at_uqr_cost.imco20,thc_at_uqr_cost.imco40,thc_at_uqr_cost.ri20,thc_at_uqr_cost.ri40"; 
			
public static String totalcontainerlist="select distinct from_port_id as pod,port_sequence as podSeq  from voyage_port where voyage_id=? and is_next_voyage ='N' ";
	public static String VIEW_DATA = "select  id id,customer,SIMCOMPANYNAME(customer) customerName , port, coalesce(D20,0) D20,coalesce(D40,0) D40,coalesce(D45,0) D45, "
			+ "coalesce(M20,0) M20,coalesce(M40,0) M40,coalesce(M45,0) M45, " + "coalesce(R20,0) R20,coalesce(R40,0) R40,coalesce(OOG20,0) OOG20,coalesce(OOGI20,0) OOGI20, "
			+ "coalesce(OOG40,0) OOG40,coalesce(OOGI40,0) OOGI40, coalesce(IMCO20,0) IMCO20,coalesce(IMCO40,0) IMCO40,coalesce(MH40,0) Mh40,coalesce(DH40,0)Dh40,currency,shipment,"
			+ "coalesce(ri20,0) ri20,coalesce(ri40,0) ri40,coalesce(di20,0) di20,coalesce(di40,0) di40,coalesce(mi20,0) mi20,coalesce(mi40,0) mi40,coalesce(rh40,0) rh40,"
			+ "coalesce(general_mertic,0) generalMertic,coalesce(stevedore,0) stevedore,coalesce(flexi20,0) flexi20,coalesce(flexi40,0) flexi40,"
			+ "to_char(valid_from,'dd/mm/yyyy') as validFrom,to_char(valid_till,'dd/mm/yyyy') as validTill,coalesce(rate_type,'') as rateTypeNew " + "from thc_at_uqr_cost order by valid_till DESC";

	public static String getCustomerList = "select MLO_CODE as customerCode,(MLO_MASTER.MLO_SHORT_NAME ||chr(45)||MLO_NAME) as customer ,(MLO_MASTER.MLO_SHORT_NAME ||chr(45)||MLO_NAME) as id,(MLO_MASTER.MLO_SHORT_NAME ||chr(45)||MLO_NAME) as text"
			+ " from MLO_MASTER order by MLO_MASTER.MLO_CODE";

	public static String getBillIdAutoIncrement = "select 'SC'|| nextval('STACK_COST_ID_SEQ') ";

	public static String SELECT_ID = "select coalesce(max(id), 0)+1 from thc_at_uqr_cost";

	public static String GENERATE_OLD_ID = "select  coalesce(max(id), 0) from thc_at_uqr_cost where customer= ? and port=?";

	public static String PREVIOUS_ID_UPDATE = "update thc_at_uqr_cost set  " + " valid_till=to_date(?,'dd/mm/yyyy')-1"
			+ " where id in (select max(id) from thc_at_uqr_cost where customer= ? and port=? and rate_type=?)";

	public static String INSERT = "INSERT INTO thc_at_uqr_cost (id,customer,port,m20,m40, m45"
			+ ",d20,d40, d45,dh40,mh40, r20,r40,imco20,imco40, oog20,oog40,created_by,created_dt,currency,shipment,ri20,ri40,di20,di40,mi20,mi40,rh40,general_mertic,valid_from,stevedore,oogi20,oogi40,flexi20,flexi40,rate_type)"
			+ " VALUES (?,?,?, ?,?,?," + " ?,?,?, ?,?," + "?,?, ?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?)";

	public static String UPDATE = "UPDATE thc_at_uqr_cost  set m20=?,m40=?, m45=?"
			+ ",d20=?,d40=?, d45=?,dh40=?,mh40=?, r20=?,r40=?,imco20=?,imco40=?, oog20=?,oog40=?,modified_by=?,modified_dt =now(),currency=?,shipment=?,ri20=?,ri40=?,di20=?,di40=?,mi20=?,mi40=?,rh40=?"
			+ ",general_mertic =?,valid_from = to_date(?,'dd-mm-yy'),stevedore =? ,oogi20=? ,oogi40=?,flexi20=?,flexi40=? where customer=? and port=?";

	public final static String DELETE = "delete from thc_at_uqr_cost where id=?";

	public static String EDIT = "select  id id,customer,SIMCOMPANYNAME(customer) customerName , port, coalesce(D20,0) D20,coalesce(D40,0) D40,coalesce(D45,0) D45, "
			+ "coalesce(M20,0) M20,coalesce(M40,0) M40,coalesce(M45,0) M45, " + "coalesce(R20,0) R20,coalesce(R40,0) R40,coalesce(OOG20,0) OOG20, "
			+ "coalesce(OOG40,0) OOG40, coalesce(IMCO20,0) IMCO20,coalesce(IMCO40,0) IMCO40,coalesce(MH40,0) Mh40,coalesce(DH40,0)Dh40,currency, "
			+ "coalesce(ri20,0) ri20,coalesce(ri40,0) ri40,coalesce(di20,0) di20,coalesce(di40,0) di40,coalesce(mi20,0) mi20,coalesce(mi40,0) mi40,coalesce(rh40,0) rh40,"
			+ "coalesce(general_mertic,0) generalMertic,coalesce(stevedore,0) stevedore,"
			+ "to_char(valid_from,'dd/mm/yyyy') as validFrom,to_char(valid_till,'dd/mm/yyyy') as validTill,coalesce(OOGI20,0) OOGI20,coalesce(OOGI40,0) OOGI40,coalesce(flexi20,0) flexi20,coalesce(flexi40,0) flexi40 " + "from thc_at_uqr_cost where id=?";

	public final static String GET_VOYAGE_PORTS = "select distinct from_port_id port, port_sequence   from voyage_port where voyage_id=?  order by port_sequence";// and
																																									// from_port_id
																																									// in
																																									// ('ICT','UQR','IQSK','IQSG','IQSP','IQSS')

	/*public final static String GET_THC_AT_UQR_COST = "select port, voyage_id,coalesce(sum(cost),0) as cost,trim(port_sequence) port_sequence, sum(total_weight) total_weight,max(General_mertic) General_mertic, "
			+ "    max(mh40) mh40, " + "       max(dh40) dh40, max(rh40) rh40, max(di20) di20 , max(di40) di40, "
			+ "         max(mi20) mi20, max(mi40) mi40, max(m20) m20, max(m40) m40, max(m45) m45, max(d20) d20, max(d40) d40, max(d45) d45, "
			+ "          max(r20)  r20, max(r40) r40, max(oog20) oog20, " + "       max(oog40) oog40, max(ri20) ri20, max(ri40) ri40 ,  max(imco20) imco20, max(imco40) imco40, "
			
			+ "    max(lcmh40) lcmh40, " + "       max(lcdh40) lcdh40, max(lcrh40) lcrh40, max(lcdi20) lcdi20 , max(lcdi40) lcdi40, "
			+ "         max(lcmi20) lcmi20, max(lcmi40) lcmi40, max(lcm20) lcm20, max(lcm40) lcm40, max(lcm45) lcm45, max(lcd20) lcd20, max(lcd40) lcd40, max(lcd45) lcd45, "
			+ "          max(lcr20)  lcr20, max(lcr40) lcr40, max(lcoog20) lcoog20, " + "       max(lcoog40) lcoog40, max(lcri20) lcri20, max(lcri40) lcri40 ,  max(lcimco20) lcimco20, max(lcimco40) lcimco40, "
			
			+ "          sum(lmh40) lmh40, " + "       sum(ldh40) ldh40,  sum(lrh40) lrh40,  sum( ldi20) ldi20 ,  sum(ldi40) ldi40, "
			+ "         sum(lmi20) lmi20,  sum(lmi40) lmi40, sum( lm20) lm20,  sum(lm40) lm40,  sum(lm45) lm45, " + "         sum(ld20) ld20,  sum(ld40) ld40,  sum(ld45) ld45, "
			+ "          sum(lr20)  lr20,  sum(lr40) lr40, sum(loog20) loog20, "
			+ "        sum(loog40) loog40,  sum(lri20) lri20,  sum(lri40) lri40 ,  sum(limco20) limco20,  sum(limco40) limco40,max(STEVEDORE) STEVEDORE,sum(STEVEDOREcost) STEVEDOREcost,sum(noofcontainer) noofcontainer,coalesce(sum(loogi20),0) loogi20,coalesce(sum(loogi40),0) loogi40,coalesce(max(oogi20),0) oogi20,coalesce(max(oogi40),0) oogi40,coalesce(max(lcoogi20),0) lcoogi20,"
			+ "  coalesce(max(lcoogi40),0) lcoogi40,coalesce(max(exchangerate),1) exchangerate, "
			+"         max(import_mh40) import_mh40,  max(import_dh40) import_dh40,  max(import_rh40) import_rh40,  max(import_di20) import_di20, max(import_di40) import_di40, "+  
			" max(import_mi20) import_mi20,  max(import_mi40) import_mi40,  max(import_m20) import_m20,  max(import_m40) import_m40, max(import_m45) import_m45, "+
        " max(import_d20) import_d20,  max(import_d40) import_d40,  max(import_d45) import_d45,  max(import_r20) import_r20,  max(import_r40) import_r40,"+
        "         max(import_oog20) import_oog20, max(import_oog40) import_oog40,  max(import_ri20) import_ri20,  max(import_ri40) import_ri40,   max(import_imco20) import_imco20,"+
        " max(import_imco40) import_imco40, max(import_oogi20)import_oogi20, max(import_oogi40) import_oogi40,"+
       " max(export_mh40) export_mh40,  max(export_dh40) export_dh40,  max(export_rh40) export_rh40,  max(export_di20) export_di20, max(export_di40) export_di40,"+  
       " max(export_mi20) export_mi20,  max(export_mi40) export_mi40,  max(export_m20) export_m20,  max(export_m40) export_m40, max(export_m45) export_m45, "+
       " max(export_d20) export_d20,  max(export_d40) export_d40,  max(export_d45) export_d45,  max(export_r20) export_r20,  max(export_r40) export_r40,"+
       " max(export_oog20) export_oog20, max(export_oog40) export_oog40,  max(export_ri20) export_ri20,  max(export_ri40) export_ri40,   max(export_imco20) export_imco20,"+
       " max(export_imco40) export_imco40, max(export_oogi20)export_oogi20, max(export_oogi40) export_oogi40,max(service_tax)  service_tax"+
       ", max(qahmd_cost) qahmd_cost , max(qahmd_cost_tc) qahmd_cost_tc, coalesce(max(flexi20),0) flexi20, coalesce(max(flexi40),0) flexi40, "+
       "  coalesce(max(import_flexi20),0) import_flexi20,  coalesce(max(import_flexi40),0) import_flexi40, "+
 " coalesce(max(export_flexi20),0) export_flexi20, coalesce(max(export_flexi40),0) export_flexi40,  "+
  "  coalesce(max(lcflexi20),0) lcflexi20, " +
	 "  coalesce(max(lcflexi40),0) lcflexi40, " +
	  "		 coalesce(max(lflexi20),0) lflexi20, " +
		 "  coalesce(max(lflexi40),0) lflexi40, max(administrationandstampduty) as administrationAndStampDuty, max(administrationandstampdutytc) as administrationAndStampDutyTc " +
			  "	                from cal_thc_cost_optz(?,?,?)   group by port, voyage_id, port_sequence";*/
	// ('ICT','UQR','IQSK','IQSG','IQSP','IQSS')
	
	public final static String GET_THC_AT_UQR_COST = " select * from cal_thc_cost_optz_fn(?,?,?) ";
	
	public final static String GET_THC_AT_UQR_COST_TWF = "select port, voyage_id,coalesce(sum(cost),0) as cost,trim(port_sequence) port_sequence, sum(total_weight) total_weight,max(General_mertic) General_mertic, "
			+ "    max(mh40) mh40, " + "       max(dh40) dh40, max(rh40) rh40, max(di20) di20 , max(di40) di40, "
			+ "         max(mi20) mi20, max(mi40) mi40, max(m20) m20, max(m40) m40, max(m45) m45, max(d20) d20, max(d40) d40, max(d45) d45, "
			+ "          max(r20)  r20, max(r40) r40, max(oog20) oog20, " + "       max(oog40) oog40, max(ri20) ri20, max(ri40) ri40 ,  max(imco20) imco20, max(imco40) imco40, "
			
			+ "    max(lcmh40) lcmh40, " + "       max(lcdh40) lcdh40, max(lcrh40) lcrh40, max(lcdi20) lcdi20 , max(lcdi40) lcdi40, "
			+ "         max(lcmi20) lcmi20, max(lcmi40) lcmi40, max(lcm20) lcm20, max(lcm40) lcm40, max(lcm45) lcm45, max(lcd20) lcd20, max(lcd40) lcd40, max(lcd45) lcd45, "
			+ "          max(lcr20)  lcr20, max(lcr40) lcr40, max(lcoog20) lcoog20, " + "       max(lcoog40) lcoog40, max(lcri20) lcri20, max(lcri40) lcri40 ,  max(lcimco20) lcimco20, max(lcimco40) lcimco40, "
			
			+ "          sum(lmh40) lmh40, " + "       sum(ldh40) ldh40,  sum(lrh40) lrh40,  sum( ldi20) ldi20 ,  sum(ldi40) ldi40, "
			+ "         sum(lmi20) lmi20,  sum(lmi40) lmi40, sum( lm20) lm20,  sum(lm40) lm40,  sum(lm45) lm45, " + "         sum(ld20) ld20,  sum(ld40) ld40,  sum(ld45) ld45, "
			+ "          sum(lr20)  lr20,  sum(lr40) lr40, sum(loog20) loog20, "
			+ "        sum(loog40) loog40,  sum(lri20) lri20,  sum(lri40) lri40 ,  sum(limco20) limco20,  sum(limco40) limco40,max(STEVEDORE) STEVEDORE,sum(STEVEDOREcost) STEVEDOREcost,sum(noofcontainer) noofcontainer,coalesce(sum(loogi20),0) loogi20,coalesce(sum(loogi40),0) loogi40,coalesce(max(oogi20),0) oogi20,coalesce(max(oogi40),0) oogi40,coalesce(max(lcoogi20),0) lcoogi20,"
			+ "  coalesce(max(lcoogi40),0) lcoogi40,coalesce(max(exchangerate),1) exchangerate, "
			+"         max(import_mh40) import_mh40,  max(import_dh40) import_dh40,  max(import_rh40) import_rh40,  max(import_di20) import_di20, max(import_di40) import_di40, "+  
			" max(import_mi20) import_mi20,  max(import_mi40) import_mi40,  max(import_m20) import_m20,  max(import_m40) import_m40, max(import_m45) import_m45, "+
        " max(import_d20) import_d20,  max(import_d40) import_d40,  max(import_d45) import_d45,  max(import_r20) import_r20,  max(import_r40) import_r40,"+
        "         max(import_oog20) import_oog20, max(import_oog40) import_oog40,  max(import_ri20) import_ri20,  max(import_ri40) import_ri40,   max(import_imco20) import_imco20,"+
        " max(import_imco40) import_imco40, max(import_oogi20)import_oogi20, max(import_oogi40) import_oogi40,"+
       " max(export_mh40) export_mh40,  max(export_dh40) export_dh40,  max(export_rh40) export_rh40,  max(export_di20) export_di20, max(export_di40) export_di40,"+  
       " max(export_mi20) export_mi20,  max(export_mi40) export_mi40,  max(export_m20) export_m20,  max(export_m40) export_m40, max(export_m45) export_m45, "+
       " max(export_d20) export_d20,  max(export_d40) export_d40,  max(export_d45) export_d45,  max(export_r20) export_r20,  max(export_r40) export_r40,"+
       " max(export_oog20) export_oog20, max(export_oog40) export_oog40,  max(export_ri20) export_ri20,  max(export_ri40) export_ri40,   max(export_imco20) export_imco20,"+
       " max(export_imco40) export_imco40, max(export_oogi20)export_oogi20, max(export_oogi40) export_oogi40,max(service_tax)  service_tax"+
       ", max(qahmd_cost) qahmd_cost , max(qahmd_cost_tc) qahmd_cost_tc"+
			  "	                from cal_thc_cost_twf(?,?,?)   group by port, voyage_id, port_sequence";

/*public final static String GET_THC_AT_UQR_COST1 = "select port, voyage_id,coalesce(sum(cost),0) as cost,trim(port_sequence) port_sequence, sum(total_weight) total_weight,max(General_mertic) general_mertic, "
		+ "    max(mh40) mh40,         max(dh40) dh40, max(rh40) rh40, max(di20) di20 , max(di40) di40, "
		+ "         max(mi20) mi20, max(mi40) mi40, max(m20) m20, max(m40) m40, max(m45) m45, max(d20) d20, max(d40) d40, max(d45) d45, "
		+ "          max(r20)  r20, max(r40) r40, max(oog20) oog20,         max(oog40) oog40,  max(ri20) ri20, max(ri40) ri40 ,  max(imco20) imco20, max(imco40) imco40, "
		+ " "
		+ "    max(lcmh40) lcmh40,         max(lcdh40) lcdh40, max(lcrh40) lcrh40, max(lcdi20) lcdi20 , max(lcdi40) lcdi40, "
		+ "         max(lcmi20) lcmi20, max(lcmi40) lcmi40, max(lcm20) lcm20, max(lcm40) lcm40, max(lcm45) lcm45, max(lcd20) lcd20, max(lcd40) lcd40, max(lcd45) lcd45, "
		+ "          max(lcr20)  lcr20, max(lcr40) lcr40, max(lcoog20) lcoog20,         max(lcoog40) lcoog40, max(lcri20) lcri20, max(lcri40) lcri40 ,  max(lcimco20) lcimco20, max(lcimco40) lcimco40, "
		+ " "
		+ "          sum(lmh40) lmh40,         sum(ldh40) ldh40,  sum(lrh40) lrh40,  sum( ldi20) ldi20 ,  sum(ldi40) ldi40, "
		+ "         sum(lmi20) lmi20,  sum(lmi40) lmi40, sum( lm20) lm20,  sum(lm40) lm40,  sum(lm45) lm45,           sum(ld20) ld20,  sum(ld40) ld40,  sum(ld45) ld45, "
		+ "          sum(lr20)  lr20,  sum(lr40) lr40, sum(loog20) loog20, "
		+ "        sum(loog40) loog40, sum(loog40) loog40,sum(loog40) loog40,  sum(lri20) lri20,  sum(lri40) lri40 ,  sum(limco20) limco20,  sum(limco40) limco40,max(STEVEDORE) stevedore,sum(STEVEDOREcost) STEVEDOREcost,sum(noofcontainer) noofcontainer,coalesce(sum(loogi20),0) loogi20,coalesce(sum(loogi40),0) loogi40, "
		+ "		 coalesce(max(lflexi20),0) lflexi20, "
		+ "  coalesce(max(lflexi40),0) lflexi40, "
		+ "		coalesce(max(oogi20),0) oogi20,coalesce(max(oogi40),0) oogi40, "
		+ "		coalesce(max(flexi20),0) flexi20, coalesce(max(flexi40),0) flexi40, "
		+ "		coalesce(max(lcoogi20),0) lcoogi20, "
		+ "  coalesce(max(lcoogi40),0) lcoogi40, "
		+ "  coalesce(max(lcflexi20),0) lcflexi20, "
		+ "  coalesce(max(lcflexi40),0) lcflexi40, "
		+ "  coalesce(max(exchangerate),1) exchangerate, "
		+ "         max(import_mh40) import_mh40,  max(import_dh40) import_dh40,  max(import_rh40) import_rh40,  max(import_di20) import_di20, max(import_di40) import_di40, "
		+ " max(import_mi20) import_mi20,  max(import_mi40) import_mi40,  max(import_m20) import_m20,  max(import_m40) import_m40, max(import_m45) import_m45, "
		+ " max(import_d20) import_d20,  max(import_d40) import_d40,  max(import_d45) import_d45,  max(import_r20) import_r20,  max(import_r40) import_r40, "
		+ "         max(import_oog20) import_oog20, max(import_oog40) import_oog40, "
		+ " max(import_ri20) import_ri20,  max(import_ri40) import_ri40,   max(import_imco20) import_imco20, "
		+ " max(import_imco40) import_imco40, max(import_oogi20)import_oogi20, max(import_oogi40) import_oogi40, "
		+ "  max(import_flexi20) import_flexi20,  max(import_flexi40) import_flexi40, "
		+ " max(export_mh40) export_mh40,  max(export_dh40) export_dh40,  max(export_rh40) export_rh40,  max(export_di20) export_di20, max(export_di40) export_di40, "
		+ " max(export_mi20) export_mi20,  max(export_mi40) export_mi40,  max(export_m20) export_m20,  max(export_m40) export_m40, max(export_m45) export_m45, "
		+ " max(export_d20) export_d20,  max(export_d40) export_d40,  max(export_d45) export_d45,  max(export_r20) export_r20,  max(export_r40) export_r40, "
		+ " max(export_oog20) export_oog20, max(export_oog40) export_oog40, "
		+ "  "
		+ "max(export_ri20) export_ri20,  max(export_ri40) export_ri40,   max(export_imco20) export_imco20, "
		+ " max(export_imco40) export_imco40, max(export_oogi20)export_oogi20, max(export_oogi40) export_oogi40, "
		+ "max(export_flexi20) export_flexi20, max(export_flexi40) export_flexi40, "
		+ " max(service_tax)  service_tax "
		+ ", max(qahmd_cost) qahmd_cost , max(qahmd_cost_tc) qahmd_cost_tc, max(administrationandstampduty) as administrationAndStampDuty, max(administrationandstampdutytc) as administrationAndStampDutyTc "
		+ "	                from cal_thc_cost_optz(?,?,?)   group by port, voyage_id, port_sequence";*/
	
	public final static String GET_THC_AT_UQR_COST1 = " select * from cal_thc_cost_optz_fn(?,?,?) ";
	
	public final static String GET_THC_AT_UQR_COST_PSA = "select 'regular' as load_type ,port, voyage_id,coalesce(sum(cost),0) as cost,trim(port_sequence) port_sequence, sum(total_weight) total_weight,max(General_mertic) General_mertic, "
			+ "    max(mh40) mh40, " + "       max(dh40) dh40, max(rh40) rh40, max(di20) di20 , max(di40) di40, "
			+ "         max(mi20) mi20, max(mi40) mi40, max(m20) m20, max(m40) m40, max(m45) m45, max(d20) d20, max(d40) d40, max(d45) d45, "
			+ "          max(r20)  r20, max(r40) r40, max(oog20) oog20, " + "       max(oog40) oog40, max(ri20) ri20, max(ri40) ri40 ,  max(imco20) imco20, max(imco40) imco40, "
			
			+ "    max(lcmh40) lcmh40, " + "       max(lcdh40) lcdh40, max(lcrh40) lcrh40, max(lcdi20) lcdi20 , max(lcdi40) lcdi40, "
			+ "         max(lcmi20) lcmi20, max(lcmi40) lcmi40, max(lcm20) lcm20, max(lcm40) lcm40, max(lcm45) lcm45, max(lcd20) lcd20, max(lcd40) lcd40, max(lcd45) lcd45, "
			+ "          max(lcr20)  lcr20, max(lcr40) lcr40, max(lcoog20) lcoog20, " + "       max(lcoog40) lcoog40, max(lcri20) lcri20, max(lcri40) lcri40 ,  max(lcimco20) lcimco20, max(lcimco40) lcimco40, "
			
			+ "          sum(lmh40) lmh40, " + "       sum(ldh40) ldh40,  sum(lrh40) lrh40,  sum( ldi20) ldi20 ,  sum(ldi40) ldi40, "
			+ "         sum(lmi20) lmi20,  sum(lmi40) lmi40, sum( lm20) lm20,  sum(lm40) lm40,  sum(lm45) lm45, " + "         sum(ld20) ld20,  sum(ld40) ld40,  sum(ld45) ld45, "
			+ "          sum(lr20)  lr20,  sum(lr40) lr40, sum(loog20) loog20, "
			+ "        sum(loog40) loog40,  sum(lri20) lri20,  sum(lri40) lri40 ,  sum(limco20) limco20,  sum(limco40) limco40,max(STEVEDORE) STEVEDORE,sum(STEVEDOREcost) STEVEDOREcost,sum(noofcontainer) noofcontainer,coalesce(sum(loogi20),0) loogi20,coalesce(sum(loogi40),0) loogi40,coalesce(max(oogi20),0) oogi20,coalesce(max(oogi40),0) oogi40,coalesce(max(lcoogi20),0) lcoogi20,"
			+ "  coalesce(max(lcoogi40),0) lcoogi40,coalesce(max(exchangerate),1) exchangerate, "
			+"         max(import_mh40) import_mh40,  max(import_dh40) import_dh40,  max(import_rh40) import_rh40,  max(import_di20) import_di20, max(import_di40) import_di40, "+  
			" max(import_mi20) import_mi20,  max(import_mi40) import_mi40,  max(import_m20) import_m20,  max(import_m40) import_m40, max(import_m45) import_m45, "+
        " max(import_d20) import_d20,  max(import_d40) import_d40,  max(import_d45) import_d45,  max(import_r20) import_r20,  max(import_r40) import_r40,"+
        "         max(import_oog20) import_oog20, max(import_oog40) import_oog40,  max(import_ri20) import_ri20,  max(import_ri40) import_ri40,   max(import_imco20) import_imco20,"+
        " max(import_imco40) import_imco40, max(import_oogi20)import_oogi20, max(import_oogi40) import_oogi40,"+
       " max(export_mh40) export_mh40,  max(export_dh40) export_dh40,  max(export_rh40) export_rh40,  max(export_di20) export_di20, max(export_di40) export_di40,"+  
       " max(export_mi20) export_mi20,  max(export_mi40) export_mi40,  max(export_m20) export_m20,  max(export_m40) export_m40, max(export_m45) export_m45, "+
       " max(export_d20) export_d20,  max(export_d40) export_d40,  max(export_d45) export_d45,  max(export_r20) export_r20,  max(export_r40) export_r40,"+
       " max(export_oog20) export_oog20, max(export_oog40) export_oog40,  max(export_ri20) export_ri20,  max(export_ri40) export_ri40,   max(export_imco20) export_imco20,"+
       " max(export_imco40) export_imco40, max(export_oogi20)export_oogi20, max(export_oogi40) export_oogi40 ,0 as  service_tax"+
       ",0 as qahmd_cost ,0 as qahmd_cost_tc"+
       " from cal_thc_cost_psa_new(?,?,?)   group by port, voyage_id, port_sequence order by load_type";
	
	public final static String GET_THC_AT_UQR_COST_PSA_PHC = "select load_type,port, voyage_id,coalesce(sum(cost),0) as cost,trim(port_sequence) port_sequence, sum(total_weight) total_weight,max(General_mertic) General_mertic, "
			+ "    max(mh40) mh40, " + "       max(dh40) dh40, max(rh40) rh40, max(di20) di20 , max(di40) di40, "
			+ "         max(mi20) mi20, max(mi40) mi40, max(m20) m20, max(m40) m40, max(m45) m45, max(d20) d20, max(d40) d40, max(d45) d45, "
			+ "          max(r20)  r20, max(r40) r40, max(oog20) oog20, " + "       max(oog40) oog40, max(ri20) ri20, max(ri40) ri40 ,  max(imco20) imco20, max(imco40) imco40, "
			
			+ "    max(lcmh40) lcmh40, " + "       max(lcdh40) lcdh40, max(lcrh40) lcrh40, max(lcdi20) lcdi20 , max(lcdi40) lcdi40, "
			+ "         max(lcmi20) lcmi20, max(lcmi40) lcmi40, max(lcm20) lcm20, max(lcm40) lcm40, max(lcm45) lcm45, max(lcd20) lcd20, max(lcd40) lcd40, max(lcd45) lcd45, "
			+ "          max(lcr20)  lcr20, max(lcr40) lcr40, max(lcoog20) lcoog20, " + "       max(lcoog40) lcoog40, max(lcri20) lcri20, max(lcri40) lcri40 ,  max(lcimco20) lcimco20, max(lcimco40) lcimco40, "
			
			+ "          sum(lmh40) lmh40, " + "       sum(ldh40) ldh40,  sum(lrh40) lrh40,  sum( ldi20) ldi20 ,  sum(ldi40) ldi40, "
			+ "         sum(lmi20) lmi20,  sum(lmi40) lmi40, sum( lm20) lm20,  sum(lm40) lm40,  sum(lm45) lm45, " + "         sum(ld20) ld20,  sum(ld40) ld40,  sum(ld45) ld45, "
			+ "          sum(lr20)  lr20,  sum(lr40) lr40, sum(loog20) loog20, "
			+ "        sum(loog40) loog40,  sum(lri20) lri20,  sum(lri40) lri40 ,  sum(limco20) limco20,  sum(limco40) limco40,max(STEVEDORE) STEVEDORE,sum(STEVEDOREcost) STEVEDOREcost,sum(noofcontainer) noofcontainer,coalesce(sum(loogi20),0) loogi20,coalesce(sum(loogi40),0) loogi40,coalesce(max(oogi20),0) oogi20,coalesce(max(oogi40),0) oogi40,coalesce(max(lcoogi20),0) lcoogi20,"
			+ "  coalesce(max(lcoogi40),0) lcoogi40,coalesce(max(exchangerate),1) exchangerate, "
			+"         max(import_mh40) import_mh40,  max(import_dh40) import_dh40,  max(import_rh40) import_rh40,  max(import_di20) import_di20, max(import_di40) import_di40, "+  
			" max(import_mi20) import_mi20,  max(import_mi40) import_mi40,  max(import_m20) import_m20,  max(import_m40) import_m40, max(import_m45) import_m45, "+
        " max(import_d20) import_d20,  max(import_d40) import_d40,  max(import_d45) import_d45,  max(import_r20) import_r20,  max(import_r40) import_r40,"+
        "         max(import_oog20) import_oog20, max(import_oog40) import_oog40,  max(import_ri20) import_ri20,  max(import_ri40) import_ri40,   max(import_imco20) import_imco20,"+
        " max(import_imco40) import_imco40, max(import_oogi20)import_oogi20, max(import_oogi40) import_oogi40,"+
       " max(export_mh40) export_mh40,  max(export_dh40) export_dh40,  max(export_rh40) export_rh40,  max(export_di20) export_di20, max(export_di40) export_di40,"+  
       " max(export_mi20) export_mi20,  max(export_mi40) export_mi40,  max(export_m20) export_m20,  max(export_m40) export_m40, max(export_m45) export_m45, "+
       " max(export_d20) export_d20,  max(export_d40) export_d40,  max(export_d45) export_d45,  max(export_r20) export_r20,  max(export_r40) export_r40,"+
       " max(export_oog20) export_oog20, max(export_oog40) export_oog40,  max(export_ri20) export_ri20,  max(export_ri40) export_ri40,   max(export_imco20) export_imco20,"+
       " max(export_imco40) export_imco40, max(export_oogi20)export_oogi20, max(export_oogi40) export_oogi40, 0 as  service_tax"+
       ",0 as qahmd_cost ,0 as qahmd_cost_tc"+
       " from cal_thc_cost_psa_PHC_new(?,?,?)   group by port, voyage_id, port_sequence,load_type order by load_type";
	
	public final static String GET_THC_AT_UQR_COST_PSA_PHC1 = "select load_type,port, voyage_id,coalesce(sum(cost),0) as cost,trim(port_sequence) port_sequence, sum(total_weight) total_weight,max(General_mertic) general_mertic, "
			+ "    max(mh40) mh40, " + "       max(dh40) dh40, max(rh40) rh40, max(di20) di20 , max(di40) di40, "
			+ "         max(mi20) mi20, max(mi40) mi40, max(m20) m20, max(m40) m40, max(m45) m45, max(d20) d20, max(d40) d40, max(d45) d45, "
			+ "          max(r20)  r20, max(r40) r40, max(oog20) oog20, " + "       max(oog40) oog40, max(ri20) ri20, max(ri40) ri40 ,  max(imco20) imco20, max(imco40) imco40, "
			
			+ "    max(lcmh40) lcmh40, " + "       max(lcdh40) lcdh40, max(lcrh40) lcrh40, max(lcdi20) lcdi20 , max(lcdi40) lcdi40, "
			+ "         max(lcmi20) lcmi20, max(lcmi40) lcmi40, max(lcm20) lcm20, max(lcm40) lcm40, max(lcm45) lcm45, max(lcd20) lcd20, max(lcd40) lcd40, max(lcd45) lcd45, "
			+ "          max(lcr20)  lcr20, max(lcr40) lcr40, max(lcoog20) lcoog20, " + "       max(lcoog40) lcoog40, max(lcri20) lcri20, max(lcri40) lcri40 ,  max(lcimco20) lcimco20, max(lcimco40) lcimco40, "
			
			+ "          sum(lmh40) lmh40, " + "       sum(ldh40) ldh40,  sum(lrh40) lrh40,  sum( ldi20) ldi20 ,  sum(ldi40) ldi40, "
			+ "         sum(lmi20) lmi20,  sum(lmi40) lmi40, sum( lm20) lm20,  sum(lm40) lm40,  sum(lm45) lm45, " + "         sum(ld20) ld20,  sum(ld40) ld40,  sum(ld45) ld45, "
			+ "          sum(lr20)  lr20,  sum(lr40) lr40, sum(loog20) loog20, "
			+ "        sum(loog40) loog40,  sum(lri20) lri20,  sum(lri40) lri40 ,  sum(limco20) limco20,  sum(limco40) limco40,max(STEVEDORE) stevedore,sum(STEVEDOREcost) STEVEDOREcost,sum(noofcontainer) noofcontainer,coalesce(sum(loogi20),0) loogi20,coalesce(sum(loogi40),0) loogi40,coalesce(max(oogi20),0) oogi20,coalesce(max(oogi40),0) oogi40,coalesce(max(lcoogi20),0) lcoogi20,"
			+ "  coalesce(max(lcoogi40),0) lcoogi40,coalesce(max(exchangerate),1) exchangerate, "
			+"         max(import_mh40) import_mh40,  max(import_dh40) import_dh40,  max(import_rh40) import_rh40,  max(import_di20) import_di20, max(import_di40) import_di40, "+  
			" max(import_mi20) import_mi20,  max(import_mi40) import_mi40,  max(import_m20) import_m20,  max(import_m40) import_m40, max(import_m45) import_m45, "+
        " max(import_d20) import_d20,  max(import_d40) import_d40,  max(import_d45) import_d45,  max(import_r20) import_r20,  max(import_r40) import_r40,"+
        "         max(import_oog20) import_oog20, max(import_oog40) import_oog40,  max(import_ri20) import_ri20,  max(import_ri40) import_ri40,   max(import_imco20) import_imco20,"+
        " max(import_imco40) import_imco40, max(import_oogi20)import_oogi20, max(import_oogi40) import_oogi40,"+
       " max(export_mh40) export_mh40,  max(export_dh40) export_dh40,  max(export_rh40) export_rh40,  max(export_di20) export_di20, max(export_di40) export_di40,"+  
       " max(export_mi20) export_mi20,  max(export_mi40) export_mi40,  max(export_m20) export_m20,  max(export_m40) export_m40, max(export_m45) export_m45, "+
       " max(export_d20) export_d20,  max(export_d40) export_d40,  max(export_d45) export_d45,  max(export_r20) export_r20,  max(export_r40) export_r40,"+
       " max(export_oog20) export_oog20, max(export_oog40) export_oog40,  max(export_ri20) export_ri20,  max(export_ri40) export_ri40,   max(export_imco20) export_imco20,"+
       " max(export_imco40) export_imco40, max(export_oogi20)export_oogi20, max(export_oogi40) export_oogi40, 0 as  service_tax"+
       ",0 as qahmd_cost ,0 as qahmd_cost_tc"+
       " from cal_thc_cost_psa_PHC_new(?,?,?)   group by port, voyage_id, port_sequence,load_type order by load_type";
	
	
	public final static String GET_THC_PORT_COST = " select * from fn_cal_thc_cost(?,?,?) where voyage_id =? and pol = ? and port_sequence = ? ";
	
	public final static String GET_THC_PORT_COST_TWF = " select * from fn_cal_thc_cost_twf(?,?,?) where voyage_id =? and pol = ? and port_sequence = ? ";
	
	public static final String GET_FLS_PORT_PAIR="select distinct * from (select distinct port_sequence||'-'||pol as pol_with_seq,pod_seq||'-'||pod as pod_with_seq,pol,pod,port_sequence,pod_seq from loading_summary where voyage_id=?"
			+ " and loading_id not in (select loading_id from loading_summary where flag::int<=1 and pod  in (select port_code from port_master where country_id='C0017') and pol  in (select port_code from port_master where country_id='C0017') and fpod  in (select port_code from port_master where country_id='C0017') and voyage_id in (select voyage_id from voyage where sector_id ='IWCS') ))ls order by port_sequence,pod_seq";
 
	public static final String SEARCH_LIST = "select hdr.journal_no as jvNo,hdr.journal_date as jvDate,hdr.journal_narration as narration,dtl.journal_voyage as voyageNo,dtl.journal_vessel as vesselId    ,dtl.port as port ,dtl.journal_credit as debit,dtl.journal_creditusd as credit from journalvoucher_hdr hdr  join journalvoucher_dtl  dtl on  dtl.journal_no=hdr.journal_no   where hdr.journal_no like '%MJVTS%' and dtl.port  !='AEJE1'  and dtl.journal_account_head='20050017' ";

	public static final String LIST = "with a as (select from_dt, to_dt, pol , m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40 from TS_PORT_COST where rate_type = 'Discharge' and pol not like 'JEA%'), "
			+ "			 c as( select journal_date,dtl.journal_account_head, hdr.journal_no,case when hdr.journal_narration like '%System T/S THC cost posting for%' then "
			+ "			  substring(hdr.journal_narration,35,10) end as invoiceNo ,dtl.port as port ,dtl.journal_voyage,dtl.journal_vessel,dtl. "
			+ "			journal_credit , "
			+ "			dtl.journal_creditusd , "
			+ "			  hdr.journal_narration as narration,con.qty,con.rate,con.lumpsum_rate,con.pol,con.pod from journalvoucher_hdr hdr "
			+ "			  left join journalvoucher_dtl  dtl on dtl.journal_no=hdr.journal_no "
			+ "			  inner join invoice_con_dtl con on con.invoice_no= substring(hdr.journal_narration,35,10) where hdr.journal_no like '%MJVTS%' and dtl.port !='AEJE1' "
			+ "			and dtl.journal_account_head='20050017'  and journal_vessel= ? and  journal_voyage =?"
			+ "			),b as ( "
			+ "			select invoice_no, pol ,QTY,RATE,lumpsum_rate ,container_type  from invoice_con_dtl con "
			+ "			 inner join container_type type on type.container_type_id= con.container_id  where invoice_no in (select invoice_no from c)) "
			+ "			, d as ( "
			+ "			select distinct b.invoice_no, c.port,c.journal_no,c.journal_voyage,c.journal_vessel,c.journal_account_head,c.journal_creditusd,c.journal_credit, "
			+ "			 "
			+ "			case when container_type='M20' then b.qty else 0 end as M20_qty, "
			+ "			case when container_type='M20' then m20 else 0 end as M20_rate, "
			+ "			case when container_type='M20' then b.qty*m20 else 0 end as M20, "
			+ " "
			+ " "
			+ "			case when container_type='M40' then b.qty else 0 end as M40_qty, "
			+ "			case when container_type='M40' then m40 else 0 end as M40_rate, "
			+ "			case when container_type='M40' then b.qty*m40 else 0 end as M40, "
			+ " "
			+ " "
			+ "			case when container_type='M45' then b.qty else 0 end as M45_qty, "
			+ "			case when container_type='M45' then m45 else 0 end as M45_rate, "
			+ "			case when container_type='M45' then b.qty*m45 else 0 end as M45, "
			+ " "
			+ "			case when container_type='D20' then b.qty else 0 end as D20_qty, "
			+ "			case when container_type='D20' then d20 else 0 end as D20_rate, "
			+ "			case when container_type='D20' then b.qty*d20 else 0 end as D20, "
			+ " "
			+ " "
			+ "			case when container_type='D40' then b.qty else 0 end as D40_qty, "
			+ "			case when container_type='D40' then d40 else 0 end as D40_rate, "
			+ "			case when container_type='D40' then b.qty*d40 else 0 end as D40, "
			+ " "
			+ " "
			+ "			case when container_type='D45' then b.qty else 0 end as D45_qty, "
			+ "			case when container_type='D45' then d45 else 0 end as D45_rate, "
			+ "			case when container_type='D45' then b.qty*d45 else 0 end as D45, "
			+ " "
			+ " "
			+ "			case when container_type='R20' then b.qty else 0 end as R20_qty, "
			+ "			case when container_type='R20' then r20 else 0 end as R20_rate, "
			+ "			case when container_type='R20' then b.qty*r20 else 0 end as R20, "
			+ " "
			+ "			 "
			+ "			case when container_type='R40' then b.qty else 0 end as R40_qty, "
			+ "			case when container_type='R40' then r40 else 0 end as R40_rate, "
			+ "			case when container_type='R40' then b.qty*r40 else 0 end as R40 "
			+ "			 "
			+ "			 "
			+ "			from b  join c on c.invoiceno=b.invoice_no join a on c.port=a.pol where c.journal_date between a.from_dt and a.to_dt) "
			+ "			select invoice_no,  port,  journal_no, journal_voyage,journal_creditusd,journal_credit, journal_vessel, journal_account_head, "
			+ "			 sum(M20_qty) as M20qty, sum(M20_rate) as M20rate, sum(M20) as M20, "
			+ "			 sum(M40_qty) as M40qty, sum(M40_rate) as M40rate,  sum(M40) as M40, "
			+ "			  sum(M45_qty) as M45qty,sum(M45_rate)  as M45rate ,sum(M45) as M45, "
			+ "			 sum(D20_qty) as D20qty,sum(D20_rate)  as D20rate ,sum(D20) as D20, "
			+ "			    sum(D40_qty) as D40qty,sum(D40_rate)  as D40rate,sum(D40) as D40, "
			+ "			  sum(D45_qty) as D45qty,sum(D45_rate)  as D45rate,   sum(D45) as D45, "
			+ "			 sum(R20_qty) as R20qty,sum(R20_rate)  as R20rate,    sum(R20) as R20, "
			+ "			  sum(R40_qty) as R40qty,sum(R40_rate)  as R40rate,   sum(R40) as R40 "
			+ " "
			+ "			     from d group by invoice_no,  port,  journal_no, journal_voyage, journal_vessel, journal_account_head,M20_qty, M20_rate,journal_creditusd,journal_credit";
	
	/*public static final String LIST_CONTAINER ="WITH a "
			+ "AS (SELECT from_dt,"
			+ "to_dt,"
			+ "pol, "
			+ "m20, "
			+ "m40, "
			+ "m45, "
			+ "d20, "
			+ "d40, "
			+ "d45, "
			+ "r20, "
			+ "r40, "
			+ "oog20,"
			+ "oog40, "
			+ "imco_20,"
			+ "imco_40,"
			+ "flexi_20,"
			+ "flexi_40 "
			+ "FROM   ts_port_cost"
			+ " WHERE  rate_type = 'Discharge'"
			+ "AND pol NOT LIKE 'JEA%') ,  "
			+ "c 	    "
			+ " AS (SELECT journal_date,"
			+ "dtl.journal_account_head,"
			+ " hdr.journal_no, "
			+ "CASE "
			+ "WHEN hdr.journal_narration LIKE "
			+ "'%System T/S THC cost posting for%'"
			+ "THEN "
			+ "Substring(hdr.journal_narration, 35, 10) "
			+ " END AS invoiceNo, "
			+ "dtl.port AS port, "
			+ "dtl.journal_voyage, "
			+ " dtl.journal_vessel,"
			+ "dtl. journal_credit, "
			+ "dtl.journal_creditusd,"
			+ "hdr.journal_narration AS narration, "
			+ " con.qty, "
			+ " con.rate, "
			+ "con.lumpsum_rate, "
			+ "con.pol, "
			+ "con.pod "
			+ "FROM   journalvoucher_hdr hdr "
			+ "LEFT JOIN journalvoucher_dtl dtl "
			+ "ON dtl.journal_no = hdr.journal_no "
			+ "INNER JOIN invoice_con_dtl con "
			+ "ON con.invoice_no ="
			+ "Substring(hdr.journal_narration, 35, 10)"
			+ " WHERE  hdr.journal_no LIKE '%MJVTS%' "
			+ " AND dtl.port != 'AEJE1' "
			+ " AND dtl.journal_account_head = '20050017'" 
	        + "AND journal_vessel = ? "
	        + "AND journal_voyage = ?) , "
	        + "b  "
	        + "AS ( "
	        + "SELECT invoice_no,"
	        + "con.pol, con.pod, "
	        + "qty, "
	        + "rate,"
	        + "smd.container_no, "
	        + "lumpsum_rate, "
	        + " type.container_type "
	        + "FROM   invoice_con_dtl con "
	        + "INNER JOIN container_type type "
	        + "ON type.container_type_id = con.container_id "
	        + "INNER JOIN slot_msg_dtl smd on  smd.status = con.invoice_no and smd.container_type=type.container_type "
	        + " WHERE  invoice_no IN (SELECT invoice_no "
	        + " FROM   c)"
	        + ") "
	        + "SELECT DISTINCT b.invoice_no, "
	        	+ " c.port, "
	        	+ " c.journal_no,"
	        	+ "c.journal_voyage voyageNo,"
	        	+ " c.journal_vessel vesselId, "
	        	+ "c.journal_account_head,"
	        	+ "c.journal_creditusd, "
	        	+ " c.journal_credit,"
	        	+ "container_no containerNo, "
	        	+ "container_type containerType, "
	        	+ "c.journal_creditusd as rate, "
	        	+ "case when bl.pol = c.port then 'Load' when b.pod = c.port  then 'Discharge' else 'Discharge' end as loadDischarge "
	        + "FROM   b "
	        + "JOIN c "
	        + "ON c.invoiceno = b.invoice_no "
	        + "JOIN a "
	        + " ON c.port = a.pol join singleinvoice_bl_dtl dtl on dtl.invoice_no = b.invoice_no inner join bill_of_lading_hdr bl on dtl.bl_no = bl.bl_no "
	        + "WHERE  c.journal_date BETWEEN a.from_dt AND a.to_dt order by  invoice_no";*/
	public static final String LIST_CONTAINER="with jv as (select * from jv_ts_port_cost_bk where account_head = '20050017' and voyage_id =?\n" + 
			"union\n" + 
			"select * from jv_ts_port_cost_Bk where account_head = '20050017' and (voyage_id,port, portseq) in ( select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id= ? ) and is_next_voyage='Y')),\n"  
			+ "			gst as ( select service_tax.port, "
			+ "			CASE "
			+ "			WHEN COALESCE(service_tax.tax, 0::numeric) > 0::numeric THEN COALESCE(service_tax.tax, 0::numeric) / 100::numeric "
			+ "			ELSE 0::numeric "
			+ "			END AS tax, service_tax.valid_from, COALESCE(service_tax.valid_till, now()::date) AS valid_tilll FROM service_tax "
			+ "			WHERE (service_tax.port::text IN ( SELECT port_master.port_code FROM port_master WHERE port_master.country_id::text = 'C0017'::text))) "
			+ "			,slot1 as ( "
			+ "			select ls.shipment,ls.pol, ls.pod, ls.fpod ,sdtl.container_type,sdtl.container_no, ls.loading_id,ls.stack_type from slot_msg_hdr shdr inner join slot_msg_dtl sdtl on shdr.slot_msg_id=sdtl.slot_msg_id "
			+ "inner join loading_summary ls on ls.mlo = sdtl.mlo_code and ls.pol = sdtl.pol and ls.pod = sdtl.pod and ls.fpod = sdtl.fpod and shdr.voyage_no = ls.voyage_id where ls.loading_id in (select loading_no from jv) and flag <= '1' "
			+ "			  "
			+ "			), slot2 as ( "
			+ "				select ls.shipment,ls.pol, ls.pod, ls.fpod ,sdtl.container_type,sdtl.container_no, "
			+ "				(select loading_id from loading_summary where book_dtl_id in(select book_dtl_id from booking_request_detail where transhipment_dtl_id in "
			+ "				(select transhipment_dtl_id from transhipment_request_detail where booking_req_dtl_id in(select book_dtl_id from loading_summary where loading_id in "
			+ "				(ls.loading_id)))) and loading_id in (select loading_no from jv)) "
			+ "				,ls.stack_type from slot_msg_hdr shdr inner join slot_msg_dtl sdtl on shdr.slot_msg_id=sdtl.slot_msg_id "
			+ "				inner join (select * from loading_summary where book_dtl_id in(select booking_req_dtl_id from transhipment_request_detail where transhipment_dtl_id in "
			+ "				(select transhipment_dtl_id from booking_request_detail where book_dtl_id in(select book_dtl_id from loading_summary where loading_id in "
			+ "				(select loading_no from jv) and flag > '1')))) ls on ls.mlo = sdtl.mlo_code and ls.pol = sdtl.pol and ls.pod = sdtl.pod and ls.fpod = sdtl.fpod and shdr.voyage_no = ls.voyage_id) "
			+ " "
			+ "			, slot as ( "
			+ "			select * from slot1 "
			+ "			union "
			+ "				select slot2.shipment, lo.pol, lo.pod, lo.fpod ,slot2.container_type ,slot2.container_no, lo.loading_id, lo.stack_type from slot2 "
			+ "				inner join loading_summary lo on  slot2.loading_id = lo.loading_id "
			+ "			  where container_no not in (select container_no from slot1) "
			+ "			  "
			+ "			) "
			+ "			,t1 as ( "
			+ "			select distinct jv.portseq,concat(jv.portseq,'-',jv.port) as port,jv.port as ports, jv.vessel_id vesselId,jv.voyage_id, "
			+ "			case when lo.shipment = '' or lo.shipment = null then 'FIFO' else lo.shipment end as shipment, "
			+ "			case when upper(trim(container_type)) = 'D20' then cost.d20_aed when upper(trim(container_type)) = 'D40' then cost.d40_aed when upper(trim(container_type)) = 'D45' then cost.d45_aed "
			+ "			when upper(trim(container_type)) = 'OOG20' then cost.OOG20_aed when upper(trim(container_type)) = 'OOG40' then cost.OOG40_aed when upper(trim(container_type)) = 'M20' then cost.m20_aed "
			+ "			  when upper(trim(container_type)) = 'M40' then cost.m40_aed when upper(trim(container_type)) = 'M45' then cost.m45_aed when upper(trim(container_type)) = 'DI20' then cost.di20_aed "
			+ "			  when upper(trim(container_type)) = 'DI40' then cost.di40_aed when upper(trim(container_type)) = 'R20' then cost.r20_aed when upper(trim(container_type)) = 'R40' then cost.r40_aed "
			+ "			  when upper(trim(container_type)) = 'FLEXI_20' then cost.flexi_20_aed when upper(trim(container_type)) = 'FLEXI_40' then cost.flexi_40_aed else 0 end / exgrate as rates, slot.container_no as containerNo, slot.container_type as containerType, lo.pol, lo.pod, lo.fpod, case when lo.pol = jv.port then 'Load' else 'Discharge' end as loadDischarge , ex_voyage as exVoyage, COALESCE(gst.tax, 0::numeric) as gst_tax "
			+ "			,vessel_id as vesselId1 "
			+ "			from jv inner join slot on loading_id = loading_no inner join trans_revenue_cost_jv_non_invoice lo on lo.loading_id = jv.loading_no and lo.port = jv.port left join gst on gst.port::text = jv.port::text AND now()::date >= gst.valid_from AND now()::date <= gst.valid_tilll "
			+ "			inner join ts_port_cost cost on cost.pol = jv.port where rate_type = 'Load' and lo.sailing_dt between from_dt and to_dt "
			+ "and CASE WHEN jv.port like 'JEA%' and 'MARSALINER'::text = ANY (regexp_split_to_array(slot.stack_type::text, ','::text)) THEN cost.stack::text = 'MARSALINER'::text "
			+ "ELSE cost.stack::text = ''::text OR cost.stack IS NULL END) "
			+ "			,t2 as ( "
			+ "			select *, CASE WHEN (pol::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0)*0.9 WHEN (fpod::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN "
			+ "coalesce(rates,0) * 0.9 else coalesce(rates,0) END as estBcAmountTotal from t1) "
			+ "			,t3 as ( "
			+ "			select *,case when shipment <> 'FIFO' then estbcamounttotal else estbcamounttotal end as rate from t2) "
			+ "			select voyage_id voyageNo,port,exvoyage exVoayge, containertype containerType, loaddischarge loadDischarge ,shipment, containerNo , round(rate,3) rate, round(rate*gst_tax,3) as gst ,round(rate,3) + round(rate*gst_tax,3) amount,vesselId1 as vesselId from t3 group by voyage_id,port,portseq,exvoyage,containertype,containerNo, loaddischarge,rate,shipment,gst_tax,vesselId1 order by portseq, containertype,containerNo, loaddischarge,shipment";
			
	public static final String LIST_CONTAINER_NEW= "with jv as (select * from jv_ts_port_cost_bk where account_head = '20050017' and voyage_id=? union select * from jv_ts_port_cost_Bk where account_head = '20050017' and (voyage_id,port, portseq) in ( select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id= ?) and is_next_voyage='Y')), "
			+ " "
			+ "ct1 as (SELECT loading_id, (each(hstore(t))).* FROM (select loading_id,m20,m40,d20 - di20 as d20,d40 - di40 as d40,d45,oog20,oog40,m45,di20,di40,r20,r40,flexi_20,flexi_40 from loading_summary) t where loading_id in (select loading_no from jv) ) "
			+ ",ct2 as (select loading_id,key, value ::numeric  from ct1 where key in ('m20','m40','d20','d40','d45','oog20','oog40','m45','di20','di40','r20','r40','flexi_20','flexi_40')) "
			+ ",ct as (select loading_id,  key ,value  from ct2 where value ::numeric > 0) "
			+ " "
			+ "			,gst as ( select service_tax.port, CASE WHEN COALESCE(service_tax.tax, 0::numeric) > 0::numeric THEN COALESCE(service_tax.tax, 0::numeric) / 100::numeric ELSE 0::numeric END AS tax, service_tax.valid_from, COALESCE(service_tax.valid_till, now()::date) AS valid_tilll FROM service_tax WHERE (service_tax.port::text IN ( SELECT port_master.port_code FROM port_master WHERE port_master.country_id::text = 'C0017'::text))) "
			+ "			,slot as ( "
			+ "select ct.key as containerType, ct.value, ls.shipment,ls.pol, ls.pod, ls.fpod ,ls.loading_id,ls.stack_type,ls.d20,ls.d40,ls.d45,ls.oog20,ls.oog40,ls.m20,ls.m40,ls.m45,ls.di20,ls.di40,ls.r20,ls.r40,ls.flexi_20,ls.flexi_40 from loading_summary ls ,ct where  ls.loading_id = ct.loading_id and ls.loading_id in (select loading_no from jv)) "
			+ "			,t1 as ( "
			+ "			select jv.portseq,concat(jv.portseq,'-',jv.port) as port,jv.port as ports, jv.vessel_id vesselId,jv.voyage_id, case when lo.shipment = '' or lo.shipment = null then 'FIFO' else lo.shipment end as shipment,slot.containerType,slot.value as contCount, "
			+ " "
			+ "case when containerType = 'd20' then cost.d20_aed when containerType = 'd40' then cost.d40_aed when containerType = 'd45' then cost.d45_aed when containerType = 'oog20' then cost.OOG20_aed when containerType = 'oog40' then cost.OOG40_aed when containerType = 'm20' then cost.m20_aed when containerType = 'm40' then cost.m40_aed when containerType = 'm45' then cost.m45_aed when containerType = 'di20' then cost.di20_aed when containerType = 'di40' then cost.di40_aed when containerType = 'r20' then cost.r20_aed when containerType = 'r40' then cost.r40_aed when containerType = 'flexi_20' then cost.flexi_20_aed when containerType = 'flexi_40' then cost.flexi_40_aed else 0 end / exgrate as rates, "
			+ " "
			+ " lo.pol, lo.pod, lo.fpod, case when lo.pol = jv.port then 'Load' else 'Discharge' end as loadDischarge , ex_voyage as exVoyage, COALESCE(gst.tax, 0::numeric) as gst_tax ,vessel_id as vesselId1 from jv inner join slot on loading_id = loading_no  inner join trans_revenue_cost_jv_non_invoice lo on lo.loading_id = jv.loading_no left join gst on gst.port::text = jv.port::text AND now()::date >= gst.valid_from AND now()::date <= gst.valid_tilll inner join ts_port_cost cost on cost.pol = jv.port where rate_type = 'Load' and lo.sailing_dt between from_dt and to_dt and CASE WHEN jv.port like 'JEA%' and 'MARSALINER'::text = ANY (regexp_split_to_array(slot.stack_type::text, ','::text)) THEN cost.stack::text = 'MARSALINER'::text ELSE cost.stack::text = ''::text OR cost.stack IS NULL END) "
			+ "			,t2 as ( "
			+ " select * , CASE WHEN (pol::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0)*0.9 WHEN (fpod::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0) * 0.9 else coalesce(rates,0) END as ratedisc from t1) , "
			+ "			t3 as ( select *,case when shipment <> 'FIFO' then ratedisc else ratedisc end as rate from t2) "
			+ "			select voyage_id voyageNo,port,exvoyage exVoayge, loaddischarge loadDischarge ,containerType,sum(contCount) as containerCount,shipment, round(rate,3) rate, round(rate*sum(contCount)*gst_tax,3) as gst ,round(rate*sum(contCount),3) + round(rate*sum(contCount)*gst_tax,3) amount,vesselId1 as vesselId from t3 group by containerType,voyage_id,port,portseq,exvoyage, loaddischarge,rate,shipment,gst_tax,vesselId1 order by voyage_id, portseq, loaddischarge,shipment";			
	
	/*public static final String LIST_CONTAINER = "with t1 as ( "
			+ "select concat(jv.portseq,'-',jv.port) as port,jv.port as ports, jv.vessel_id vesselId, jv.voyage_id voyageNo, "
			+ "case when container_type = 'D20' then cost.d20 when container_type = 'D40' then cost.d40 when container_type = 'D45' then cost.d45 "
			+ "when container_type = 'OOG20' then cost.OOG20 when container_type = 'OOG40' then cost.OOG40 when container_type = 'M20' then cost.m20 "
			+ "when container_type = 'M40' then cost.m40 when container_type = 'M45' then cost.m45 when container_type = 'DI20' then cost.imco_20 "
			+ "when container_type = 'DI40' then cost.imco_40 when container_type = 'R20' then cost.r20 when container_type = 'R40' then cost.r40 "
			+ "when container_type = 'FLEXI_20' then cost.flexi_20 when container_type = 'FLEXI_40' then cost.flexi_40 else 0 "
			+ "end as rates, slot.container_no as containerNo, slot.container_type as containerType, lo.pol, lo.pod, lo.fpod, case when lo.pol = jv.port then 'Load' "
			+ "else 'Discharge' end as loadDischarge , ex_voyage as exVoayge from jv_ts_port_cost jv inner join slot_msg_dtl slot on invoice_no = status "
			+ "inner join slot_msg_hdr shdr on shdr.slot_msg_id=slot.slot_msg_id inner join trans_revenue_cost_jv_new_may06 lo on lo.loading_id = jv.loading_no and "
			+ "jv.invoice_no = lo.invoice_no inner join loading_summary loading on loading.loading_id = jv.loading_no inner join ts_port_cost cost on cost.pol = jv.port where rate_type = 'Load' and account_head = '20050017' and shdr.voyage_no = ? and jv.voyage_id = ? "
			+ "and lo.sailing_dt between from_dt and to_dt and CASE WHEN jv.port like 'JEA%' and 'MARSALINER'::text = ANY (regexp_split_to_array(loading.stack_type::text, ','::text)) THEN cost.stack::text = 'MARSALINER'::text ELSE cost.stack::text = ''::text OR cost.stack IS NULL END) "
			+ "select *,  CASE WHEN (pol::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0) * 0.9 "
			+ "	  WHEN (fpod::text = ANY (ARRAY['INTUT'::text, 'INKAT'::text, 'INMAA'::text, 'INVTZ'::text, 'INCCU'::text, 'BDCGP'::text])) AND (ports::text = ANY (ARRAY['SAGT'::text, 'JCT'::text])) THEN coalesce(rates,0) * 0.9 else coalesce(rates,0) END as rate from t1 order by containerNo";
*/
	public static final String WITHVESSELLIST = "with a as (select from_dt, to_dt, pol , m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40 from TS_PORT_COST where rate_type = 'Discharge' and pol not like 'JEA%'), "
			+ "			 c as( select journal_date,dtl.journal_account_head, hdr.journal_no,case when hdr.journal_narration like '%System T/S THC cost posting for%' then "
			+ "			  substring(hdr.journal_narration,35,10) end as invoiceNo ,dtl.port as port ,dtl.journal_voyage,dtl.journal_vessel,dtl. "
			+ "			journal_credit , "
			+ "			dtl.journal_creditusd , "
			+ "			  hdr.journal_narration as narration,con.qty,con.rate,con.lumpsum_rate,con.pol,con.pod from journalvoucher_hdr hdr "
			+ "			  left join journalvoucher_dtl  dtl on dtl.journal_no=hdr.journal_no "
			+ "			  inner join invoice_con_dtl con on con.invoice_no= substring(hdr.journal_narration,35,10) where hdr.journal_no like '%MJVTS%' and dtl.port !='AEJE1' "
			+ "			and dtl.journal_account_head='20050017'  and journal_vessel= ? "
			+ "			),b as ( "
			+ "			select invoice_no, pol ,QTY,RATE,lumpsum_rate ,container_type  from invoice_con_dtl con "
			+ "			 inner join container_type type on type.container_type_id= con.container_id  where invoice_no in (select invoice_no from c)) "
			+ "			, d as ( "
			+ "			select distinct b.invoice_no, c.port,c.journal_no,c.journal_voyage,c.journal_vessel,c.journal_account_head,c.journal_creditusd,c.journal_credit, "
			+ "			 "
			+ "			case when container_type='M20' then b.qty else 0 end as M20_qty, "
			+ "			case when container_type='M20' then m20 else 0 end as M20_rate, "
			+ "			case when container_type='M20' then b.qty*m20 else 0 end as M20, "
			+ " "
			+ " "
			+ "			case when container_type='M40' then b.qty else 0 end as M40_qty, "
			+ "			case when container_type='M40' then m40 else 0 end as M40_rate, "
			+ "			case when container_type='M40' then b.qty*m40 else 0 end as M40, "
			+ " "
			+ " "
			+ "			case when container_type='M45' then b.qty else 0 end as M45_qty, "
			+ "			case when container_type='M45' then m45 else 0 end as M45_rate, "
			+ "			case when container_type='M45' then b.qty*m45 else 0 end as M45, "
			+ " "
			+ "			case when container_type='D20' then b.qty else 0 end as D20_qty, "
			+ "			case when container_type='D20' then d20 else 0 end as D20_rate, "
			+ "			case when container_type='D20' then b.qty*d20 else 0 end as D20, "
			+ " "
			+ " "
			+ "			case when container_type='D40' then b.qty else 0 end as D40_qty, "
			+ "			case when container_type='D40' then d40 else 0 end as D40_rate, "
			+ "			case when container_type='D40' then b.qty*d40 else 0 end as D40, "
			+ " "
			+ " "
			+ "			case when container_type='D45' then b.qty else 0 end as D45_qty, "
			+ "			case when container_type='D45' then d45 else 0 end as D45_rate, "
			+ "			case when container_type='D45' then b.qty*d45 else 0 end as D45, "
			+ " "
			+ " "
			+ "			case when container_type='R20' then b.qty else 0 end as R20_qty, "
			+ "			case when container_type='R20' then r20 else 0 end as R20_rate, "
			+ "			case when container_type='R20' then b.qty*r20 else 0 end as R20, "
			+ " "
			+ "			 "
			+ "			case when container_type='R40' then b.qty else 0 end as R40_qty, "
			+ "			case when container_type='R40' then r40 else 0 end as R40_rate, "
			+ "			case when container_type='R40' then b.qty*r40 else 0 end as R40 "
			+ "			 "
			+ "			 "
			+ "			from b  join c on c.invoiceno=b.invoice_no join a on c.port=a.pol where c.journal_date between a.from_dt and a.to_dt) "
			+ "			select invoice_no,  port,  journal_no, journal_voyage,journal_creditusd,journal_credit, journal_vessel, journal_account_head, "
			+ "			 sum(M20_qty) as M20qty, sum(M20_rate) as M20rate, sum(M20) as M20, "
			+ "			 sum(M40_qty) as M40qty, sum(M40_rate) as M40rate,  sum(M40) as M40, "
			+ "			  sum(M45_qty) as M45qty,sum(M45_rate)  as M45rate ,sum(M45) as M45, "
			+ "			 sum(D20_qty) as D20qty,sum(D20_rate)  as D20rate ,sum(D20) as D20, "
			+ "			    sum(D40_qty) as D40qty,sum(D40_rate)  as D40rate,sum(D40) as D40, "
			+ "			  sum(D45_qty) as D45qty,sum(D45_rate)  as D45rate,   sum(D45) as D45, "
			+ "			 sum(R20_qty) as R20qty,sum(R20_rate)  as R20rate,    sum(R20) as R20, "
			+ "			  sum(R40_qty) as R40qty,sum(R40_rate)  as R40rate,   sum(R40) as R40 "
			+ " "
			+ "			     from d group by invoice_no,  port,  journal_no, journal_voyage, journal_vessel, journal_account_head,M20_qty, M20_rate,journal_creditusd,journal_credit";

	public static final String FULL_LIST = "with a as (select from_dt, to_dt, pol , m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40 from TS_PORT_COST where rate_type = 'Discharge' and pol not like 'JEA%'), "
			+ "			 c as( select journal_date, dtl.journal_account_head, hdr.journal_no,case when hdr.journal_narration like '%System T/S THC cost posting for%' then "
			+ "			  substring(hdr.journal_narration,35,10) end as invoiceNo ,dtl.port as port ,dtl.journal_voyage,dtl.journal_vessel,dtl. "
			+ "			journal_credit , "
			+ "			dtl.journal_creditusd , "
			+ "			  hdr.journal_narration as narration,con.qty,con.rate,con.lumpsum_rate,con.pol,con.pod from journalvoucher_hdr hdr "
			+ "			  left join journalvoucher_dtl  dtl on dtl.journal_no=hdr.journal_no "
			+ "			  inner join invoice_con_dtl con on con.invoice_no= substring(hdr.journal_narration,35,10) where hdr.journal_no like '%MJVTS%' and dtl.port !='AEJE1' "
			+ "			and dtl.journal_account_head='20050017' "
			+ "			),b as ( "
			+ "			select invoice_no, pol ,QTY,RATE,lumpsum_rate ,container_type  from invoice_con_dtl con "
			+ "			 inner join container_type type on type.container_type_id= con.container_id  where invoice_no in (select invoice_no from c)) "
			+ "			, d as ( "
			+ "			select distinct b.invoice_no, c.port,c.journal_no,c.journal_voyage,c.journal_vessel,c.journal_account_head,c.journal_creditusd,c.journal_credit, "
			+ "			 "
			+ "			case when container_type='M20' then b.qty else 0 end as M20_qty, "
			+ "			case when container_type='M20' then m20 else 0 end as M20_rate, "
			+ "			case when container_type='M20' then b.qty*m20 else 0 end as M20, "
			+ " "
			+ " "
			+ "			case when container_type='M40' then b.qty else 0 end as M40_qty, "
			+ "			case when container_type='M40' then m40 else 0 end as M40_rate, "
			+ "			case when container_type='M40' then b.qty*m40 else 0 end as M40, "
			+ " "
			+ " "
			+ "			case when container_type='M45' then b.qty else 0 end as M45_qty, "
			+ "			case when container_type='M45' then m45 else 0 end as M45_rate, "
			+ "			case when container_type='M45' then b.qty*m45 else 0 end as M45, "
			+ " "
			+ "			case when container_type='D20' then b.qty else 0 end as D20_qty, "
			+ "			case when container_type='D20' then d20 else 0 end as D20_rate, "
			+ "			case when container_type='D20' then b.qty*d20 else 0 end as D20, "
			+ " "
			+ " "
			+ "			case when container_type='D40' then b.qty else 0 end as D40_qty, "
			+ "			case when container_type='D40' then d40 else 0 end as D40_rate, "
			+ "			case when container_type='D40' then b.qty*d40 else 0 end as D40, "
			+ " "
			+ " "
			+ "			case when container_type='D45' then b.qty else 0 end as D45_qty, "
			+ "			case when container_type='D45' then d45 else 0 end as D45_rate, "
			+ "			case when container_type='D45' then b.qty*d45 else 0 end as D45, "
			+ " "
			+ " "
			+ "			case when container_type='R20' then b.qty else 0 end as R20_qty, "
			+ "			case when container_type='R20' then r20 else 0 end as R20_rate, "
			+ "			case when container_type='R20' then b.qty*r20 else 0 end as R20, "
			+ " "
			+ "			 "
			+ "			case when container_type='R40' then b.qty else 0 end as R40_qty, "
			+ "			case when container_type='R40' then r40 else 0 end as R40_rate, "
			+ "			case when container_type='R40' then b.qty*r40 else 0 end as R40 "
			+ "			 "
			+ "			 "
			+ "			from b  join c on c.invoiceno=b.invoice_no join a on c.port=a.pol where c.journal_date between a.from_dt and a.to_dt) "
			+ "			select invoice_no,  port,  journal_no, journal_voyage,journal_creditusd,journal_credit, journal_vessel, journal_account_head, "
			+ "			 sum(M20_qty) as M20qty, sum(M20_rate) as M20rate, sum(M20) as M20, "
			+ "			 sum(M40_qty) as M40qty, sum(M40_rate) as M40rate,  sum(M40) as M40, "
			+ "			  sum(M45_qty) as M45qty,sum(M45_rate)  as M45rate ,sum(M45) as M45, "
			+ "			 sum(D20_qty) as D20qty,sum(D20_rate)  as D20rate ,sum(D20) as D20, "
			+ "			    sum(D40_qty) as D40qty,sum(D40_rate)  as D40rate,sum(D40) as D40, "
			+ "			  sum(D45_qty) as D45qty,sum(D45_rate)  as D45rate,   sum(D45) as D45, "
			+ "			 sum(R20_qty) as R20qty,sum(R20_rate)  as R20rate,    sum(R20) as R20, "
			+ "			  sum(R40_qty) as R40qty,sum(R40_rate)  as R40rate,   sum(R40) as R40 "
			+ " "
			+ "			     from d group by invoice_no,  port,  journal_no, journal_voyage, journal_vessel, journal_account_head,M20_qty, M20_rate,journal_creditusd,journal_credit";
	
	
/*public final static String Terminal_Stevedore_breakup = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "flexi_20,flexi_40 from "
		+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ?), "
		+ "b as( with t as( select 'Load' as load_type ,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
		+ "union all "
		+ "select 'Discharge',sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod =? and pod_seq = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
		+ "union all "
		+ "select 'Discharge',sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' ) "
		+ ",t1 as ( "
		+ "select pol,voyage_id,load_type,sailing_dt,PORT_SEQUENCE,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco_20) imco_20, sum(imco_40) imco_40, sum(flexi_20) flexi_20, sum(flexi_40) flexi_40, sum(di20) di20, sum(di40) di40 from t  group by voyage_id,pol,sailing_dt,PORT_SEQUENCE,load_type), "
		+ "t4 as ( select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Load' and description<>'T/S ISPS' group by voyage,port,load_type "
		+ "union all "
		+ "select '' voyage,''port,'Load' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
		+ "union all "
		+ "select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Discharge' and description<>'T/S ISPS' group by voyage,port,load_type "
		+ "union all "
		+ "select '' voyage,''port,'Discharge' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40"
		+ ") "
		+ ", t2 as ("
		+ "select load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from t4 group by load_type)"
		+ ",t3 as( "
		+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Load' and t2.load_type = 'Load' "
		+ "union all "
		+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,t1.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t1,t2 where t1.load_type = 'Discharge' and t2.load_type = 'Discharge') "
		+ "  "
		+ "select pol,voyage_id,sailing_dt,PORT_SEQUENCE,load_type, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, imco_20, imco_40, flexi_20, flexi_40, di20, di40 from t3 "
		+ " "
		+ ") "
		+ ",c as ( "
		+ "select b.pol,b.voyage_id,PORT_SEQUENCE,b.load_type, "
		+ "max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
		+ "sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
		+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,b.load_type) "
		+ ",d as ( "
		+ "select c.pol,c.voyage_id,c.PORT_SEQUENCE,c.load_type, m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,di20C,di40C, "
		+ "m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,di20R,di40R, "
		+ " "
		+ "m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
		+ "d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
		+ "oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
		+ "flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,di20C*imco_20R as di20A, "
		+ "di40C*imco_40R as di40A "
		+ "from c) "
		+ "select load_type as voyageNo,pol,voyage_id,PORT_SEQUENCE, "
		+ "max(m20C) import_m20,max(m40C) import_m40,max(m45C) import_m45,max(d20C) import_d20,max(d40C) import_d40,max(d45C) import_d45,max(r20C) import_r20,max(r40C) import_r40,max(oog20C) import_oog20,max(oog40C) import_oog40,max(imco_20C) import_imco20,max(imco_40C) import_imco40,max(flexi_20C) import_flexi20,max(flexi_40C) import_flexi40,max(di20C) import_di20,max(di40C) import_di40, "
		+ " "
		+ "max(m20R) lcm20,max(m40R) lcm40,max(m45R) lcm45,max(d20R) lcd20,max(d40R) lcd40,max(d45R) lcd45,max(r20R) lcr20,max(r40R) lcr40,max(oog20R) lcoog20,max(oog40R) lcoog40,max(imco_20R) lcimco20,max(imco_40R) lcimco40,max(flexi_20R) lcflexi20,max(flexi_40R) lcflexi40,max(di20R) lcdi20,max(di40R) lcdi40, "
		+ " "
		+ "max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
		+ " "
		+ "COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
		+ "GROUP BY d.pol,d.voyage_id,d.PORT_SEQUENCE,load_type order by PORT_SEQUENCE desc";*/


public final static String Terminal_Stevedore_breakup = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "		flexi_20,flexi_40 from "
		+ "		other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol =  ? ), "
		+ "		b as( with t as( select 'Load' as load_type ,sailing_dt,voyage_id,pol,PORT_SEQUENCE,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
		+ "		union all "
		+ "		select 'Discharge',sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod =? and pod_seq =  ?  and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' "
		+ "		union all "
		+ "		select 'Discharge',sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and coalesce(shipment, 'FIFO') <> 'FIFO' and shipment <> '' ) "
		+ "		,t1 as ( "
		+ "		select pol,voyage_id,load_type,sailing_dt,PORT_SEQUENCE,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco_20) imco_20, sum(imco_40) imco_40, sum(flexi_20) flexi_20, sum(flexi_40) flexi_40, sum(di20) di20, sum(di40) di40 from t  group by voyage_id,pol,sailing_dt,PORT_SEQUENCE,load_type) "
		+ "		,t4 as ( "
		+ " select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port=? and port_sequence::text= ? and load_type = 'Load' and description<>'T/S ISPS' group by voyage,port,load_type "
		+ "		union all "
		+ "		select '' voyage,''port,'Load' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
		+ "		union all "
		+ "		select voyage,port,load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port= ? and port_sequence::text= ? and load_type = 'Discharge' and description<>'T/S ISPS' group by voyage,port,load_type "
		+ "		union all "
		+ "		select '' voyage,''port,'Discharge' load_type,0 as m20, 0 as m40, 0 as m45, 0 as d20, 0 as d40, 0 as  d45, 0 as  r20, 0 as  r40, 0 as  oog20, 0 as  oog40, 0 as  imco20, 0 as imco40, 0 as flexi20,0 as flexi40, 0 as di20, 0 as di40 "
		+ "		) "
		+ "		, t2 as ( "
		+ "		select load_type,sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20)) as d20, sum((d40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from t4 group by load_type) "
		+ "		,t3 as( "
		+ "		select coalesce(pol,?) as pol,coalesce(voyage_id,?) as voyage_id,coalesce(sailing_dt,now()) as sailing_dt,coalesce(PORT_SEQUENCE,?) as PORT_SEQUENCE,t2.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t2 left join t1 on t1.load_type = t2.load_type where t2.load_type = 'Load' "
		+ "		union all "
		+ "		select coalesce(pol,?),coalesce(voyage_id,?),coalesce(sailing_dt,now()),coalesce(PORT_SEQUENCE,?),t2.load_type, coalesce((t1.m20-t2.m20),0) m20,coalesce((t1.m40-t2.m40),0) m40,coalesce((t1.m45-t2.m45),0) m45,coalesce((t1.d20-t2.d20),0) d20,coalesce((t1.d40-t2.d40),0) d40,coalesce((t1.d45-t2.d45),0) d45,coalesce((t1.r20-t2.r20),0) r20,coalesce((t1.r40-t2.r40),0) r40,coalesce((t1.oog20-t2.oog20),0) oog20,coalesce((t1.oog40-t2.oog40),0) oog40,coalesce((t1.imco_20-t2.imco20),0) imco_20,coalesce((t1.imco_40-t2.imco40),0) imco_40,coalesce((t1.flexi_20-t2.flexi20),0) flexi_20,coalesce((t1.flexi_40-t2.flexi40),0) flexi_40,coalesce((t1.di20-t2.di20)) di20,coalesce((t1.di40-t2.di40),0) di40 from t2 left join t1 on t1.load_type = t2.load_type where t2.load_type = 'Discharge') "
		+ "		   "
		+ "		select pol,voyage_id,sailing_dt,PORT_SEQUENCE,load_type, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, imco_20, imco_40, flexi_20, flexi_40, di20, di40 from t3 "
		+ "		  "
		+ "		) "
		+ "		,c as ( "
		+ "		select b.pol,b.voyage_id,PORT_SEQUENCE,b.load_type, "
		+ "		max(a.m20) m20R,max(a.m40) m40R,max(a.m45) m45R,max(a.d20) d20R,max(a.d40) d40R,max(a.d45) d45R,max(a.r20) r20R,max(a.r40) r40R,max(a.oog20) oog20R,max(a.oog40) oog40R,max(a.imco_20) imco_20R,max(a.imco_40) imco_40R,max(a.flexi_20) flexi_20R,max(a.flexi_40) flexi_40R,max(di20) di20R,max(di40) di40R, "
		+ "		sum(b.m20) m20C,sum(b.m40) m40C,sum(b.m45) m45C,sum(b.d20) d20C,sum(b.d40) d40C,sum(b.d45) d45C,sum(b.r20) r20C,sum(b.r40) r40C,sum(b.oog20) oog20C,sum(b.oog40) oog40C,sum(b.imco_20) imco_20C,sum(b.imco_40) imco_40C,sum(b.flexi_20) flexi_20C,sum(b.flexi_40) flexi_40C,sum(di20) di20C,sum(di40) di40C "
		+ "		from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt GROUP BY b.pol,b.voyage_id,b.PORT_SEQUENCE,b.load_type) "
		+ "		,d as ( "
		+ "		select c.pol,c.voyage_id,c.PORT_SEQUENCE,c.load_type, m20C, m40C, m45C, d20C, d40C, d45C, r20C, r40C, oog20C, oog40C,imco_20C, imco_40C,flexi_20C,flexi_40C,coalesce(di20C,0) di20C,di40C, "
		+ "		m20R, m40R, m45R, d20R, d40R, d45R, r20R, r40R, oog20R, oog40R, imco_20R, imco_40R, flexi_20R, flexi_40R,coalesce(di20R,0) di20R,di40R, "
		+ "		  "
		+ "		m20C*m20R as m20A,m40C*m40R as m40A,m45C*m45R as m45A,d20C* d20R as d20A, "
		+ "		d40C* d40R as d40A,d45C*d45R as d45A,r20C*r20R as r20A,r40C*r40R as r40A, "
		+ "		oog20C*oog20R as oog20A,oog40C*oog40R as oog40A,imco_20C*imco_20R as imco_20A,imco_40C*imco_40R as imco_40A, "
		+ "		flexi_20C*flexi_20R as flexi_20A,flexi_40C*flexi_40R as flexi_40A,coalesce(di20C,0)*imco_20R as di20A, "
		+ "		di40C*imco_40R as di40A "
		+ "		from c) "
		+ "		select load_type as voyageNo,pol,voyage_id,PORT_SEQUENCE, "
		+ "		max(m20C) import_m20,max(m40C) import_m40,max(m45C) import_m45,max(d20C) import_d20,max(d40C) import_d40,max(d45C) import_d45,max(r20C) import_r20,max(r40C) import_r40,max(oog20C) import_oog20,max(oog40C) import_oog40,max(imco_20C) import_imco20,max(imco_40C) import_imco40,max(flexi_20C) import_flexi20,max(flexi_40C) import_flexi40,max(di20C) import_di20,max(di40C) import_di40, "
		+ "		  "
		+ "		max(m20R) lcm20,max(m40R) lcm40,max(m45R) lcm45,max(d20R) lcd20,max(d40R) lcd40,max(d45R) lcd45,max(r20R) lcr20,max(r40R) lcr40,max(oog20R) lcoog20,max(oog40R) lcoog40,max(imco_20R) lcimco20,max(imco_40R) lcimco40,max(flexi_20R) lcflexi20,max(flexi_40R) lcflexi40,max(di20R) lcdi20,max(di40R) lcdi40, "
		+ "		  "
		+ "		max(m20A) m20A,max(m40A) m40A,max(m45A) m45A,max(d20A) d20A,max(d40A) d40A,max(d45A) d45A,max(r20A) r20A,max(r40A) r40A,max(oog20A) oog20A,max(oog40A) oog40A,max(imco_20A) imco_20A,max(imco_40A) imco_40A,max(flexi_20A) flexi_20A,max(flexi_40A) flexi_40A,max(di20A) di20A,max(di40A) di40A, "
		+ "		  "
		+ "		COALESCE(sum(m20A+m40A+m45A+d20A+d40A+d45A+r20A+r40A+oog20A+oog40A+imco_40A+imco_20A+flexi_40A+ di20A+di40A),'0') as tcAmount from d "
		+ "		GROUP BY d.pol,d.voyage_id,d.PORT_SEQUENCE,load_type order by PORT_SEQUENCE,voyageno desc";

		public static final String GET_VALID_THC_OTHER_PORT_LIST = "select string_agg(portCode, ',') from valid_thc_other_port";
		
}
