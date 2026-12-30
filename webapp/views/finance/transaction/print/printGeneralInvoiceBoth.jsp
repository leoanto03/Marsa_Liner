<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>

<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<%@ page contentType="text/html; charset=UTF-8" %>
<meta name="GENERATOR" content="IBM WebSphere Studio">
<meta http-equiv="Content-Style-Type" content="text/css">


<style>
@media all {
	.page-break	{ display: block; }
}

@media print {
	.page-break	{ display: block; page-break-before: always; }
}
body {
    background-color: #FFFFFF;
    color: #333366;
    font-family: 'Times New Roman';
}
.form-horizontal{
  margin-right: -15px;
  margin-left: -15px;
}
.padding-20p{
    padding: 20px;
}
.padding-top-10{
	padding-top: 10px;
}
.padding-top-30{
	padding-top: 30px;
}
.padding-left-5{
	padding-left: 5px;
}
.padding-5p{
	padding: 5px;
}
.line-height-23p{
line-height: 23px;
}

.blprint {
	vertical-align: top;
	font-family: verdana;
	font-size: 11px;
	font-weight: bold;
}

.blprint1 {
	font-family: verdana;
	font-size: 10px;
	line-height: 1.5;
	text-align: justify;
}
.custom-color-1 .table-striped>thead>tr>th {
	color: #fff;
	border-bottom: 1px solid rgba(255, 255, 225, .15);
	border-left: 1px solid rgba(255, 255, 225, .15);
	border-top: 1px solid rgba(255, 255, 225, .15);
	background: #42a5f5 !important;
}

.width_auto {
	width: auto;
}

.width_10px {
	width: 10px;
}

.width_05 {
	width: 0.50%;
}

.width_1 {
	width: 1%;
}

.width_2 {
	width: 2%;
}

.width_3 {
	width: 3%;
}

.width_4 {
	width: 4%;
}

.width_5 {
	width: 5%;
}

.width_6 {
	width: 6%;
}

.width_7 {
	width: 7%;
}

.width_8 {
	width: 8%;
}

.width_9 {
	width: 9%;
}

.width_10 {
	width: 10%;
}

.width_11 {
	width: 11%;
}

.width_12 {
	width: 12%;
}

.width_13 {
	width: 13%;
}

.width_14 {
	width: 14%;
}

.width_15 {
	width: 15%;
}

.width_16 {
	width: 16%;
}

.width_17 {
	width: 17%;
}

.width_18 {
	width: 18%;
}

.width_19 {
	width: 19%;
}

.width_20 {
	width: 20%;
}

.width_21 {
	width: 21%;
}

.width_22 {
	width: 22%;
}

.width_23 {
	width: 23%;
}

.width_24 {
	width: 24%;
}

.width_25 {
	width: 25%;
}

.width_26 {
	width: 26%;
}

.width_27 {
	width: 27%;
}

.width_28 {
	width: 28%;
}

.width_29 {
	width: 29%;
}

.width_30 {
	width: 30%;
}

.width_31 {
	width: 31%;
}

.width_32 {
	width: 32%;
}

.width_33 {
	width: 33%;
}

.width_34 {
	width: 34%;
}

.width_35 {
	width: 35%;
}

.width_36 {
	width: 36%;
}

.width_37 {
	width: 37%;
}

.width_38 {
	width: 38%;
}

.width_39 {
	width: 39%;
}

.width_40 {
	width: 40%;
}

.width_41 {
	width: 41%;
}

.width_42 {
	width: 42%;
}

.width_43 {
	width: 43%;
}

.width_44 {
	width: 44%;
}

.width_45 {
	width: 45%;
}

.width_46 {
	width: 46%;
}

.width_47 {
	width: 47%;
}

.width_48 {
	width: 48%;
}

.width_49 {
	width: 49%;
}

.width_50 {
	width: 50%;
}

.width_51 {
	width: 51%;
}

.width_52 {
	width: 52%;
}

.width_53 {
	width: 53%;
}

.width_54 {
	width: 54%;
}

.width_55 {
	width: 55%;
}

.width_56 {
	width: 56%;
}

.width_57 {
	width: 57%;
}

.width_58 {
	width: 58%;
}

.width_59 {
	width: 59%;
}

.width_60 {
	width: 60%;
}

.width_61 {
	width: 61%;
}

.width_62 {
	width: 62%;
}

.width_63 {
	width: 63%;
}

.width_64 {
	width: 64%;
}

.width_65 {
	width: 65%;
}

.width_66 {
	width: 66%;
}

.width_67 {
	width: 67%;
}

.width_68 {
	width: 68%;
}

.width_69 {
	width: 69%;
}

.width_70 {
	width: 70%;
}

.width_71 {
	width: 71%;
}

.width_72 {
	width: 72%;
}

.width_73 {
	width: 73%;
}

.width_74 {
	width: 74%;
}

.width_75 {
	width: 75%;
}

.width_76 {
	width: 76%;
}

.width_77 {
	width: 77%;
}

.width_78 {
	width: 78%;
}

.width_79 {
	width: 79%;
}

.width_80 {
	width: 80%;
}

.width_81 {
	width: 81%;
}

.width_82 {
	width: 82%;
}

.width_83 {
	width: 83%;
}

.width_84 {
	width: 84%;
}

.width_85 {
	width: 85%;
}
.width_100 {
	width: 100%;
}
.footer{
   
    width: 100%;
    position: relative;
    bottom: 0px;
}
.footer-text{
    font-family: Arial, Helvetica, sans-serif;
    font-size: 8pt;
    font-style: normal;
    font-weight: normal;
    color: #000000;
    text-decoration: none;
}
.header-bg{
	background-color: #42a5f5;
	color: #fff;
    font-weight: bold;
    font-family: sans-serif;
}
.text-wrap {
	white-space: -moz-pre-wrap; /* Firefox */
	white-space: -o-pre-wrap; /* Opera */
	white-space: pre-wrap; /* Chrome */
	word-wrap: break-word; /* IE */
}
.bold{
font-weight:bold;}

.company-for-seal{
    font-size: 14px;
    font-weight: bold;
    padding-top: 25px;
    text-align: center;
}
.normal {
	font-family: Arial, Helvetica, sans-serif;
	font-size: 11px;
	font-style: normal;
	font-weight: normal;
	color: #000000;
	text-decoration: none
}
.description, .description th {
	border-bottom: 1pt solid #fff;
	border-top: 1pt solid #fff;
}
.description1, .description1 th {
	border-bottom: 0px solid #fff;
}
.description, .description td {
	border-bottom: 1pt solid #fff;
	border-top: 1pt solid #fff;
}

.description1, .description1 td {
	border-bottom: 0px solid #fff;
}
.tablespace {
	padding-left: 5px;
		font-size: 15px;

}

.tablespace1 {
	padding-top: 5px;
	padding-bottom: 5px;
}

.tablespace2 {
	padding-top: 5px;
	padding-bottom: 5px;
	padding-left: 10px;
}
.gridheadercell {
 /* color: #000000;
 background: #ffe6a2; */
 color: #fff;
 background: #F37F52;
 text-align: center;
 FONT-FAMILY: Arial;
 FONT-SIZE: 8pt;
 padding: 2px;
 font-weight: bold;
}
</style>
<style type="text/css" media="print">
      html, body { margin: 0; padding: 0; }
      /* body { height: 11in;  width: 8.5in; } */
        a[href]:after {
	    	content: " (" attr(href) ")";
	 	}
	   /* #footer { position: absolute; bottom: 0; width:100%; margin:0 auto;} */ 
	   @page:last {
  		  @bottom-center {
        content: element(footer, last);
   		 }
    	#content{
     		display: table;
    	}
    	#footer { display: table-footer-group;
    	width:100%;        
    	position:absolute;
    	bottom:0; }
    	#pageFooter:after {
		    counter-increment: page;
		    content: counter(page);
		} 
		}
		@page {
		   @bottom-right {
		    content: counter(page) " of " counter(pages);
		   }
		}
