package com.feedertech.operations.loading.transhipmentloading;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/transLoading")
public class TransLoadingController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransLoadingController.class);

	@Autowired
	private TransLoadingService transLoadingService;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/popUpvalue")
	public @ResponseBody TransLoadingResultBean getPopupData(HttpServletRequest request) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading.setTranshipmentLoading(transLoadingService.getPopUpValues());
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0081", "", "Search");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objtransLoading;
	}

	@RequestMapping("/getExvoyage")
	public @ResponseBody TransLoadingResultBean getExvoyage() throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading = transLoadingService.getExVoyage();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtransLoading;
	}

	@RequestMapping("/getSplitingData")
	public @ResponseBody TransLoadingResultBean getSplitingData(@RequestBody TransLoadingBean bean) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading = transLoadingService.getSplitingData(bean.getPol(), bean.getPod(), bean.getFpod(), bean.getExvoyage());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtransLoading;
	}

	@RequestMapping("/getRequestData")
	public @ResponseBody TransLoadingResultBean getRequestData(@RequestBody TransLoadingBean bean) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading = transLoadingService.getRequestData(bean.getPol(), bean.getPod(), bean.getExvoyage());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtransLoading;
	}

	@RequestMapping("/insertallocation")
	public @ResponseBody TransLoadingResultBean insertRequestAllocation(@RequestBody TransLoadingResultBean bean) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading.setLoadingIds(transLoadingService.insertRequestAllocation(bean));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtransLoading;
	}

	@RequestMapping("/reassign")
	public @ResponseBody TransLoadingResultBean reAssignRequest(@RequestBody TransLoadingResultBean bean) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading.setLoadingIds(transLoadingService.reAssignRequest(bean));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtransLoading;
	}

	@RequestMapping("/insertRequest")
	public @ResponseBody TransLoadingResultBean insertRequest(@RequestBody TransLoadingResultBean bean) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading.setLoadingIds(transLoadingService.insertRequest(bean));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtransLoading;
	}

	@RequestMapping("/insert")
	public @ResponseBody TransLoadingResultBean insertBookingEntry(@RequestBody TransLoadingResultBean bean) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
  		try {
 			
			objtransLoading = transLoadingService.insertBookingEntry(bean);
 			objtransLoading.setSuccess(true);

			final String bookingdtlId = new String(objtransLoading.getBookingdtlIdforSync());
			
			/// cordis T/S Assign update
			 if(!bookingdtlId.isEmpty()){
				 new Thread(new Runnable() {
						@Override
						public void run() {
							
							try {
							Thread.sleep(2000);
						} catch (InterruptedException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
		 
							try {
		 
								System.out.println("Cordis data send process "+bookingdtlId);
							 
								
								String query = "select l.book_dtl_id,l.book_req_id,smh.slot_msg_id,string_agg(smd.container_no,',') as container_no,cpm.cord_port as pol,l.polseq,cpm1.cord_port as pod,l.podseq,ex_voyage,vslm.vessel_name vessel,smh.voyage_no \r\n" + 
										"from booking_request_detail l    \r\n" + 
										"join booking_request_header bh using (book_req_id) \r\n" + 
										"left join slot_msg_hdr smh on smh.voyage_no=bh.voyage_no and smh.port=l.pol   \r\n" + 
										"left join vessel_master vslm on vslm.vessel_code=smh.vessel_id   \r\n" + 
										"left join cordelia_port_mapping cpm on cpm.gfs_port=l.pol \r\n" + 
										"left join cordelia_port_mapping cpm1 on cpm1.gfs_port=l.pod \r\n" + 
										"left join slot_msg_dtl smd on smd.slot_msg_id=smh.slot_msg_id and case when null_or_empty(smd.book_dtl_id) then ((smd.pod,smd.fpod,smd.mlo_code,null_or_empty(smd.stack_type,'MARSALINER'),null_or_empty(smd.slot,'BA1000') ) in(select l.pod,l.fpod,l.mlo,null_or_empty(l.stack,'MARSALINER'),null_or_empty(l.slot,'BA1000') ) ) else smd.book_dtl_id =l.book_dtl_id end    \r\n" + 
										"where 1=1 and l.mlo ='C01556'  \r\n" + 
										"and l.flag in('2','3')  \r\n" + 
										"and null_or_empty(smd.container_no)=false \r\n" + 
										"and l.book_dtl_id in ("+bookingdtlId+")\r\n" + 
										"group by cpm.cord_port ,l.polseq,cpm1.cord_port,l.podseq,ex_voyage,vslm.vessel_name,smh.voyage_no ,smh.slot_msg_id ,l.book_dtl_id,l.book_req_id  ";
								
								List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] { });
		 						
		  						List<AssignBeanForCordis> list = new ArrayList<>();
		 
								for (Map drow : rows) {
									
									AssignBeanForCordis rbean = new AssignBeanForCordis();
									
									rbean.setBookingDtlId(String.valueOf(drow.get("book_dtl_id")));
									rbean.setBookingReqId(String.valueOf(drow.get("book_req_id")));
									rbean.setSlotMsgId(String.valueOf(drow.get("slot_msg_id")));
									rbean.setContainerNo(String.valueOf(drow.get("container_no")));
		 							rbean.setPol(String.valueOf(drow.get("pol")));
		 							rbean.setPolSeq(String.valueOf(drow.get("polseq"))); 
		 							rbean.setPod(String.valueOf(drow.get("pod"))); 
		 							rbean.setPodSeq(String.valueOf(drow.get("podseq")));
		 							rbean.setExVoy(String.valueOf(drow.get("ex_voyage"))); 
		 							rbean.setAssignVsl(String.valueOf(drow.get("vessel"))); 
		 							rbean.setAssignVoy(String.valueOf(drow.get("voyage_no"))); 
		 							
		 							list.add(rbean);
		 							 
		 						}

//								String url = "";
//								//String url = "http://localhost:8080/cordelia/app/dashboard/GetTSAssignDataFromGFS";
//								System.out.println("URL"+url);
//		 						
//								ObjectMapper mapper = new ObjectMapper();
//								
//								// convert user object to json string and return it 
//								String userJson = null;
//								userJson = mapper.writeValueAsString(list);
//		 						
//								String dataHistory = postRequest(url,userJson);
//								System.out.println("Cordis data sent");
								
									
							}catch (Exception e) {
								e.printStackTrace();
								 
							}					
						}
					}).start();
			 }
			
		} catch (Exception e) {
			e.printStackTrace();
			objtransLoading.setSuccess(false);
			objtransLoading.setMessage("Unable to assign data in system ." + e.toString());
		}
		return objtransLoading;
	}
	
	
	
	public String postRequest(String url, String data) {
		String output = null;
		StringBuffer stringBuffer = new StringBuffer();
		try {
			// Base64 b = new Base64();
			// String encoding = b.encodeToString(new
			// String("admin:admin").getBytes());
			DefaultHttpClient httpClient = new DefaultHttpClient();
			httpClient.getCredentialsProvider().setCredentials(new AuthScope(AuthScope.ANY_HOST, AuthScope.ANY_PORT),
					new UsernamePasswordCredentials("admin", "admin"));

			HttpPost postRequest = new HttpPost(url);

			StringEntity input = new StringEntity(data);
			input.setContentType("application/json");
			postRequest.setEntity(input);
			postRequest.addHeader("Authorization", "Basic Z3NhcmFsYXlhOlBhc3N3b3JkNA==");
			postRequest.addHeader("Content-Type", "application/json");
			HttpResponse response = httpClient.execute(postRequest);
			if (response.getStatusLine().getStatusCode() != 200) {
				throw new RuntimeException("Failed : HTTP error code : " + response.getStatusLine().getStatusCode());
			}
			BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
			System.out.println("Output from Server .... \n");
			while ((output = br.readLine()) != null) {
				System.out.println(output);
				stringBuffer.append(output).append("\n");
			}
			httpClient.getConnectionManager().shutdown();

		} catch (MalformedURLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return stringBuffer.toString();
	}

	@RequestMapping("/updatetranshipment")
	public @ResponseBody TransLoadingResultBean updateTrashipmentBooking(@RequestBody TransLoadingResultBean bean) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading.setMessage(transLoadingService.updateTrashipmentBooking(bean));
			objtransLoading.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objtransLoading.setSuccess(false);
			objtransLoading.setMessage("Unable to update data.Please check error: " + e.toString());
		}
		return objtransLoading;
	}

	@RequestMapping("/slotdata")
	public @ResponseBody TransLoadingResultBean getSlotMsgData(@RequestBody String loading) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading.setTranshipmentLoading(transLoadingService.getSlotMsgData(loading));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtransLoading;
	}

	@RequestMapping("/reqslotdata")
	public @ResponseBody TransLoadingResultBean getRequestSlotMsgData(@RequestBody String loading) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading.setTranshipmentLoading(transLoadingService.getRequestSlotMsgData(loading));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtransLoading;
	}

	@RequestMapping("/insertReqSlotMsg")
	public @ResponseBody TransLoadingResultBean insertReqSlotMsg(@RequestBody TransLoadingResultBean bean) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading.setSuccess(transLoadingService.insertReqSlotMsg(bean.getTranshipmentLoading()));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtransLoading;
	}

	@RequestMapping("/insertSlotMsg")
	public @ResponseBody TransLoadingResultBean insertSlotMsg(@RequestBody TransLoadingResultBean bean) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading.setSuccess(transLoadingService.insertSlotMsg(bean.getTranshipmentLoading()));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtransLoading;
	}
	@RequestMapping("/holdContainer")
	public @ResponseBody TransLoadingResultBean holdContainer(@RequestBody TransLoadingResultBean bean) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading.setSuccess(transLoadingService.holdContainer(bean.getTranshipmentLoading()));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtransLoading;
	}
	@RequestMapping("/getPopUpData")
	public @ResponseBody TransLoadingResultBean gettransLoadingpopUpReport(HttpServletRequest request) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		List popups = null;
		try {

			// transLoadingService.popUpData().getLpopUpDataList().entrySet().iterator();
			/*
			 * for (Object st1 : st) { System.out.println(st1); popups.add(st1);
			 * }
			 */
			HashMap map = transLoadingService.popUpData().getLpopUpDataList();
			Set st = map.keySet();
			popups = new ArrayList(st);
			System.out.println("popups");
			System.out.println(popups);
			request.getSession().setAttribute("TransList", map);

			objtransLoading.setPopupKeys(popups);
			objtransLoading.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objtransLoading;

	}

	@RequestMapping("/gettransLoadingReport")
	public @ResponseBody TransLoadingResultBean gettransLoadingReport(@RequestBody String keyCombo, HttpServletRequest request)
			throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {

			HashMap map = (HashMap) request.getSession().getAttribute("TransList");
			System.out.println("map");
			System.out.println(map);
			List value = (List) map.get(keyCombo);
			request.getSession().setAttribute("List", value);
			objtransLoading.setValueList(value);
			objtransLoading.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objtransLoading;

	}

	@RequestMapping("/vessel")
	public @ResponseBody TransLoadingResultBean getVessel(@RequestParam String pol, @RequestParam String pod) throws CustomException {
		TransLoadingResultBean objBean = new TransLoadingResultBean();

		try {
			objBean = transLoadingService.getvessel(pol, pod);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/dataexists")
	public @ResponseBody TransLoadingResultBean getDataExists(@RequestParam String pol, @RequestParam String pod) throws CustomException {
		TransLoadingResultBean objBean = new TransLoadingResultBean();

		try {
			objBean = transLoadingService.getDataExists(pol, pod);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getPolSeq")
	public @ResponseBody TransLoadingResultBean getPolSeq(@RequestParam String voyageId, @RequestParam String pol) throws CustomException {
		TransLoadingResultBean objBean = new TransLoadingResultBean();

		try {
			objBean = transLoadingService.getPolSeq(voyageId, pol);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getEtaEtdSeq")
	public @ResponseBody TransLoadingResultBean getEtaEtdSeq(@RequestParam String voyageId, @RequestParam String pol, @RequestParam String polSequence) throws CustomException {
		TransLoadingResultBean objBean = new TransLoadingResultBean();
System.out.println("paqra" + voyageId + pol +polSequence );
		try {
			objBean = transLoadingService.getEtaEtdSeq(voyageId, pol, polSequence);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	
	@RequestMapping("/getminvessel")
	public @ResponseBody TransLoadingResultBean getminvessel(@RequestBody TransLoadingResultBean objWholeData) throws CustomException {
		TransLoadingResultBean objBean = new TransLoadingResultBean();
		try {
			objBean = transLoadingService.getminvessel(objWholeData);

		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}

		return objBean;
	}
	
	
	
	@RequestMapping("/getPodSeq")
	public @ResponseBody TransLoadingResultBean getPodSeq(@RequestParam String voyageId, @RequestParam String pod) throws CustomException {
		TransLoadingResultBean objBean = new TransLoadingResultBean();

		try {
			objBean = transLoadingService.getPodSeq(voyageId, pod);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/assignVoyage")
	public @ResponseBody TransLoadingResultBean assignVoyage(@RequestBody TransLoadingResultBean objWholeData, HttpServletRequest request)
			throws CustomException {

		try {

			List list = (List) request.getSession().getAttribute("List");
			transLoadingService.assignVoyage(objWholeData, list);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return null;
	}

	@RequestMapping("/voyage")
	public @ResponseBody TransLoadingResultBean getvoyage(@RequestParam String vessel, @RequestParam String pol, @RequestParam String pod)
			throws CustomException {
		TransLoadingResultBean objBean = new TransLoadingResultBean();

		try {
			objBean = transLoadingService.getvoyage(vessel, pol, pod);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/samePort")
	public @ResponseBody TransLoadingResultBean getvoyage(@RequestParam String port) throws CustomException {
		TransLoadingResultBean objBean = new TransLoadingResultBean();

		try {
			objBean = transLoadingService.getSameIsoCodePort(port);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	@RequestMapping("/getMaxSailingDate")
	public @ResponseBody TransLoadingResultBean getMaxSailingDate(@RequestParam String port) throws CustomException {
		TransLoadingResultBean objBean = new TransLoadingResultBean();

		try {
			objBean = transLoadingService.getSameIsoCodePort(port);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	@RequestMapping("/holdslotdata")
	public @ResponseBody TransLoadingResultBean getHoldContainerData(@RequestBody String loading) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading.setTranshipmentLoading(transLoadingService.getHoldContainerData(loading));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtransLoading;
	}

}
