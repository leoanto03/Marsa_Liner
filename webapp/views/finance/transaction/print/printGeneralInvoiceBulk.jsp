<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<html>
<head>

<!-- <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1"> -->
<%@ page contentType="text/html; charset=UTF-8" %>
<meta name="GENERATOR" content="IBM WebSphere Studio">
<meta http-equiv="Content-Style-Type" content="text/css">


<title>Marsa Ocean-General Invoice</title>
<style>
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

@page {
	size: A4; /* auto is the initial value */
	margin: 2mm; /* this affects the margin in the printer settings */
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

</head>
	<body>
		
		<c:forEach var="object1" items="${printBulkGenInvoiceList.lBulkInvBean}" varStatus="loopCounter">	
		<%-- <c:set var="object2" value="${vesselVoyageWithInvoiceNo}" /> --%>
		<div id="content" class="break_page">
		<c:if test="${!loopCounter.first}">
			<DIV style="page-break-after:always;"></DIV>
		</c:if>
			<table class="width_100" height="95%" align="center" border="0" cellPadding="0" cellSpacing="0">
				<tr>
					<td>				
					<table border="0" class="padding-top-10" width="100%" cellpadding="0" cellspacing="0" bgcolor="FFFFFF" bordercolor="" align="center">		
						<tr>
							<td><c:choose>
							<c:when test="${object1.issuerProfile.profileCode == 'EXPRESS'}">
								<c:set var="issuerProfile" value="${object1.issuerProfile}" />
								<%@ include file="/views/finance/invoice/expressLetterhead.jspf" %>
								<c:if test="${object1.checkVATDate =='Y'}">
									<span class=normal><b>VAT Reg. No. : TRN${issuerProfile.taxRegistrationNo}</b></span>
								</c:if>
							</c:when>
							<c:otherwise>
							<c:if test="${object1.location == 'DUBAI'}">
							<img src="/MARSALINER/img/marsalogo.png">
							<c:if test="${object1.checkVATDate =='Y'}">
							<br>
						<span class=normal><b>VAT Reg. No. : TRN100441908900003</b></span>
						</c:if>
							</c:if>
							<c:if test="${object1.location == 'SINGAPORE'}">
							<img src="/MARSALINER/img/marsalogo.png"></c:if> 	
							<c:if test="${object1.location == 'AMERICA'}">
							<img src="/MARSALINER/img/America_logo.jpg"></c:if> 	
							<c:if test="${object1.location == 'INDIA'}">
							</c:if>
							</c:otherwise>
							</c:choose>
							</td>
						</tr>
					</table>				
					<font size="4" class="padding-top-10" face="arial"><b>
						<c:if test="${object1.checkVATDate =='Y'}">
							 TAX INVOICE 
						</c:if><c:if test="${object1.checkVATDate =='N'}">
							   INVOICE 
						</c:if></b></font>
					<p>
					<table width=100% align="center" border="0" cellPadding="0" cellSpacing="0">
						<tr>
							<td width=24% height=100%>
								<table width=100% align="left" border="1" height=100%  bordercolor="" cellPadding="0" cellSpacing="0">
									<tr>
										<td valign="top" class="tablespace padding-5p">
											<span class="normal bold">
													 ${object1.mloName} ,<br>
													${object1.customerAddress} <br><br>	
													${object1.customerAddress1} <br><br>								
													Tel No.: ${object1.customerPhoneNo} | Fax No.: ${object1.customerFaxNo}<br>
													Email: ${object1.customerEmail}
													<c:if test="${object1.checkVATDate =='Y'}">
													<br>VAT Reg. No. : ${object1.vatno}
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
										<td valign="top" class="padding-left-5"><span class="normal">
										<b>Customer :  ${object1.customerName}</b><br>
											<b>Inv. No :  ${object1.invoiceNo}<br>
											Inv. Date : ${object1.invoiceDate}<br>	
											<c:if test="${object1.voyage !=''}">	
											Voyage : ${object1.voyage}
											</c:if>	
											<c:if test="${object1.voyage ==''}">
											Voyage : -	
											<br>
											</c:if>		
											<br>													    
											<c:if test="${object1.vesselName !=''}">	
											 Vessel : ${object1.vesselName}	
											</c:if>
											<c:if test="${object1.vesselName ==''}">	
											 Vessel : -	
											</c:if>	
											<br>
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
										   		<br><br>				
											</b></span>
										</td>							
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
											<th class="width_70" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">Description of Charges</span></th>
											<!-- <th class="width_20" align="center"><span class="bold">Sub Account</span></th> -->							
											<th class="width_15" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">TC Amount (${object1.currencyName})</span></th>
											<th class="width_15" height="10" align="center" style="border-right: 0pt;"><span class="normal bold">BC Amount (${object1.companyCurrency})</span></th>
											</c:if>
										</tr>
									</thead>
									<tbody>
										<%-- <tr  border="0">
											<td colspan="4" class="width_60" align="left" valign="top" class="tablespace">
													<span class="normal"> ${object1.subject}</span>
											</td>												
										</tr>	 --%>
										<c:forEach var="ob" items="${object1.giDtl}"  varStatus="theCount"> 
											<tr class="description">
											<c:if test="${object1.checkVATDate =='Y'}">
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
													
													<c:if test="${object1.vesselName ==''}">
													<c:choose>
													    <c:when test="${empty ob.vesselCode}">
															<font class="" face="arial" size="2"></font>												        
													    </c:when>
													    <c:otherwise>
													        <font class="" face="arial" size="2"> <b>Vessel:</b> ${ob.vesselName} </font>
													    </c:otherwise>
													</c:choose>	
													</c:if>
													
													<c:if test="${object1.voyage ==''}">														
													<c:choose>
													    <c:when test="${empty ob.voyageCode}">
															<font class="" face="arial" size="2"></font>												        
													    </c:when>
													    <c:otherwise>
													        <font class="" face="arial" size="2"> <b>Voyage:</b> ${ob.voyageCode} </font><br>
													    </c:otherwise>
													</c:choose>	
													</c:if>
													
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
												${ob.tcAmount} 
												</span></td>
												<td class="subcolor width_10" height="10" align="right" nowrap="nowrap" style="border-right: 0pt;"><span class="normal"> 
												${ob.bcAmount} 
												</span></td>
												</c:if>
												<c:if test="${object1.checkVATDate =='N'}">
										
												<td class="subcolor width_70" height="10" align="left" valign="top" style="border-right: 0pt;">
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
													
													<c:if test="${object1.vesselName ==''}">
													<c:choose>
													    <c:when test="${empty ob.vesselCode}">
															<font class="" face="arial" size="2"></font>												        
													    </c:when>
													    <c:otherwise>
													        <font class="" face="arial" size="2"> <b>Vessel:</b> ${ob.vesselName} </font>
													    </c:otherwise>
													</c:choose>	
													</c:if>
													
													<c:if test="${object1.voyage ==''}">														
													<c:choose>
													    <c:when test="${empty ob.voyageCode}">
															<font class="" face="arial" size="2"></font>												        
													    </c:when>
													    <c:otherwise>
													        <font class="" face="arial" size="2"> <b>Voyage:</b> ${ob.voyageCode} </font><br>
													    </c:otherwise>
													</c:choose>	
													</c:if>
													<%-- <c:choose>
													    <c:when test="${empty ob.sectorCode}">
															<font face="arial" size="2"></font>												        
													    </c:when>
													    <c:otherwise>
													        <font face="arial" size="2"> <b>Service:</b> ${ob.sectorCode} - ${ob.sectorName}</font>
													    </c:otherwise>
													</c:choose>  --%>
												</td>
												
												<%-- <td class="subcolor width_20 text-wrap" align="left"  valign="top" nowrap="nowrap">
													<font class="bold" face="arial" size="2">${ob.subAccountName}</font>
												</td> --%>
												
					
												<td class="subcolor width_15" height="10" align="right" nowrap="nowrap" style="border-right: 0pt;">
												<span class="normal"> 
												${ob.tcAmount} 
												</span></td>
												<td class="subcolor width_15" height="10" align="right" nowrap="nowrap" style="border-right: 0pt;"><span class="normal"> 
												${ob.bcAmount} 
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
												<td class="width_70 normal" height="150" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
												<td class="width_15 normal" height="150" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
												<td class="width_15 normal" height="150" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>	
										  </c:if>
											  
												</tr>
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
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalTCamount}" />
													</b></span>
												</td>
												<td class="width_10" align="right">
													<span class="normal"> <b> <!-- total BC Amount (USD) -->  
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalBCamount}" />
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
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalTCamount+object1.totvattcamount}" />
													</b></span>
												</td>
												<td class="width_10" align="right">
													<span class="normal"> <b> <!-- total BC Amount (USD) -->  
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalBCamount+object1.totvatbcamount}" />
													</b></span></td>
													</tr>
													 </c:if>
													  <c:if test="${object1.checkVATDate =='N'}">
											<tr>
												<td class="width_70" align="left" valign="top">
													<span class="normal"><b>Exchange Rate: ${object1.exchangeRate}</b></span>
													<span class="normal" style="float:right; padding-right:10px;"><b>Total</b></span>												
												</td>
												<!-- <td class="width_20" align="right" valign="top">
												</td> -->
												<td class="width_15" align="right">
													<span class="normal"><b><!-- total TC Amount -->
													<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalTCamount}" />
													</b></span>
												</td>
												<td class="width_15" align="right">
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
						<span class="normal"><b>E and O.E.</b><br>
						${object1.totalTCAmountInWords} <br>
						${object1.totalBCAmountInWords} </span>
					</td>
				</tr> 
				<!-- <tr>
					<td align="left" class="tablespace">
						<span class="normal"><br>
							<font style="font-style: italic;"><b>Note:<br>
							IN CASE OF ANY DISCREPANCIES ,
							PLEASE NOTIFY WITHIN 10 DAYS FROM THE DATE OF RECEIPT</b></font>
						</span></td>
				</tr> -->
				<tr>
					<td class="padding-top-10"><span class="normal">	
					<b><u>BANK DETAILS</u></b></span></td>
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
									style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px; border: black;">
									<tr>
										<td>
											<table align=left border=1 cellPadding=0 cellSpacing=0
												class="width_100" height=100%
												style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px; border: black;">
	
												<c:choose>
													<c:when test="${object1.location ==  'INDIA'}">
													</c:when>
													<c:when test="${object1.location ==  'SRILANKA'}">
													</c:when>
													<c:when test="${object1.location== 'DUBAI'}">
														</c:when>
													
													<c:when
														test="${object1.location =='SINGAPORE'}">
													</c:when>
													
													<c:otherwise>
															<table>
    <tr>
     <td style="display:block; min-height:150px;">
 </td>
    </tr>