</style> 
</head>
	<body>
			<c:set var="payerForIndia" value="${payerIndia}" />
		<c:set var="object1" value="${generalInvoiceList}" />
			<c:set var="billofladingobject" value="${setEditData}" />
			<c:set var="ccgServiceCheck" value="${ccgServiceCheck}" />
			<c:set var="sigiinv" value="${sigiinvoice}" />
			
		
		<%-- <c:set var="object2" value="${vesselVoyageWithInvoiceNo}" /> --%>
			<c:set var="locationName" scope="session" value="DUBAI" />
	<c:set var="locationName1" scope="session" value="SINGAPORE" />
	<c:set var="locationName2" scope="session" value="AMERICA" />
	<c:set var="locationName3" scope="session" value="MUMBAI" />

	<c:set var="clocationName" scope="session" value="C0001" />
	<c:set var="clocationName1" scope="session" value="C0002" />
	<c:set var="clocationName2" scope="session" value="C0003" />
	<c:set var="clocationName3" scope="session" value="C0004" />
	<c:set var="clocationName5" scope="session" value="C0005" />
	<c:set var="clocationName6" scope="session" value="C0007" />
	<c:set var="clocationName7" scope="session" value="C0004" />
	<c:set var="clocationName8" scope="session" value="C0015" />	
	<c:set var="clocationName9" scope="session" value="C0016" />
	
		<div id="content">
		<div class="page-break">
			<table class="width_100" height="95%" align="center" border="0" cellPadding="0" cellSpacing="0">
				<tr>
					<td>				
					<table border="0" class="padding-top-10" width="100%" cellpadding="0" cellspacing="0" bgcolor="FFFFFF" bordercolor="" align="center">		
						<tr>
							<td>
							<c:choose>
							<c:when test="${object1.issuerProfile.profileCode == 'EXPRESS'}">
								<c:set var="issuerProfile" value="${object1.issuerProfile}" />
								<%@ include file="/views/finance/invoice/expressLetterhead.jspf" %>
								<c:if test="${object1.checkVATDate =='Y'}">
									<span class=normal><b>VAT Reg. No. : TRN${issuerProfile.taxRegistrationNo}</b></span>
								</c:if>
							</c:when>
							<c:otherwise>
							<c:if test="${object1.location == 'DUBAI' || object1.location == 'MALAYSIA'}">
								<img src="/MARSALINER/img/marsalogo.png">
								<br>
								<c:if test="${object1.invoiceNo.contains('SIGI') && !ccgServiceCheck}">
									<br>
									<span class=normal><b>GST Reg. No.: </b></span>
								</c:if>
								<c:if test="${object1.invoiceNo.contains('SIGI') && ccgServiceCheck}">
									<br>
									<span class=normal><b>GST Reg. No.: </b></span>
								</c:if>
								<c:if test="${object1.checkVATDate =='Y' && !object1.location == 'MALAYSIA'}">
									<br>
									<span class=normal><b>VAT Reg. No. : TRN100441908900003</b></span>
								</c:if>
								
									<c:if test="${object1.location == 'MALAYSIA'}">
									<br>
									<span class=normal><b>SST Reg. No.: B10-2403-32000600</b></span>
								</c:if>
							</c:if>
							<c:if test="${object1.location == 'SINGAPORE'}">
							<img src="/MARSALINER/img/marsalogo.png">
<!-- 								<img src="/MARSALINER/img/gfs_logo_singapore.png"> -->
								<c:if test="${object1.invoiceNo.contains('SIGI') && !ccgServiceCheck}">
									<br>
									<span class=normal><b>GST Reg. No.: </b></span>
								</c:if>
								<c:if test="${object1.invoiceNo.contains('SIGI') && ccgServiceCheck}">
									<br>
									<span class=normal><b>GST Reg. No.: </b></span>
								</c:if>
							</c:if> 	
							<c:if test="${object1.location == 'AMERICA'}">
								<img src="/MARSALINER/img/America_logo.jpg">
							</c:if> 	
							<c:if test="${object1.location == 'INDIA'}">
								<c:if test="${object1.invoiceNo.contains('SIGI') && !ccgServiceCheck}">
									<br>
									<span class=normal><b>GST Reg. No.: </b></span>
								</c:if>
								<c:if test="${object1.invoiceNo.contains('SIGI') && ccgServiceCheck}">
									<br>
									<span class=normal><b>GST Reg. No.: </b></span>
								</c:if>
							</c:if>
							</c:otherwise>
							</c:choose>
							</td>
						</tr>
					</table>
					<c:if test="${object1.checkVATDate =='Y' && (object1.invoiceNo.contains('SIGI') || object1.invoiceNo.contains('GSUGI') || object1.invoiceNo.contains('MAGI') || object1.invoiceNo.contains('GGI'))}">
					<br>
						<font face="arial" size="5"><b> TAX INVOICE</b></font>
					</c:if> 
					<%-- <c:if test="${object1.checkVATDate =='Y'}">
							<font face="arial" size="5"><b> TAX INVOICE</b></font>
						</c:if> --%>
					<c:if test="${object1.checkVATDate =='N' && (object1.invoiceNo.contains('SIGI') || object1.invoiceNo.contains('GSUGI') || object1.invoiceNo.contains('MAGI') || object1.invoiceNo.contains('GGI'))}">
					<br>
						<font size="4" class="padding-top-10" face="arial"><b>INVOICE</b></font>
