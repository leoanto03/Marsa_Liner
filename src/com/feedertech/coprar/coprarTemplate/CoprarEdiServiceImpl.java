package com.feedertech.coprar.coprarTemplate;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class CoprarEdiServiceImpl implements CoprarEdiService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CoprarEdiServiceImpl.class);
	@Autowired
	CoprarEdiDAO objEdiDAO;
	@Override
	public CoprarEdiResultBean getVoyageList() {
		// TODO Auto-generated method stub
		return objEdiDAO.getVoyageList();
	}
	@Override
	public CoprarEdiResultBean getVoyagePolList(String voyage) throws CustomException {
		// TODO Auto-generated method stub
		return objEdiDAO.getVoyagePolList(voyage);
	}
	@Override
	public CoprarEdiResultBean getVoyagePodList(String voyage) {
		// TODO Auto-generated method stub
		return objEdiDAO.getVoyagePodList(voyage);
	}
	@Override
	public String generatecoprarEdiTextDocument(CoprarEdiResultBean coprarResultBean, String path) {
		
			StringBuffer coprarEdiContent = new StringBuffer();
			String fullPath = "";
			try {
				String pattern = "yyMMdd";
				String pattern1 = "yyyyMMdd";
				String patternTime = "HHmm";
				SimpleDateFormat format = new SimpleDateFormat(pattern);
				String date = format.format(new Date());
				format = new SimpleDateFormat(patternTime);
				String time = format.format(new Date());
				format = new SimpleDateFormat(pattern1);
				String fulldate = format.format(new Date());
				String invoiceNo = "";

				// UNB 
				coprarEdiContent.append("UNB");
				coprarEdiContent.append("+UNOA:2");
				coprarEdiContent.append("+MARSALINER");		
				coprarEdiContent.append("+DPW");	
				coprarEdiContent.append("+"+ date + ":" + time);	
				coprarEdiContent.append("+EDIGTR40357'");
				coprarEdiContent.append("\n");
				
				//UNH
				for (CoprarEdiBean coprar : coprarResultBean.getLhdrList()) {
				
				
				
				coprarEdiContent.append("UNH");
				coprarEdiContent.append("+EDIGTR40357");		
				coprarEdiContent.append("+COPRAR:D:95B:UN:ITG12'");		
				coprarEdiContent.append("\n");
			    
			    
			    //BGM
				coprarEdiContent.append("BGM");
				coprarEdiContent.append("+45");		
				coprarEdiContent.append("+EDIGTR40357");	
				coprarEdiContent.append("+9'");	
				coprarEdiContent.append("\n");

			    //REF
			    
				coprarEdiContent.append("RFF");
				coprarEdiContent.append("+XXX:1'");		
				coprarEdiContent.append("\n");
		        
		
			       
			   //TDT
			       
			       
				coprarEdiContent.append("TDT");
				coprarEdiContent.append("+20");	
		        String[] arrOfStr = coprar.getVoyage().split("-");
				coprarEdiContent.append("+" +arrOfStr[arrOfStr.length-1]+ "");
				coprarEdiContent.append("+1");
				coprarEdiContent.append("+"+coprar.getVesseloptrcode()+ ":172:20");	
				coprarEdiContent.append("+++"+coprar.getVesselimonumber()+":103::"+coprar.getVesselname() +"'");
				coprarEdiContent.append("\n");
			    
				
			    
			    //LOC
			    
				coprarEdiContent.append("LOC");
				coprarEdiContent.append("+9");	
				coprarEdiContent.append("+" +coprar.getPol()+ ":139:6'");
				coprarEdiContent.append("\n");
			    
			    //DTM
			    
				coprarEdiContent.append("DTM");
				coprarEdiContent.append("+132:"+coprar.getEstarrival()+":203'");	
				coprarEdiContent.append("\n");
			    
				  
			    //DTM
			    
			    coprarEdiContent.append("DTM");
				coprarEdiContent.append("+133:"+coprar.getEstdeparture()+":203'");	
				coprarEdiContent.append("\n");	 
				
			   //NAD						
				
				coprarEdiContent.append("NAD");		
				coprarEdiContent.append("+CA");	
			    coprarEdiContent.append("+"+coprar.getSector()+ "::160:20'");	
				coprarEdiContent.append("\n");	 
					
			   
				int segmentCount =0;
		    	
		//String[] containerno= {};
	    //int numberOfcontainers = coprarResultBean.getLhdrList();
				for (CoprarEdiBean coprar1 : coprarResultBean.getLdtlList()){
					
				
					// EQD
				coprarEdiContent.append("EQD");
				coprarEdiContent.append("+CN");
				coprarEdiContent.append("+" +coprar1.getContainerno()+"");
				coprarEdiContent.append("+" +coprar1.getConttype()+"20");
				//coprarEdiContent.append("+20");
				coprarEdiContent.append("+:102:5");
				coprarEdiContent.append("+2");	
			    coprarEdiContent.append("+"+coprar1.getIe()+"");
			//coprarEdiContent.append("+" +	coprar1.getMovementtype()+"");
			    coprarEdiContent.append("+"+coprar1.getContainertype()+"'"+"");
			    coprarEdiContent.append("\n");	 
			    segmentCount++;
					
				

				coprarEdiContent.append("RFF");
				coprarEdiContent.append("+BN:"+coprar1.getBookingnumber()+" '");
		        coprarEdiContent.append("\n");
		     
		        
		        
		    	coprarEdiContent.append("TMD");		
				coprarEdiContent.append("+3'");	
			   	coprarEdiContent.append("\n");
			
		        
			   	
			   	coprarEdiContent.append("LOC");		
				coprarEdiContent.append("+11");	
			    coprarEdiContent.append("+"+coprar1.getDischarge()+":139:6'");	
				coprarEdiContent.append("\n");
			
				
				
				coprarEdiContent.append("LOC");		
				coprarEdiContent.append("+7");	
			    coprarEdiContent.append("+"+coprar1.getDelivery()+":139:6'");	
				coprarEdiContent.append("\n");
		
				
		        
		        
				coprarEdiContent.append("MEA");		
				coprarEdiContent.append("+AAE");	
			    coprarEdiContent.append("+G");	
			    coprarEdiContent.append("+KGM");	
				coprarEdiContent.append("+"+coprar1.getWeight()+"'"+"");
				coprarEdiContent.append("	\n");
	
				
		        
				  
				coprarEdiContent.append("NAD");		
				coprarEdiContent.append("+CF");	
			    coprarEdiContent.append("+"+coprar1.getVesseloptrcode()+":172:20'");
			   coprarEdiContent.append("\n");
			
		        
		        
		        
		}
	    
	    //CNT
	    coprarEdiContent.append("CNT");
		coprarEdiContent.append("+16:"+segmentCount+"'"+"");
	    coprarEdiContent.append("\n");
	   	

			       
	    //UNT
	    int lines = coprarEdiContent.toString().split("\r\n|\r|\n").length;
	   	System.out.println(lines);
	    coprarEdiContent.append("UNT");
		coprarEdiContent.append("+"+lines);	
		coprarEdiContent.append("+EDIGTR40357'");
		coprarEdiContent.append("\n");

		
		//UNZ
		   coprarEdiContent.append("UNZ");
	       coprarEdiContent.append("+1");	
	       coprarEdiContent.append("+EDIGTR40357'");
	       coprarEdiContent.append("\n");    
			       
			 
			
				fullPath = writeTextFile(path, coprarEdiContent.toString(), invoiceNo);
			} 
			}catch (Exception ex) {
				ex.printStackTrace();
			}
			return fullPath;
		
		}

		private String writeTextFile(String path, String content, String invoiceNo) {

			String dateTimePattern = "ddMMyyyyHHmmss";
			SimpleDateFormat format = null;
			format = new SimpleDateFormat(dateTimePattern);
			String datetime = format.format(new Date());

			String fileName = "Load_COPRAR_" + invoiceNo + "_" + datetime + ".txt";

			String filePath = path + "/" + fileName;
			System.out.println("filepath" + filePath);
			try {
				File file = new File(filePath);
				FileWriter fw = new FileWriter(file.getAbsoluteFile());
				BufferedWriter bw = new BufferedWriter(fw);
				bw.write(content);
				bw.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			return fileName;
		}
	
		
		@Override
		public String generatecoprarEdidischrageTextDocument(CoprarEdiResultBean coprarResultBean, String path) {
			StringBuffer coprarEdiContent = new StringBuffer();
			String fullPath = "";
			try {
				String pattern = "yyMMdd";
				String pattern1 = "yyyyMMdd";
				String patternTime = "HHmm";
				SimpleDateFormat format = new SimpleDateFormat(pattern);
				String date = format.format(new Date());
				format = new SimpleDateFormat(patternTime);
				String time = format.format(new Date());
				format = new SimpleDateFormat(pattern1);
				String fulldate = format.format(new Date());
				String invoiceNo = "";
				
				
				// UNA
				coprarEdiContent.append("UNA");
				coprarEdiContent.append(":");
				coprarEdiContent.append("+");
				coprarEdiContent.append(".");
				coprarEdiContent.append("?'");
				coprarEdiContent.append("\n");

				// UNB 
				coprarEdiContent.append("UNB");
				coprarEdiContent.append("+UNOA:1");
				coprarEdiContent.append("+MARSALINER");		
				coprarEdiContent.append("+DPW");	
				coprarEdiContent.append("+"+ date + ":" + time);	
				coprarEdiContent.append("+15412");	
				coprarEdiContent.append("++GLEO3'");
				coprarEdiContent.append("\n");
				
				//UNH
				for (CoprarEdiBean coprar : coprarResultBean.getDishdrList()) {
					
				
				
				coprarEdiContent.append("UNH");
				coprarEdiContent.append("+1541200001");		
				coprarEdiContent.append("+COPRAR:D:95B:UN:ITG12'");		
				coprarEdiContent.append("\n");
			    
			    
			    //BGM
				coprarEdiContent.append("BGM");	
				coprarEdiContent.append("+43");		
				coprarEdiContent.append("+20100429114122");	
				coprarEdiContent.append("+9'");	
				coprarEdiContent.append("\n");

			    //REF
			    
				coprarEdiContent.append("RFF");
				coprarEdiContent.append("+XXX:1'");		
				coprarEdiContent.append("\n");
		        
		
			       
			   //TDT
			       
			       
				coprarEdiContent.append("TDT");
				coprarEdiContent.append("+20");	
		        String[] arrOfStr = coprar.getVoyage().split("-");
				coprarEdiContent.append("+" +arrOfStr[arrOfStr.length-1]+ "");
				coprarEdiContent.append("+1");
				coprarEdiContent.append("+"+coprar.getVesseloptrcode()+ ":172:20");	
				coprarEdiContent.append("+++"+coprar.getVesselimonumber()+":103::"+coprar.getVesselname() +"'");
				coprarEdiContent.append("\n");
			    
				
			    
			    //LOC
			    
				coprarEdiContent.append("LOC");
				coprarEdiContent.append("+11");	
				coprarEdiContent.append("+"+coprar.getPod()+ ":139:6'");
				coprarEdiContent.append("\n");
			    
			   
				coprarEdiContent.append("DTM");
				coprarEdiContent.append("+132:"+coprar.getEstarrival()+":203'");
				coprarEdiContent.append("\n");
			    
				  
			   
			    coprarEdiContent.append("DTM");
				coprarEdiContent.append("+133:"+coprar.getEstdeparture()+":203'");	
				coprarEdiContent.append("\n");	 
				
			   //NAD						
				
				coprarEdiContent.append("NAD");		
				coprarEdiContent.append("+CA");	
			    coprarEdiContent.append("+" +coprar.getSector()+ "::160:20'");	
				coprarEdiContent.append("\n");	 
					
			       
				//for (Invoice charges : container.getConChargesList()) {
				int segmentCount =0;
		    	
		//String[] containerno= {};
	    //int numberOfcontainers = coprarResultBean.getLhdrList();
				for (CoprarEdiBean coprar1 : coprarResultBean.getDisdtlList()){
					
				
					// EQD
			coprarEdiContent.append("EQD");
			coprarEdiContent.append("+CN");
			coprarEdiContent.append("+"+coprar1.getContainerno()+"");
			coprarEdiContent.append("+"+coprar1.getConttype()+"20"+":102:5");
			coprarEdiContent.append("++6");	
	        coprarEdiContent.append("+"+coprar1.getContainertype()+"'"+"");
			coprarEdiContent.append("\n");	 
			segmentCount++;
					
				

				coprarEdiContent.append("RFF");
				coprarEdiContent.append("+AAY:"+coprar1.getBookingnumber()+"'");
		        coprarEdiContent.append("\n");
		     
		        
		    	coprarEdiContent.append("LOC");		
				coprarEdiContent.append("+147");	
			    coprarEdiContent.append("+"+coprar1.getStowage()+"::5'");	
				coprarEdiContent.append("\n");
		        
		        
		    	coprarEdiContent.append("LOC");		
				coprarEdiContent.append("+9");	
			    coprarEdiContent.append("+"+coprar1.getDischarge()+":139:6'");	
				coprarEdiContent.append("\n");
		        
		        
		        
				coprarEdiContent.append("LOC");		
				coprarEdiContent.append("+7");	
			    coprarEdiContent.append("+"+coprar1.getDelivery()+":139:6'");	
				coprarEdiContent.append("\n");
		        
	
		
				
		        
		        
				coprarEdiContent.append("MEA");		
				coprarEdiContent.append("+AAE");	
			    coprarEdiContent.append("+G");	
			    coprarEdiContent.append("+KGM");
				coprarEdiContent.append("+"+coprar1.getWeight()+"'"+"");
				coprarEdiContent.append("\n");
	
				
		        
				
	
				
				  
				coprarEdiContent.append("NAD");		
				//coprarEdiContent.append("+CF");	
				coprarEdiContent.append("+CF");	
			    coprarEdiContent.append("+"+coprar1.getVesseloptrcode()+":160:20'");	
			    coprarEdiContent.append("\n");
			
		        
		        
		        
		}
	    
	    //CNT
	    coprarEdiContent.append("CNT");
		coprarEdiContent.append("+1:"+segmentCount+"'"+"");
	   	//coprarEdiContent.append("+16:segmentCount++;'");	
	   	coprarEdiContent.append("\n");
	   	

			       
	    //UNT
	    int lines = coprarEdiContent.toString().split("\r\n|\r|\n").length;
	   	System.out.println(lines);
	    coprarEdiContent.append("UNT");
		coprarEdiContent.append("+"+lines);	
		coprarEdiContent.append("+1541200001'");
		coprarEdiContent.append("\n");

		
		//UNZ
		   coprarEdiContent.append("UNZ");
	       coprarEdiContent.append("+1");	
	       coprarEdiContent.append("+15412'");
	       coprarEdiContent.append("\n");    
			       
			       
			       
			       
			      fullPath = writeTextFile1(path, coprarEdiContent.toString(), invoiceNo);
			} 
			}catch (Exception ex) {
				ex.printStackTrace();
			}
			return fullPath;
		
		}

		private String writeTextFile1(String path, String content, String invoiceNo) {

			String dateTimePattern = "ddMMyyyyHHmmss";
			SimpleDateFormat format = null;
			format = new SimpleDateFormat(dateTimePattern);
			String datetime = format.format(new Date());

			String fileName = "Discharge_COPRAR_" + invoiceNo + "_" + datetime + ".txt";

			String filePath = path + "/" + fileName;
			System.out.println("filepath" + filePath);
			try {
				File file = new File(filePath);
				FileWriter fw = new FileWriter(file.getAbsoluteFile());
				BufferedWriter bw = new BufferedWriter(fw);
				bw.write(content);
				bw.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			return fileName;
			
		}
		
		
		
		
		
		
		
		@Override
		public CoprarEdiResultBean getCoprarList(String voyage,String pol,String shipmentterms,String loadrotno) {
			// TODO Auto-generated method stub
			return objEdiDAO.getCoprarList(voyage,pol,shipmentterms,loadrotno);
		}
		
		
		
		@Override
		public CoprarEdiResultBean getCoprardischrageList(String voyage, String pod,String shipmentterms,String disrotno) {
			// TODO Auto-generated method stub
			return  objEdiDAO.getCoprardischrageList(voyage,pod,shipmentterms,disrotno);
		}
		
	}

	