</table>

	
													</c:otherwise>
												</c:choose>
	
	
	
											</table>
										</td>
										<td border=0 cellPadding=2 cellSpacing=0  class="width_10">
										</td>
										<td>
											<table border=0 cellPadding=2 cellSpacing=0 class="width_100">
												<c:choose>
													<c:when	test="${object1.location =='SINGAPORE'}">
														<tr>
															<td>
																<table class="width_100" border=0 cellspacing=0
																	cellpadding=0>
																	<tr>
																		<td class="bold text_right">&nbsp;&nbsp;&nbsp;&nbsp;FOR MARSALINER 
																		SHIPPING L.L.C 
																		</td>
																	</tr>
																	<tr>
																		<td class="bold text_right padding-top-30">&nbsp;&nbsp;&nbsp;&nbsp;${object1.invoiceCreatedUser}</td>
																	</tr>
																</table>
															</td>
														</tr>
													</c:when>
													<c:otherwise>
														<tr>
															<td>
																<table class="width_100" border=0 cellspacing=0
																	cellpadding=0>
																	<tr>
																		<td class="bold text_right">&nbsp;&nbsp;&nbsp;&nbsp;FOR MARSALINER
																		 SHIPPING L.L.C </td>
</td>
																	</tr>
																	<tr>
																		<td class="bold text_right padding-top-30">&nbsp;&nbsp;&nbsp;&nbsp;${object1.invoiceCreatedUser}</td>
																	</tr>
																</table>
															</td>
														</tr>
													</c:otherwise>
												</c:choose>
											</table>
										</td>
									</tr>
								</table>
					<!-- Detail table - ends -->
					</c:otherwise>
					</c:choose>
						
					</td>
				</tr>
				<tr>
				   <!-- <td class="normal">***This is a Computer Generated BL and does
				    not requires signature and seal*****</td> -->
				   		<!-- <TD class="normal" style="text-align: right">Page 1 of 2</TD> -->
				   	   <!-- Add Page Numbering in HTML using &p; and &P -->
	            	<td style="width: 90%;text-align: right">Page 
	            	<span style="font-weight: bold">1</span> of <span style="font-size: 16px; font-weight: bold">2</span> 	            	</td>
				</tr>
				
				
			</table>
			
<!-- 			 <br><br> <br><br> -->
			 <DIV style="page-break-after:always;"></DIV>
			 <br><br>
			 <table width="100%">
			 	<tr>
					<td class="" colspan="10" align="center">
						<c:if test="${object1.blRelated == 'Y'}">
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
						  <c:forEach var="slotmessageList" items="${object1.slotMsgContainerList}" varStatus="theCount">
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
						  <c:forEach var="slotmessageList" items="${object1.stackUsageContList}" varStatus="theCount">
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
			   <td style="width: 90%;text-align: right">Page <span style="font-weight: bold">2</span> of 
			   <span style="font-size: 16px; font-weight: bold">2</span></td>
			  </tr>
			 </table>
<!-- 			 <br><br><br><br><br><br> <br><br><br><br><br><br> -->
	 <table id="footer" border=0 bordercolor="" cellspacing="0" cellpadding="2" align="center">										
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
		</div>
		</c:forEach>	
	</body>
</html>