<!-- 						 <br> -->
<!-- 						<span class=normal><b>GST Reg. No.: </b></span> -->
					</c:if>
					<p>
					<table width=100% align="center" border="0" cellPadding="0" cellSpacing="0">
						<tr>
							<td width=15% height=100%>
								<table width=100% align="left" border="1" height=100%  bordercolor="" cellPadding="0" cellSpacing="0">
									<tr>
										<td valign="top" class="tablespace padding-5p">
											<span class="normal bold">
													 ${object1.mloName} ,<br>
													Address: ${object1.customerAddress} <br><br>	
													Address1: ${object1.customerAddress1} <br><br>								
													Tel No.: ${object1.customerPhoneNo} | Fax No.: ${object1.customerFaxNo}<br>
													Email: ${object1.customerEmail}<br>
													<c:if test="${object1.checkVATDate =='Y'}">
													VAT Reg. No. : ${object1.vatno}
													</c:if>
													
												<!-- companyName, company address, phoneno, fax -->
											</span>
										</td>
									</tr>

										

									</table>
							</td>
							<td width=2% height=100%>
							</td>
							<td width=24% height=100%>
								<table width=100% align="left" border="1" height=100%  bordercolor="" cellPadding="0" cellSpacing="0">
									<tr>
										<c:if test="${object1.invoicesub !='GSU'}">	
										<td valign="top" class="padding-left-5"><span class="normal">
										
										<b>Customer :  ${object1.customerName}</b><br>
											<b>Inv. No :  ${object1.invoiceNo}<br>
											Inv. Date : ${object1.invoiceDate}<br>
											
												 <c:if test="${billofladingobject.chkvoyage==true}">
											<%-- <c:if test="${object1.voyage !=''}"> --%>	
											Voyage : ${object1.voyage}<br>	
											</c:if>										 
											 	
											 	
											 	 <c:if test="${billofladingobject.chkvoyage==true}">	
																					    
										<%-- 	<c:if test="${object1.vesselName !=''}"> --%>	
											 Vessel : ${object1.vesselName}		<br>
											</c:if>	
										   	
										   		<c:if test="${object1.pol !=''}">	
											 Pol : ${object1.pol}	
											</c:if>	
													<c:if test="${object1.pol ==''}">	
											 Pol : -	
											</c:if>	
											<br>
												<c:if test="${object1.pod !=''}">	
											 Pod : ${object1.pod}	
											</c:if>	
											<c:if test="${object1.pod ==''}">	
											 Pod : -
											</c:if>	
												<br>
										   	  <c:if test="${object1.fpod != ''}">	
											 Fpod : ${object1.fpod}	
											</c:if>
											<c:if test="${object1.fpod == ''}">	
											 Fpod : -
											</c:if>
											<br>
												<c:if test="${object1.sailingDate != null}">	
											 Sailing Date : ${object1.sailingDate}	
											</c:if>
											<c:if test="${object1.sailingDate == null}">	
											 Sailing Date : -
											</c:if>	
											<br>
										   	  <c:if test="${object1.bl != ''}">	
											 BL No : ${object1.bl}	
											</c:if>
											<c:if test="${object1.bl == ''}">	
											  BL No : -
											</c:if>	
											<br>
											 <c:if test="${object1.wo_no != null}">	
											 WO No : ${object1.wo_no}	
											</c:if>
												<c:if test="${object1.wo_no == null}">	
											 WO No : -
											</c:if>	
											<br>
											Created Date : ${object1.createdt}	
											<br>
										    Posted Date : ${object1.posteddate}			
											</b>
											<br>
											<c:if test="${object1.produuid != null}">
											<b>UUID:${object1.produuid}</b>
											</c:if>
											
											</span>
											
											<c:if test="${object1.produuid != null}">
														<td width="30%" align="center"><img
															src="/MARSALINER/${object1.qrcodepath}" width="120" height="120"
															alt="QR Code"><br> </td>
													</c:if></td>		
										
										</c:if>	
											<c:if test="${object1.invoicesub =='GSU'}">	
										<td valign="top" class="padding-left-5"><span class="normal">
										
										<b>Customer :  ${object1.customerName}</b><br>
											<b>Inv. No :  ${object1.invoiceNo}<br> 
											Inv. Date : ${object1.invoiceDate}<br> 
											 <c:if test="${object1.bl != ''}">	
											 BL No : ${object1.bl}	
											</c:if>
											<c:if test="${object1.bl == ''}">	
											  BL No : -
											</c:if>	<br> 
													
											
										 
											EX Voyage : ${object1.exvoyage}<br>	
											
											<c:if test="${object1.vesselName !=''}">	
											Loading Vessel : ${object1.vesselName}		<br>
											</c:if>	
											<c:if test="${object1.voyage !=''}">	
											Loading  Voyage : ${object1.loadvoyage}<br>	
											</c:if>
												<c:if test="${object1.sailingDate != null}">	
											 Sailing Date : ${object1.sailingDate}	
											</c:if>
											<c:if test="${object1.sailingDate == null}">	
											 Sailing Date : -
											</c:if>	
											<br>
										 			
											</b></span>
										</td>		
										
										</c:if>			
									</tr>
								</table>
							</td>
						</tr>					
						<tr>
							<td colspan="4" class="padding-top-10">
								<table class="" align="left" border="1"  bordercolor="" cellPadding="0" cellSpacing="0" width=100%>
									<thead>
										<tr class="">
											
												<c:if test="${object1.checkVATDate =='Y'}">
												<th class="width_50" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">Description of Charges</span></th>
												<th class="width_10" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">	VAT ( % )</span></th>
												
													   <th class="width_10" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">	VAT AMT ((${object1.currencyName})</span></th>
												   <th class="width_10" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">	VAT AMT(${object1.companyCurrency})</span></th>
												   	<th class="width_10" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">TC Amount (${object1.currencyName})</span></th>
											<th class="width_10" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">BC Amount (${object1.companyCurrency})</span></th>
									
													</c:if>					
											
										<c:if test="${object1.checkVATDate =='N'}">
										<th class="width_60" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">Description of Charges</span></th>
										<th class="width_20" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">TC Amount (${object1.currencyName})</span></th>
											<th class="width_20" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">BC Amount (${object1.companyCurrency})</span></th>
										</c:if>
													
											
										</tr>
									</thead>
									<tbody>
										<%-- <tr  border="0">
											<td colspan="4" class="width_60" align="left" valign="top" class="tablespace">
													<span class="normal"> ${object1.subject}</span>
											</td>												
										</tr>	 --%>
										
										<c:forEach var="ob" items="${generalInvoiceList.giDtl}"  varStatus="theCount"> 
											
										<c:if test="${theCount.index == 14 || theCount.index == 33}">
        <!-- Output a page break or any other indication to start a new page -->
        </tbody>
        </table>
        </td>
        </tr>
        </table>
        <div class="table-row-break"></div>
        <br>
        <br>
        <table class="" align="left" border="1"  bordercolor="" cellPadding="0" cellSpacing="0" width=100%>
									<%-- <thead>
										<tr class="">
											
												<c:if test="${object1.checkVATDate =='Y'}">
												<th class="width_50" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">Description of Charges</span></th>
												<th class="width_10" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">	VAT ( % )</span></th>
												
													   <th class="width_10" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">	VAT AMT ((${object1.currencyName})</span></th>
												   <th class="width_10" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">	VAT AMT(${object1.companyCurrency})</span></th>
												   	<th class="width_10" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">TC Amount (${object1.currencyName})</span></th>
											<th class="width_10" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">BC Amount (${object1.companyCurrency})</span></th>
									
													</c:if>					
											
										<c:if test="${object1.checkVATDate =='N'}">
										<th class="width_60" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">Description of Charges</span></th>
										<th class="width_20" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">TC Amount (${object1.currencyName})</span></th>
											<th class="width_20" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">BC Amount (${object1.companyCurrency})</span></th>
										</c:if>
													
											
										</tr>
									</thead> --%>
									<tbody>
        </c:if>
        <tr class="description">

									<!-- ADDED BY SUNDAR FOR COASTAL COMMISSION PRINT -->

									<c:if test="${object1.ccFlag == 'true'}">
										<td class="subcolor width_50" height="10" align="left"
											valign="top" style="border-right: 0pt;"><span
											class="normal"> <font class="" face="arial" size="2">${ob.accountHeadName}</font>
												<c:if test="${theCount.count == 1}">
													<b><c:out value="${object1.subject}" /></b>
												</c:if> <br> <font class="" face="arial" size="2">${ob.narration}</font>
										</span><br> <c:choose>
												<c:when test="${empty ob.vesselCode}">
													<font class="" face="arial" size="2"></font>
												</c:when>
												<c:otherwise>
													<font class="" face="arial" size="2"><c:if
															test="${billofladingobject.chkvoyage==true}">
															<b>Vessel:</b> ${ob.vesselName}</c:if> </font>
												</c:otherwise>
											</c:choose> <c:choose>
												<c:when test="${empty ob.voyageCode}">
													<font class="" face="arial" size="2"></font>
												</c:when>
												<c:otherwise>
													<font class="" face="arial" size="2"><c:if
															test="${billofladingobject.chkvoyage==true}">
															<b>Voyage:</b> ${ob.voyageCode}</c:if> </font>
													<br>
												</c:otherwise>
											</c:choose> <c:choose>
												<c:when test="${empty ob.pol}">
													<font class="" face="arial" size="2"></font>
												</c:when>
												<c:otherwise>
													<font class="" face="arial" size="2"> <b>Pol:</b>
														${ob.pol}
													</font>
												</c:otherwise>
											</c:choose> <c:choose>
												<c:when test="${empty ob.pod}">
													<font class="" face="arial" size="2"></font>
												</c:when>
												<c:otherwise>
													<font class="" face="arial" size="2"> <b>Pod:</b>
														${ob.pod}
													</font>
													<br>
												</c:otherwise>
											</c:choose></td>

										<td class="subcolor width_10" height="10" align="left"
											valign="top" style="border-right: 0pt;"><span
											class="normal"> <font class="" face="arial" size="2">${ob.vattype}</font>

										</span></td>

										<td class="subcolor width_10" height="10" align="right"
											nowrap="nowrap" style="border-right: 0pt;"><span
											class="normal"> ${ob.vattcamount} </span></td>
										<td class="subcolor width_10" height="10" align="right"
											nowrap="nowrap" style="border-right: 0pt;"><span
											class="normal"> ${ob.vatbcamount} </span></td>

										<td class="subcolor width_10" height="10" align="right"
											nowrap="nowrap" style="border-right: 0pt;"><span
											class="normal"> <fmt:formatNumber type="number"
													minFractionDigits="2" maxFractionDigits="2"
													value="${ob.tcAmount} " />
										</span></td>
										<td class="subcolor width_10" height="10" align="right"
											nowrap="nowrap" style="border-right: 0pt;"><span
											class="normal"> ${ob.bcAmount} </span></td>
									</c:if>

									<!-- ADDED BY SUNDAR FOR COASTAL COMMISSION PRINT -->

									<c:if test="${object1.checkVATDate =='Y' && object1.ccFlag == 'false'}">
												<td class="subcolor width_50" height="10" align="left" valign="top" style="border-right: 0pt;">
													<%-- <font face="arial" size="2"> Sub Group Code:- ${ob.subGroupCode}  </font><br>
													<font class="bold" face="arial" size="2">${ob.subGroupName}</font><br>									
													<font face="arial" size="2"> Account Code:- ${ob.accountHead}</font><br> --%>
													<span class="normal"> 
													<font class="" face="arial" size="2">${ob.accountHeadName}</font>
															<c:if test="${theCount.count == 1}">
																<b><c:out value="${object1.subject}" /></b>
															</c:if>
													<br><font class="" face="arial" size="2">${ob.narration}</font>
													</span><br>
													
<%-- 													<c:if test="${object1.vesselName ==''}"> --%>
													<c:choose>
													    <c:when test="${empty ob.vesselCode}">
															<font class="" face="arial" size="2"></font>												        
													    </c:when>
													    <c:otherwise>
										
													    
													        <font class="" face="arial" size="2"><c:if test="${billofladingobject.chkvoyage==true}"> <b>Vessel:</b> ${ob.vesselName}</c:if> </font>
													    </c:otherwise>
													</c:choose>	
<%-- 													</c:if> --%>
													
<%-- 													<c:if test="${object1.voyage ==''}">														 --%>
													<c:choose>
													    <c:when test="${empty ob.voyageCode}">
															<font class="" face="arial" size="2"></font>												        
													    </c:when>
													    <c:otherwise>
													        <font class="" face="arial" size="2"><c:if test="${billofladingobject.chkvoyage==true}"> <b>Voyage:</b> ${ob.voyageCode}</c:if> </font><br>
													    </c:otherwise>
													</c:choose>	
<%-- 													</c:if> --%>
													
													<c:if test="${object1.exvoyage ==''}">														
													<c:choose>
													    <c:when test="${empty object1.exvoyage}">
															<font class="" face="arial" size="2"></font>												        
													    </c:when>
													    <c:otherwise>
													        <font class="" face="arial" size="2"> <b>Ex Voyage:</b> ${object1.exvoyage} </font><br>
													    </c:otherwise>
													</c:choose>	
													</c:if>
													</td>
											 	
											 	<td class="subcolor width_10" height="10" align="left" valign="top" style="border-right: 0pt;">
													 
													<span class="normal"> 
													<font class="" face="arial" size="2">${ob.vattype}</font>
														 
													</span> 
													</td>
											 	 
											 		<td class="subcolor width_10" height="10" align="right" nowrap="nowrap" style="border-right: 0pt;">
												<span class="normal"> 
												${ob.vattcamount} 
												</span></td>
												<td class="subcolor width_10" height="10" align="right" nowrap="nowrap" style="border-right: 0pt;"><span class="normal"> 
												${ob.vatbcamount} 
												</span></td>
										
												<td class="subcolor width_10" height="10" align="right" nowrap="nowrap" style="border-right: 0pt;">
												<span class="normal"> 
												<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${ob.tcAmount} " />
												</span></td>
												<td class="subcolor width_10" height="10" align="right" nowrap="nowrap" style="border-right: 0pt;"><span class="normal"> 
												${ob.bcAmount} 
												</span></td>
												</c:if>
												
												<c:if test="${object1.checkVATDate =='N' && object1.ccFlag == 'false'}">
												<td class="subcolor width_60" height="10" align="left" valign="top" style="border-right: 0pt;">
												 
													<span class="normal"> 
													<font class="" face="arial" size="2">${ob.accountHeadName}</font>
															<c:if test="${theCount.count == 1}">
																<b><c:out value="${object1.subject}" /></b>
															</c:if>
													<br><font class="" face="arial" size="2">${ob.narration}</font>
													</span><br>
													
<%-- 													<c:if test="${object1.vesselName ==''}"> --%>
													<c:choose>
													    <c:when test="${empty ob.vesselCode}">
															<font class="" face="arial" size="2"></font>												        
													    </c:when>
													    <c:otherwise>
													        <font class="" face="arial" size="2"> <b>Vessel:</b> ${ob.vesselName} </font>
													    </c:otherwise>
													</c:choose>	
<%-- 													</c:if> --%>
													
<%-- 													<c:if test="${object1.voyage ==''}">														 --%>
													<c:choose>
													    <c:when test="${empty ob.voyageCode}">
															<font class="" face="arial" size="2"></font>												        
													    </c:when>
													    <c:otherwise>
													        <font class="" face="arial" size="2"> <b>Voyage:</b> ${ob.voyageCode} </font><br>
													    </c:otherwise>
													</c:choose>	
<%-- 													</c:if> --%>
													
													<c:if test="${object1.exvoyage ==''}">														
													<c:choose>
													    <c:when test="${empty object1.exvoyage}">
															<font class="" face="arial" size="2"></font>												        
													    </c:when>
													    <c:otherwise>
													        <font class="" face="arial" size="2"> <b>Ex Voyage:</b> ${object1.exvoyage} </font><br>
													    </c:otherwise>
													</c:choose>	
													
											 	 
												
											 	</c:if>
												
 </td>
					
												<td class="subcolor width_20" height="10" align="right" nowrap="nowrap" style="border-right: 0pt;">
												<span class="normal"> 
												<%-- ${ob.tcAmount}  --%>
												<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${ob.tcAmount}" />
												</span></td>
												<td class="subcolor width_20" height="10" align="right" nowrap="nowrap" style="border-right: 0pt;"><span class="normal"> 
												<%-- ${ob.bcAmount}  --%>
												<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${ob.bcAmount}" />
												</span></td>
												</c:if>
											</tr>	
											<tr class="description blank_row">
									            <td bgcolor="#FFFFFF" colspan="" height="10"  style="border-right: 0pt;">&nbsp;</td>
									            <c:if test="${object1.checkVATDate =='Y'}">
									             <td bgcolor="#FFFFFF" colspan="" height="10"  style="border-right: 0pt;">&nbsp;</td>
									               <td bgcolor="#FFFFFF" height="10"  style="border-right: 0pt;">&nbsp;</td>
									            <td bgcolor="#FFFFFF" height="10"  style="border-right: 0pt;">&nbsp;</td>
									            </c:if>
									            <td bgcolor="#FFFFFF" height="10"  style="border-right: 0pt;">&nbsp;</td>
									            <td bgcolor="#FFFFFF" height="10"  style="border-right: 0pt;">&nbsp;</td>
									    	</tr>									
										</c:forEach>									
											<tr class="description">
											 <c:if test="${object1.checkVATDate =='Y'}">
												<td class="width_50 normal" height="50" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
												
												  
												   	 <td class="width_10 normal" height="50" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
												   
												   <td class="width_10 normal" height="50" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
												<td class="width_10 normal" height="50" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>	
											
									          
									            <td class="width_10 normal" height="50" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
												<td class="width_10 normal" height="50" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>	
											  </c:if>
											  <c:if test="${object1.checkVATDate =='N'}">
												<td class="width_60 normal" height="50" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
												 
									            <td class="width_20 normal" height="50" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
												<td class="width_20 normal" height="50" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>	
											  </c:if>
												</tr> 

										<c:if
											test="${object1.invoiceNo.contains('SIGI')}">
<%-- 											<c:if test="${'Y' != object1.sector}"> --%>
												<tr height=10>
													<td class="width_60" align=left class="width_70" valign=top><span
														class=normal><b>Zero Rated GST@ 0%</b></span></td>

													<td class="width_20" class="width_15" align=right
														valign=top
														style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span
														class=normal><b> 0 <%-- <fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
												 ${totalBC} --%>
														</b></span></td>
													<td class="width_60" align=right valign=top><span
														class=normal><b> 0 <%-- <fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
												 ${totalTC} --%>
														</b></span></td>
												</tr>
<!-- 												<tr height=10> -->
<!-- 													<td class="width_70" align=left class="width_70" valign=top><span -->
<!-- 														class=normal><b>Total After GST</b></span></td> -->
<!-- 													<td class="width_15" class="width_15" align=right -->
<!-- 														valign=top -->
<!-- 														style="border-bottom-width: 1px; border-left-width: 0px; border-top-width: 1px; border-right-width: 0px;"><span -->
<%-- 														class=normal><b> ${object1.strTotalUSD + object1.sTaxAmountUsd + object1.sbcTaxAmountUsd + object1.kkcTaxAmountUsd} --%>
<%-- 																<fmt:formatNumber type="number" minFractionDigits="2" --%>
<%-- 																	maxFractionDigits="2" value="0" /> --%>
<%-- 																<fmt:formatNumber var="totalBC" type="number" value="${totalBCAmt}" />
<%-- 											 ${totalBC} --%> 
<!-- 														</b></span></td> -->
<!-- 													<td class="width_70" align=right valign=top><span -->
<!-- 														class=normal><b> -->
<%-- 																 ${object1.strTotalAED + object1.sTaxAmount + object1.sbcTaxAmount + object1.kkcTaxAmount}  --%>
<%-- 																<fmt:formatNumber type="number" minFractionDigits="2" --%>
<%-- 																	maxFractionDigits="2" value="0" /> --%>
<%-- 																<fmt:formatNumber var="totalTC" type="number" value="${totalTCAmt}" />
<%-- 											 ${totalTC} --%> 
<!-- 														</b></span></td> -->

<!-- 												</tr> -->
<%-- 											</c:if> --%>
										</c:if>
										
										 <c:if test="${object1.checkVATDate =='Y'}">
										 <tr>
												<td class="width_50" align="left" valign="top">
													<span class="normal"><b>Exchange Rate: ${object1.exchangeRate}</b></span>
													<span class="normal" style="float:right; padding-right:10px;"><b>Total</b></span>												
												</td>
												
												 <td class="width_10" align="left" valign="top">													 												
												</td>
												<td class="width_10" align="right">
													<span class="normal"><b><!-- total TC Amount -->
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totvattcamount}" />
													</b></span>
												</td>
												<td class="width_10" align="right">
													<span class="normal"> <b> <!-- total BC Amount (USD) -->  
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totvatbcamount}" />
													</b></span></td>
												
												<td class="width_10" align="right">
													<span class="normal"><b><!-- total TC Amount -->
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalTCamount1}"/>
													</b></span>
												</td>
												<td class="width_10" align="right">
													<span class="normal"> <b> <!-- total BC Amount (USD) -->  
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalBCamount1}" />
													</b></span></td>
													</tr>
													
													<tr>
												<td class="width_50" align="left" valign="top">
													<span class="normal"><b>  Total VAT</b></span>
												 											
												</td>
												
												 <td class="width_10" align="left" valign="top">													 												
												</td>
												<td class="width_10" align="right">
													<span class="normal"><b><!-- total TC Amount -->
												 </b></span>
												</td>
												<td class="width_10" align="right">
													<span class="normal"> <b> <!-- total BC Amount (USD) -->  
													 </b></span></td>
												
												<td class="width_10" align="right">
													<span class="normal"><b><!-- total TC Amount -->
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totvattcamount}" />
													</b></span>
												</td>
												<td class="width_10" align="right">
													<span class="normal"> <b> <!-- total BC Amount (USD) -->  
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totvatbcamount}" />
													</b></span></td>
													</tr>
													<tr>
												<td class="width_50" align="left" valign="top">
													<span class="normal"><b>  Total Amount</b></span>
												 											
												</td>
												
												 <td class="width_10" align="left" valign="top">													 												
												</td>
												<td class="width_10" align="right">
													<span class="normal"><b><!-- total TC Amount -->
												 </b></span>
												</td>
												<td class="width_10" align="right">
													<span class="normal"> <b> <!-- total BC Amount (USD) -->  
													 </b></span></td>
												
												<td class="width_10" align="right">
													<span class="normal"><b><!-- total TC Amount -->
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalTCamount}" />
													</b></span>
												</td>
												<td class="width_10" align="right">
													<span class="normal"> <b> <!-- total BC Amount (USD) -->  
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalBCamount}" />
													</b></span></td>
													</tr>
													 </c:if>


								<c:if test="${object1.location == 'MALAYSIA'}">
									<tr >
										<td class="width_60" align="left" valign="top"><span
											class="normal"><b>${object1.vattypeNew}</b></span></td>

										<td class="width_20" align="right"><span class="normal"><b>
													<!-- total TC Amount --> <fmt:formatNumber type="number"
														minFractionDigits="2" maxFractionDigits="2"
														value="${object1.totvattcamount}" />
											</b></span></td>
										<td class="width_20" align="right"><span class="normal">
												<b> <!-- total BC Amount (USD) --> <fmt:formatNumber
														type="number" minFractionDigits="2" maxFractionDigits="2"
														value="${object1.totvatbcamount}" />
											</b>
										</span></td>
									</tr>
								</c:if>



								<c:if test="${object1.checkVATDate =='N'}">
													  <tr>
												<td class="width_60" align="left" valign="top">
													<span class="normal"><b>Exchange Rate1: ${object1.exchangeRate}</b></span>
													<span class="normal" style="float:right; padding-right:10px;"><b>Total</b></span>												
												</td>
											 
												<td class="width_20" align="right">
													<span class="normal"><b><!-- total TC Amount -->
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalTCamount}" />
													</b></span>
												</td>
												<td class="width_20" align="right">
													<span class="normal"> <b> <!-- total BC Amount (USD) -->  
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalBCamount}" />
													</b></span></td>
													</tr>
													 </c:if>
											
										</tbody>	
										</table>		
							</td>
						</tr>
						
					</table>
					</td>
				</tr>
		 <tr><!-- Fetch TC Amount and BC Amount (USD) in words --> 
					<td align="left" class="tablespace"> 
						<span class="normal"><b>E and O.E.</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;<b><c:if test="${object1.invoiceNo.contains('MAGI')}">For MARSALINER SHIPPING (M) SDN BHD</c:if><c:if test="${object1.invoiceNo.contains('GGI')}">For MARSALINER OCEAN SHIPPING LLC</c:if>
						<c:if test="${object1.invoiceNo.contains('SIGI')}">For MARSALINER SHIPPING Pte Ltd</c:if><b></b><br>
						${object1.totalTCAmountInWords} <br>
						${object1.totalBCAmountInWords}	&nbsp;&nbsp;&nbsp;&nbsp;	&nbsp;&nbsp;&nbsp;&nbsp;	&nbsp;&nbsp;&nbsp;&nbsp;
												&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						
												&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
																		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
																		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						
	&nbsp;&nbsp;&nbsp;&nbsp;${object1.invoiceCreatedUser} </span> </td>
						</td></tr>
						
						
						
						
		
					<c:if
											test="${sigiinv==true}">
					
					<tr>
					<td align="left" class="tablespace"> 
						<span class="normal"><b><br>Net receipt as per invoice amount, all bank charges to be borne by the payer.</b>
												</td></tr>
						
					
					</c:if>


				<tr>
					<c:if
						test="${!(payerForIndia ==  clocationName2 || payerForIndia =='C0028') && object1.location != 'MALAYSIA' && !object1.invoiceNo.contains('MAGI')}">
						<td class="padding-top-10"><span class="normal"> <b><u>BANK
										DETAILS</u> : IBAN is mandatory while remitting in UAE</b></span> <BR></td>
					</c:if>
					<c:if
						test="${(payerForIndia ==  clocationName2 || payerForIndia =='C0028') && object1.location != 'MALAYSIA' && !object1.invoiceNo.contains('MAGI')}">
						<td class="padding-top-10"><span class="normal"> <b><u>BANK
										DETAILS</u> :</b></span> <BR></td>
					</c:if>
				</tr>


				<tr>
					<td class="padding-top-10" valign="top">
					<c:choose>
					<c:when test="${object1.issuerProfile.profileCode == 'EXPRESS'}">
						<c:set var="issuerProfile" value="${object1.issuerProfile}" />
						<%@ include file="/views/finance/invoice/expressIssuerBankDetails.jspf" %>
					</c:when>
					<c:otherwise>
					
					<table border=0 cellPadding=0 cellSpacing=0 class="width_100"
									style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">
									<tr>
										<td>
											<table align=left border=1 cellPadding=0 cellSpacing=0
												class="width_100" height=100% style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">									
										
										
										<br>
												<c:choose>
										<c:when test="${payerForIndia ==  clocationName1}">
												</c:when>
												<c:when test="${payerForIndia ==  clocationName6}">
												</c:when>
												
												 <c:when test="${payerForIndia ==  clocationName9}">
												              <table align=left border=1 cellPadding=0 cellSpacing=0 class="width_100" height=100%
											style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">

																								<!--DUBAI BANK -->

													<!-- <table> -->
													<tr>
															<th class="normal" width="30%"><b>Beneficiary
																	Name</b></th>

															<th class="normal" width="40%"><b>Marsa Ocean
																	Shipping LLC</b></th>

															<c:if test="${agent}">
																<th class="normal" width="30%" rowspan="9"
																	style="vertical-align: top; padding: 18px; text-align: left; line-height: 1.7;">

																	<div style="font-weight: bold; margin-bottom: 12px;">
																		Invoice Issued by</div>

																	<div style="margin-bottom: 6px;">EMINENT SHIPPING
																		SERVICES LLP (MUN)</div>

																	<div style="margin-bottom: 6px;">As Agents</div>

																	<div>For Marsa Liner Shipping LLC, Dubai</div>

																</th>
															</c:if>
														</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;Bank Name</td>
														<td class="normal" height="10">&nbsp;&nbsp;EMIRATES NBD</td>
														
													</tr>		
												
													<tr>
														<td class="normal">&nbsp;&nbsp;Swift Code</td>
														<td class="normal" height="10">&nbsp;&nbsp;EBILAEAD</td>
														
													</tr>
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For AED Remittance:</b></td>
																
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;AED Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp;1015810767501</td>
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (AED A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE240260001015810767501</td>
														
															
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For USD Remittance:</b></td>
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;USD Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp; 1025810767502</td>

													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (USD A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE320260001025810767502</td>

													</tr>
												</table>	
															</c:when> 
												
												<c:when test="${payerForIndia ==  clocationName7 || payerForIndia =='C0029' || object1.location == 'MALAYSIA' && object1.invoiceNo.contains('MAGI')}">

<!--                                          MALAYSIA BANK -->
	
	<tr>
    													<table align=left border=1 cellPadding=0 cellSpacing=0 class="width_100" height=100%
											style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">

																								<!--DUBAI BANK -->

													<!-- <table> -->
													<tr>
															<th class="normal" width="30%"><b>Beneficiary
																	Name</b></th>

															<th class="normal" width="40%"><b>Marsa Ocean
																	Shipping LLC</b></th>

															<c:if test="${agent}">
																<th class="normal" width="30%" rowspan="9"
																	style="vertical-align: top; padding: 18px; text-align: left; line-height: 1.7;">

																	<div style="font-weight: bold; margin-bottom: 12px;">
																		Invoice Issued by</div>

																	<div style="margin-bottom: 6px;">EMINENT SHIPPING
																		SERVICES LLP (MUN)</div>

																	<div style="margin-bottom: 6px;">As Agents</div>

																	<div>For Marsa Liner Shipping LLC, Dubai</div>

																</th>
															</c:if>
														</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;Bank Name</td>
														<td class="normal" height="10">&nbsp;&nbsp;EMIRATES NBD</td>
														
													</tr>		
												
													<tr>
														<td class="normal">&nbsp;&nbsp;Swift Code</td>
														<td class="normal" height="10">&nbsp;&nbsp;EBILAEAD</td>
														
													</tr>
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For AED Remittance:</b></td>
																
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;AED Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp;1015810767501</td>
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (AED A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE240260001015810767501</td>
														
															
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For USD Remittance:</b></td>
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;USD Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp; 1025810767502</td>

													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (USD A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE320260001025810767502</td>

													</tr>
												</table>	
  														
												</c:when>
				<c:when test="${object1.currencyName =='EUR'}">
															</c:when>
												
												
												<c:when test="${(payerForIndia ==  clocationName2 || payerForIndia =='C0028') && object1.location != 'MALAYSIA' && !object1.invoiceNo.contains('MAGI')}">
<!-- 												 SINGAPORE BANK -->

<tr>
    													<table align=left border=1 cellPadding=0 cellSpacing=0 class="width_100" height=100%
											style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">

																								<!--DUBAI BANK -->

													<!-- <table> -->
													<tr>
															<th class="normal" width="30%"><b>Beneficiary
																	Name</b></th>

															<th class="normal" width="40%"><b>Marsa Ocean
																	Shipping LLC</b></th>

															<c:if test="${agent}">
																<th class="normal" width="30%" rowspan="9"
																	style="vertical-align: top; padding: 18px; text-align: left; line-height: 1.7;">

																	<div style="font-weight: bold; margin-bottom: 12px;">
																		Invoice Issued by</div>

																	<div style="margin-bottom: 6px;">EMINENT SHIPPING
																		SERVICES LLP (MUN)</div>

																	<div style="margin-bottom: 6px;">As Agents</div>

																	<div>For Marsa Liner Shipping LLC, Dubai</div>

																</th>
															</c:if>
														</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;Bank Name</td>
														<td class="normal" height="10">&nbsp;&nbsp;EMIRATES NBD</td>
														
													</tr>		
												
													<tr>
														<td class="normal">&nbsp;&nbsp;Swift Code</td>
														<td class="normal" height="10">&nbsp;&nbsp;EBILAEAD</td>
														
													</tr>
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For AED Remittance:</b></td>
																
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;AED Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp;1015810767501</td>
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (AED A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE240260001015810767501</td>
														
															
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For USD Remittance:</b></td>
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;USD Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp; 1025810767502</td>

													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (USD A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE320260001025810767502</td>

													</tr>
												</table>	
  														
																									
												</c:when>
				 	
						<c:when test="${payerForIndia== clocationName}">
						
<!-- 						DUBAI BANK -->

<!-- 						DUBAI BANK -->
						<c:choose>
  							<c:when test="${object1.location == 'MALAYSIA' && object1.invoiceNo.contains('MAGI') }">
    								<table align=left border=1 cellPadding=0 cellSpacing=0 class="width_100" height=100%
											style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">

																								<!--DUBAI BANK -->

													<!-- <table> -->
													<tr>
															<th class="normal" width="30%"><b>Beneficiary
																	Name</b></th>

															<th class="normal" width="40%"><b>Marsa Ocean
																	Shipping LLC</b></th>

															<c:if test="${agent}">
																<th class="normal" width="30%" rowspan="9"
																	style="vertical-align: top; padding: 18px; text-align: left; line-height: 1.7;">

																	<div style="font-weight: bold; margin-bottom: 12px;">
																		Invoice Issued by</div>

																	<div style="margin-bottom: 6px;">EMINENT SHIPPING
																		SERVICES LLP (MUN)</div>

																	<div style="margin-bottom: 6px;">As Agents</div>

																	<div>For Marsa Liner Shipping LLC, Dubai</div>

																</th>
															</c:if>
														</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;Bank Name</td>
														<td class="normal" height="10">&nbsp;&nbsp;EMIRATES NBD</td>
														
													</tr>		
												
													<tr>
														<td class="normal">&nbsp;&nbsp;Swift Code</td>
														<td class="normal" height="10">&nbsp;&nbsp;EBILAEAD</td>
														
													</tr>
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For AED Remittance:</b></td>
																
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;AED Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp;1015810767501</td>
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (AED A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE240260001015810767501</td>
														
															
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For USD Remittance:</b></td>
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;USD Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp; 1025810767502</td>

													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (USD A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE320260001025810767502</td>

													</tr>
												</table>	
  							</c:when>
  							
  							
							<c:otherwise>
    							<table align=left border=1 cellPadding=0 cellSpacing=0
											class="width_100" height=100%
											style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">

																								<!--DUBAI BANK -->

													<!-- <table> -->
													<tr>
															<th class="normal" width="30%"><b>Beneficiary
																	Name</b></th>

															<th class="normal" width="40%"><b>Marsa Ocean
																	Shipping LLC</b></th>

															<c:if test="${agent}">
																<th class="normal" width="30%" rowspan="9"
																	style="vertical-align: top; padding: 18px; text-align: left; line-height: 1.7;">

																	<div style="font-weight: bold; margin-bottom: 12px;">
																		Invoice Issued by</div>

																	<div style="margin-bottom: 6px;">EMINENT SHIPPING
																		SERVICES LLP (MUN)</div>

																	<div style="margin-bottom: 6px;">As Agents</div>

																	<div>For Marsa Liner Shipping LLC, Dubai</div>

																</th>
															</c:if>
														</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;Bank Name</td>
														<td class="normal" height="10">&nbsp;&nbsp;EMIRATES NBD</td>
														
													</tr>		
												    <!-- <tr> -->
													<!-- <td class="normal">&nbsp;&nbsp;Branch Name</td> -->
													<!-- <td class="normal" height="10">&nbsp;&nbsp;Sheikh Zayed Road Branch</td> -->
													<!-- <td class="normal" height="10">&nbsp;&nbsp;Head Office</td> -->
													<!-- </tr> -->
													<tr>
														<td class="normal">&nbsp;&nbsp;Swift Code</td>
														<td class="normal" height="10">&nbsp;&nbsp;EBILAEAD</td>
														
													</tr>
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For AED Remittance:</b></td>
																
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;AED Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp;1015810767501</td>
														
														<!-- <td class="normal" height="10"">&nbsp;&nbsp;</td> -->
<!-- 														<td class="normal" height="10"">&nbsp;&nbsp;</td>
 -->
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (AED A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE240260001015810767501</td>
														
														<!-- <td class="normal" height="10">&nbsp;&nbsp;</td> -->
<!-- 														<td class="normal" height="10">&nbsp;&nbsp;</td>
 -->														
															

													</tr>
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For USD Remittance:</b></td>
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;USD Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp; 1025810767502</td>
														
														<!-- <td class="normal" height="10">&nbsp;&nbsp;</td> -->
<!-- 														<td class="normal" height="10">&nbsp;&nbsp;</td>
 -->
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (USD A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE320260001025810767502</td>
														
														<!-- <td class="normal" height="10">&nbsp;&nbsp;</td> -->
<!-- 														<td class="normal" height="10">&nbsp;&nbsp;</td>
 -->
													</tr>



										</table>
  							</c:otherwise>
						</c:choose>
						
                                                     	

								  </c:when>  
											
							 		<c:when test="${payerForIndia== clocationName8}">
													  <c:if test="${object1.mloName=='HYUNDAI MERCHANT MARINE CO., LTD'}">
													  <c:if test="${locationName == object1.location}">
												 	</c:if>  
												 	 <c:if test="${locationName1 == object1.location}">
													 
													 
													 
													
<!-- 						DUBAI BANK -->

                                 <table align=left border=1 cellPadding=0 cellSpacing=0 class="width_100" height=100%
											style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">

																								<!--DUBAI BANK -->

													<!-- <table> -->
													<tr>
															<th class="normal" width="30%"><b>Beneficiary
																	Name</b></th>

															<th class="normal" width="40%"><b>Marsa Ocean
																	Shipping LLC</b></th>

															<c:if test="${agent}">
																<th class="normal" width="30%" rowspan="9"
																	style="vertical-align: top; padding: 18px; text-align: left; line-height: 1.7;">

																	<div style="font-weight: bold; margin-bottom: 12px;">
																		Invoice Issued by</div>

																	<div style="margin-bottom: 6px;">EMINENT SHIPPING
																		SERVICES LLP (MUN)</div>

																	<div style="margin-bottom: 6px;">As Agents</div>

																	<div>For Marsa Liner Shipping LLC, Dubai</div>

																</th>
															</c:if>
														</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;Bank Name</td>
														<td class="normal" height="10">&nbsp;&nbsp;EMIRATES NBD</td>
														
													</tr>		
												
													<tr>
														<td class="normal">&nbsp;&nbsp;Swift Code</td>
														<td class="normal" height="10">&nbsp;&nbsp;EBILAEAD</td>
														
													</tr>
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For AED Remittance:</b></td>
																
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;AED Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp;1015810767501</td>
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (AED A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE240260001015810767501</td>
														
															
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For USD Remittance:</b></td>
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;USD Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp; 1025810767502</td>

													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (USD A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE320260001025810767502</td>

													</tr>
												</table>	
														</c:if>
													</c:if>  
													
													<tr>
													 <c:if test="${object1.mloName !='HYUNDAI MERCHANT MARINE CO., LTD'}">
														
														<c:if test="${locationName2 == object1.location}">

														</c:if>
														<c:if test="${locationName3 == object1.location}">

														</c:if>
														  </c:if>
													</tr>
                                                   
												</c:when>
											 
												<c:otherwise>
													<tr>
															
														<c:if test="${locationName == object1.locationName}">
								
							
							
<!-- 						DUBAI BANK -->

                                                   <table align=left border=1 cellPadding=0 cellSpacing=0 class="width_100" height=100%
											style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">

																								<!--DUBAI BANK -->

													<!-- <table> -->
													<tr>
															<th class="normal" width="30%"><b>Beneficiary
																	Name</b></th>

															<th class="normal" width="40%"><b>Marsa Ocean
																	Shipping LLC</b></th>

															<c:if test="${agent}">
																<th class="normal" width="30%" rowspan="9"
																	style="vertical-align: top; padding: 18px; text-align: left; line-height: 1.7;">

																	<div style="font-weight: bold; margin-bottom: 12px;">
																		Invoice Issued by</div>

																	<div style="margin-bottom: 6px;">EMINENT SHIPPING
																		SERVICES LLP (MUN)</div>

																	<div style="margin-bottom: 6px;">As Agents</div>

																	<div>For Marsa Liner Shipping LLC, Dubai</div>

																</th>
															</c:if>
														</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;Bank Name</td>
														<td class="normal" height="10">&nbsp;&nbsp;EMIRATES NBD</td>
														
													</tr>		
												
													<tr>
														<td class="normal">&nbsp;&nbsp;Swift Code</td>
														<td class="normal" height="10">&nbsp;&nbsp;EBILAEAD</td>
														
													</tr>
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For AED Remittance:</b></td>
																
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;AED Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp;1015810767501</td>
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (AED A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE240260001015810767501</td>
														
															
													<tr>
														<td class="normal" bgcolor="grey">&nbsp;&nbsp;<b>For USD Remittance:</b></td>
														<td></td>
														
														
													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;USD Account Number</td>
														<td class="normal" height="10">&nbsp;&nbsp; 1025810767502</td>

													</tr>
													<tr>
														<td class="normal">&nbsp;&nbsp;IBAN Number (USD A/c)</td>
														<td class="normal" height="10">&nbsp;&nbsp;AE320260001025810767502</td>

													</tr>
												</table>	
													 </c:if> 
												</c:otherwise>
												</c:choose>
	

	
											</table>
										</td>
										<td border=0 cellPadding=2 cellSpacing=0  class="width_10">
										</td>
									
									</tr>
								</table>
					<!-- Detail table - ends -->
					</c:otherwise>
					</c:choose>
						
					</td>
				</tr>
				<tr>
				   
	            	<td style="width: 90%;text-align: right"><!-- Page 
	            	<span style="font-weight: bold">1</span> of <span style="font-size: 16px; font-weight: bold">2</span> 	           -->  	</td>
				</tr>
				
				
			</table>
			
 			 <br>
			 <table id="footer" border=0 bordercolor="" cellspacing="0" cellpadding="2" align="center">										
					<tr>
				
				<td class="" colspan="10" align="center"><span class=footer-text> Office 1810, 18th Floor, The Citadel Tower, Marasi Drive, Business Bay, Dubai, United Arab Emirates</span></td>
				</tr>
				<tr>
					<td colspan="10" align="center">
						<span class=footer-text><b>Tel.:</b> +971 4 834 6896</span>
						<span class=footer-text><b>FAX:</b> ${object1.companyFaxNo}</span>
						<span class=footer-text><b>e-mail:</b> ${Email}</span>
					</td>
				</tr>
			</table>
			</div>
<!-- 			  <br><br><br><br><br><br> <br><br><br><br><br><br> -->
			 <div class="page-break">
			 
			 	<c:if test="${object1.blRelated == 'Y'}">
			 <table width="100%">
			 	<tr>
					<td class="" colspan="10" align="center">
						<c:if test="${object1.blRelated == 'Y' && object1.invoiceNo.contains('GGI')}">
						 <table border="1" width="90%" cellpadding="0" cellspacing="0" bgcolor="FFFFFF" bordercolor="#cccccc" align="center">
						  <tr>
						   <td class="gridheadercell" colspan="12">CONTAINERS DETAILS</td>
						  </tr>
						 	<tr>
								<td class="gridheadercell">S.No</td>
								<td class="gridheadercell">Voyage</td>
								<td class="gridheadercell">CUST.</td>
								<td class="gridheadercell">POL</td>
								<td class="gridheadercell">POD</td>
<!-- 								<td class="gridheadercell">POD</td> -->
								
								<td class="gridheadercell">TYPE</td>
								<td class="gridheadercell">CONTAINER_NO</td>
								<td class="gridheadercell">SLOT_SIZE</td>
					
								<td class="gridheadercell">WEIGHT</td>
								<td class="gridheadercell">IMCO</td>
					
								<td class="gridheadercell">REFER</td>
								<td class="gridheadercell">Remarks</td>
							</tr>
						  <c:set var="index" value="0"></c:set>  
						  <c:forEach var="slotmessageList" items="${generalInvoiceList.slotMsgContainerList}" varStatus="theCount">
							  <tr>
								<td class="tablespace"><span class=normal>${theCount.count}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.voyage}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.mloname}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.pol}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.pod}</span></td>
				
								<td class="tablespace"><span class=normal>${slotmessageList.containerType}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.containerNO}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.slotsize}</span></td>
				
								<td class="tablespace"><span class=normal>${slotmessageList.weight}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.imco}</span></td>
				
								<td class="tablespace"><span class=normal>${slotmessageList.refer}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.remarks}</span></td>
							</tr>
						  </c:forEach>
						 </table><!-- <br><br><br><br><br><br> <br><br><br><br><br><br> -->
					 </c:if> 
					 
					 
					 <c:if test="${object1.blRelated == 'Y' && object1.invoiceNo.contains('SIGI')}">
					 
					 <table border="1" class="width_95" cellpadding="0" cellspacing="0"
		bgcolor="FFFFFF" bordercolor="#cccccc" align=center height="90%">
		<tr>
			<td rowspan=3 colspan=4><span class="blprint">Shipper</span><br>
 				<br> <span class="normal">${billofladingobject.shipper1}</span></td>
			<td colspan=4 class="tablespace"><span
				style="font-size: 12px; font-weight: bold">SERVICE BILL OF
					LADING</span></td>
		</tr>
		<tr>

			<td colspan="2" class="tablespace" width="13%"><span
				class="blprint">Country of Origin</span><br><span class="normal">${billofladingobject.place}</span></td>
			<td colspan="2" class="tablespace"><span class="blprint">Bill
					of lading No</span><br> <span class="normal">${billofladingobject.billNo}</span></td>
		</tr>
		<tr>
			<td colspan=3 rowspan=2 class="tablespace"><span class="blprint">F/Agent
					Name &amp; Ref</span><br> &nbsp;<span class="normal">${billofladingobject.agent}</span></td>
			<td colspan=1 rowspan=2 class="tablespace"><span class="blprint">Shipper's
					Ref.</span><br> &nbsp;<span class="normal">${billofladingobject.shipper1}</span></td>
		</tr>
		<tr>
			<td rowspan=2 colspan=4 class="tablespace"><span class="blprint">Consignee(if
					"To Order" so indicate)</span><br>
					<span class="normal">${billofladingobject.mloName}</span><br>
					<span class="normal">${billofladingobject.consigneeMloAddrsDtl}</span></td>

		</tr>
 		<tr>
			<td rowspan=2 colspan=4 align="center">
			<c:choose>
				<c:when test="${payerForIndia ==  clocationName6}">
				</c:when><c:otherwise>
			<c:if
					test="${locationName == object1.locationName}">
					<img src="/MARSALINER/img/marsalogo.png">
				</c:if> <c:if test="${locationName1 == object1.locationName}">
					<img src="/MARSALINER/img/marsalogo.png">
				</c:if> <c:if test="${locationName2 == object1.locationName}">
					<img src="/MARSALINER/img/America_logo.jpg">
				</c:if> <c:if test="${locationName3 == object1.locationName}">
				</c:if> </c:otherwise> </c:choose><br> &nbsp;<span class="normal">${object1.companyAddress}<br>
					Tel.:${object1.companyPhoneNo}&nbsp;FAX:${object1.companyFaxNo} &nbsp;
			</span></td>

		</tr>
		<tr>
			<td rowspan=2 colspan=4 class="tablespace"><span class="blprint">NotifyParty</span><br>
				<br> &nbsp;<span class="normal">${billofladingobject.notify}</span></td>

		</tr>
		<tr>
			<td colspan=4>&nbsp;</td>

		</tr>
		<tr>
			<td colspan=3 class="tablespace"><span class="blprint">Place
					of Receipt</span><br> &nbsp;<span
				class="normal">${billofladingobject.pol}</span></td>
			<td colspan=1 class="tablespace" width="211"><span
				class="blprint">Port of Loading </span><br> &nbsp;<span
				class="normal">${billofladingobject.pol}</span></td>
			<td colspan=2 class="tablespace" width="157"><span
				class="blprint">Pre Carriage by:</span><br> &nbsp;<span
				class="normal">${billofladingobject.carriage}</span></td>
			<td colspan=2 class="tablespace"><span class="blprint">Freight
					to be paid at:</span><br> &nbsp;<span class="normal">${billofladingobject.recept}</span></td>
		</tr>
		<tr>
			<td colspan=3 class="tablespace"><span class="blprint">Vessel & Voyage</span><br>
				<span class="normal">
					${billofladingobject.vessel}</span><br>
				<span class="blprint">,</span>
				<span class="normal">
					${billofladingobject.voyage}</span><br>
								</td>
			
			<td colspan=1 class="tablespace" width="211"><span
				class="blprint">Port of Discharge</span><br> &nbsp;<span
				class="normal">${billofladingobject.fpod}</span></td>
			<td colspan=2 class="tablespace" width="157"><span
				class="blprint">Place of Delivery</span><br> &nbsp;<span
				class="normal">${billofladingobject.fpod}</span></td>

			<td colspan=1 class="tablespace" width="157"><span
				class="blprint">Sailing Date </span><br> &nbsp;<span
				class="normal">${billofladingobject.sailDate}</span></td>
			<td colspan=1 class="tablespace"><span class="blprint">No.
					of Bills of lading</span><br> &nbsp;<span class="normal">${billofladingobject.nobillofladding}</span></td>
		</tr>
		<tr style="height: 3%">
			<td colspan=2 class="tablespace" align="center"><span
				class="blprint">Marks&amp;Numbers</span>&nbsp;</td>
			<td colspan=1 class="tablespace" align="center"><span
				class="blprint">No.of Pkgs. or Shipping</span>&nbsp;</td>
			<td colspan=3 class="tablespace" align="center"><span
				class="blprint">Description of Goods &amp; Pkgs.</span> &nbsp;</td>
			<td colspan=1 class="tablespace" align="center"><span
				class="blprint">Gross Weight</span> &nbsp;</td>
			<td colspan=1 class="tablespace" align="center"><span
				class="blprint">Measurement</span> &nbsp;</td>
		</tr>
		<tr height="18%">
			<td colspan=2 rowspan=2 align="center"><span class="normal">${billofladingobject.marksandnumbers}</span></td>
			<td colspan=1 align="center"><span class="normal">${billofladingobject.noofpackers}</span></td>
			<td colspan=3 align="center">
			<span class="blprint1">SHIPPER OWN CONTAINERS STC, SHIPPER LOAD COUNT AND SEALED</span><br>
				<span class="normal">${billofladingobject.descofgoods}</span>
				<span class="blprint1">(CONTAINER LIST AS PER ATTACHED)</span>
				<br>
					&nbsp;
			</td>
			<td colspan=1 rowspan=2 align="center"><span class="normal">${billofladingobject.grossweight}</span><br>
				&nbsp;</td>
			<td colspan=1 rowspan=2 align="center"><span class="normal">${billofladingobject.mesurement}</span><br>
				&nbsp;</td>
		</tr>
		<tr>

			<td colspan=1 class="tablespace"><span class="normal">Total:
					&nbsp;<br> &nbsp;&nbsp;&nbsp;${billofladingobject.tempControl}
			</span></td>
			<%-- <td colspan=3 class="tablespace"><span class="normal">Temperature
					control Instructions:${billofladingobject.tempControl}</span></td> --%>

		</tr>
		<tr>
			<td colspan=4 width="60%">
				<table border=0 cellspacing="5">
					<tr>
						<td><span class="blprint1"> The term 'carriage by sea'
								by definition being transport goods, merchandise or their
								packing inclusive of containers and any type between one port
								and another port, the carrier is not and shall not be
								responsible for <br> <br> a) Any damage occasioned to
								the goods arising out of or in relation to the loading of
								containers on or of the vessel and/or<br> <br> b) Any
								damage containers before the loading and after the unloading of
								the said containers from the vessel;<br> <br> c) Any
								damage caused to containers on board the vessel by other
								containers in the course of loading or unloading of those other
								containers on board the vessel by stevedores;and/or<br> <br>
								d) Any damage caused to containers prior to the loading and
								subsequent to the unloading of other containers arising out of
								the vessels ancillary equipment(or any part there of)coming into
								contact with the said containers lying on the quayside should <br>
								<br> e) Any mis-information on the Import General Manifest
								and re-export of import containers and where appropriate to
								fumish guarantees to the carrier's agent if these are breached.
						</span></td>
					</tr>
				</table>
			</td>
			<td colspan=4 style="text-align: justify">
				<table border=0 cellspacing="10">
					<tr>
						<td><span class="blprint1" style="text-align: justify">
								RECEIVED on board vessel at port of receipt named herein the
								container as enumerated below apparent good order and condition
								unless otherwise stated (weight,measure,brand contents,quality
								and value unknown).to be transported as provided herein for
								delivery alongside at mentioned port of discharge (for as near
								to as the vessel may safety get)subject always to the
								exceptions,limitations condition and liberties mentioned on this
								and the reverse side here of ,which are mutually agreed upon by
								acceptance of this Bill of Lading in witness where of the stated
								number of original Bill of Lading all of this tenor and date
								have been signed,one of which being accomplished the other(s) to
								stand void. <br> <br> Place and date of issue<u>&nbsp;&nbsp;&nbsp;&nbsp;DUBAI&nbsp;&nbsp;&nbsp;&nbsp;</U>
								<br> Signed on behalf of the Carrier: <br> <br>
								by<br> &nbsp;&nbsp;As Agents
						</span></td>
					</tr>
				</table>
			</td>


		</tr>
	</table>
	<div class="page-break">

	
	

						 <table border="1" width="90%" cellpadding="0" cellspacing="0" bgcolor="FFFFFF" bordercolor="#cccccc" align="center">
						  <tr>
						   <td class="gridheadercell" colspan="12">CONTAINERS DETAILS</td>
						  </tr>
						 	<tr>
								<td class="gridheadercell">S.No</td>
								<td class="gridheadercell">Voyage</td>
								<td class="gridheadercell">CUST.</td>
								<td class="gridheadercell">POL</td>
								<td class="gridheadercell">POD</td>
<!-- 								<td class="gridheadercell">POD</td> -->
								
								<td class="gridheadercell">TYPE</td>
								<td class="gridheadercell">CONTAINER_NO</td>
								<td class="gridheadercell">SLOT_SIZE</td>
					
								<td class="gridheadercell">WEIGHT</td>
								<td class="gridheadercell">IMCO</td>
					
								<td class="gridheadercell">REFER</td>
								<td class="gridheadercell">Remarks</td>
							</tr>
						  <c:set var="index" value="0"></c:set>  
						  <c:forEach var="slotmessageList" items="${generalInvoiceList.slotMsgContainerList}" varStatus="theCount">
							  <tr>
								<td class="tablespace"><span class=normal>${theCount.count}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.voyage}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.mloname}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.pol}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.pod}</span></td>
				
								<td class="tablespace"><span class=normal>${slotmessageList.containerType}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.containerNO}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.slotsize}</span></td>
				
								<td class="tablespace"><span class=normal>${slotmessageList.weight}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.imco}</span></td>
				
								<td class="tablespace"><span class=normal>${slotmessageList.refer}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.remarks}</span></td>
							</tr>
						  </c:forEach>
						 </table>
						 
						 </div>
						 <!-- <br><br><br><br><br><br> <br><br><br><br><br><br> -->
					 </c:if> 
					 <c:if test="${object1.subject.contains('Stack Usage')}">
					 	 <table border="1" width="90%" cellpadding="0" cellspacing="0" bgcolor="FFFFFF" bordercolor="#cccccc" align="center">
						  <tr>
						   <td class="gridheadercell" colspan="12">CONTAINERS DETAILS</td>
						  </tr>
						 	<tr>
								<td class="gridheadercell">S.No</td>
								<td class="gridheadercell">Voyage</td>
								<td class="gridheadercell">CUST.</td>
								<td class="gridheadercell">POL</td>
								<td class="gridheadercell">POD</td>
								<td class="gridheadercell">TYPE</td>
								<td class="gridheadercell">CONTAINER_NO</td>
								<td class="gridheadercell">SLOT_SIZE</td>
					
								<td class="gridheadercell">WEIGHT</td>
								<td class="gridheadercell">IMCO</td>
					
								<td class="gridheadercell">REFER</td>
								<td class="gridheadercell">Remarks</td>
							</tr>
						  <c:set var="index" value="0"></c:set>  
						  <c:forEach var="slotmessageList" items="${generalInvoiceList.stackUsageContList}" varStatus="theCount">
							  <tr>
								<td class="tablespace"><span class=normal>${theCount.count}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.voyage}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.mloname}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.pol}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.pod}</span></td>
				
								<td class="tablespace"><span class=normal>${slotmessageList.containerType}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.containerNO}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.slotsize}</span></td>
				
								<td class="tablespace"><span class=normal>${slotmessageList.weight}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.imco}</span></td>
				
								<td class="tablespace"><span class=normal>${slotmessageList.refer}</span></td>
								<td class="tablespace"><span class=normal>${slotmessageList.remarks}</span></td>
							</tr>
						  </c:forEach>
						 </table><!-- <br><br><br><br><br><br> <br><br><br><br><br><br> -->
					 </c:if>
					 <!-- stackUsageContList -->
					</td>
				</tr>
				
			  <tr>
			   <!-- <TD class="normal" style="text-align: right">Page 2 of 2</TD> -->
			   <td style="width: 90%;text-align: right"><!-- Page <span style="font-weight: bold">2</span> of 
			   <span style="font-size: 16px; font-weight: bold">2</span> --></td>
			  </tr>
			 </table>
<!-- 			 <br><br><br><br><br><br> <br><br><br><br><br><br> -->
			 <table  border=0 bordercolor="" cellspacing="0" cellpadding="2" align="center">										
					<tr>
				
				<td class="" colspan="10" align="center"><span class=footer-text> ${object1.companyAddress}</span></td>
				</tr>
				<tr>
					<td colspan="10" align="center">
						<span class=footer-text><b>Tel.:</b> ${object1.companyPhoneNo}</span>
						<span class=footer-text><b>FAX:</b> ${object1.companyFaxNo}</span>
						<span class=footer-text><b>e-mail:</b> ${object1.companyEmail}</span>
					</td>
				</tr>
			</table>
			</c:if>
		</div>
<!-- 		<br><br><br><br><br><br> <br><br><br><br><br><br>  -->
			 
		</div>
	</body>
</html>




























































































