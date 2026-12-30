<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<html>
<head>

<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta name="GENERATOR" content="IBM WebSphere Studio">
<meta http-equiv="Content-Style-Type" content="text/css">


<title>Marsa Ocean-Debit Note</title>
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
.padding-left-5{
	padding-left: 5px;
}
.padding-5p{
	padding: 5px;
}

.padding-top-30{
	padding-top: 30px;
}
.line-height-23p{
line-height: 23px;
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
    position: fixed;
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
.description, .description td {
	border-bottom: 1pt solid #fff;
	border-top: 1pt solid #fff;
}

.description1, .description1 td {
	border-bottom: 0px solid #fff;
}

.gridheadercell {
	color: #000000;
	background: #ffe6a2;
	text-align: center;
	FONT-FAMILY: Arial;
	FONT-SIZE: 8pt;
	padding: 2px;
	font-weight: bold;
}


</style>
</head>
	<body>
		<c:set var="object1" value="${debitNodeList}" />
		<c:set var="object2" value="${vesselVoyageWithInvoiceNo}" />
		<c:set var="payercountry" value="${payerIndia}" />
	
		
		<table class="width_100" height="100%" align="center" border="0" cellPadding="0" cellSpacing="0">
			<tr>
				<td>
				<br>
			<br>
			<table border="0" width="100%" cellpadding="0" cellspacing="0" bgcolor="FFFFFF" bordercolor="" align="center">		
				<tr>
					<td><img src='/MARSALINER/img/marsalogo.png'/>'</td>
				</tr>
				
			</table>
			<c:if test="${object1.debitNoteNo.contains('SIDR')}">
					<span class=normal><b>GST Reg. No.: </b> </span>
				</c:if> <br>
				<br>
				<font size="4" face="arial"><b>DEBIT NOTE </b></font>
					
				<p>
				<table width=100% align="center" border="0" cellPadding="0" cellSpacing="0">
					<tr>
						<td width=24% height=100%>
							<table width=100% align="left" border="1" height=100%  bordercolor="" cellPadding="0" cellSpacing="0">
								<tr>
									<td valign="top" class="tablespace padding-5p">
										<span class="normal bold">
											<font class="bold" face="arial" size="2"> ${object1.acctHeadName} ,</font><br>
											<font  face="arial" size="2">${object1.payerAddress}${object1.payerAddress1}</font><br><br>									
											<font face="arial" size="2"> Telephone: ${object1.payerTelNo} | Fax: ${object1.payerFaxNo} </font><br>
											<font class="" face="arial" size="2"> Email: ${object1.payerEmail}</font><br>
											<!-- companyName, company address, phoneno, fax -->
											
											<c:if test="${object1.acctHeadName.contains('NEPCON SHIPPING LLC')}">
													<!-- <tr>
														<td width=25% align=left> -->
														<span class=normal><b> &nbsp;VAT Reg. No.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </b></span>
														<!-- </td><td> -->
														<span class=normal><b>   :   </b></span><!-- </td>
													</tr> -->
												</c:if>
										</span>
									</td>
								</tr>
							</table>
						</td>
						<td width=2% height=100%><br>
						</td>
						<td width=24% height=100%>
							<table width=100% align="left" border="1" height=100%  bordercolor="" cellPadding="0" cellSpacing="0">
								<tr>
									
									<td valign="top" class="padding-left-5"><span class="normal">
										<b>Debit Note No :  ${object1.debitNoteNo}<br>
										Date : ${object1.debitNoteDate}<br>
										<c:choose>
    										<c:when test="${object1.ofRefNo != null && object1.ofRefNo != 'null' && object1.ofRefNo != ''}">
        										Reference. No : ${object1.ofRefNo}<br>
										    </c:when>    
    										<c:otherwise>
    											Reference. No : ${object1.invoiceNo}<br>
										    </c:otherwise>
										</c:choose>
											
										  <c:if test="${vesselVoyageWithInvoiceNo.vesselvoyagelist.size() < 2 }" >										
									 <c:forEach	var="obkk" items="${vesselVoyageWithInvoiceNo.vesselvoyagelist}">						    
										Voyage : ${obkk.vesselName}<br> 
									    Vessel : ${obkk.voyage}<br><br>
									    </c:forEach>
									    </c:if>
									    <c:if test="${vesselVoyageWithInvoiceNo.vesselvoyagelist.size() >1 }" >
								    	Voyage :  <br> 
									    Vessel : <br> 
									    </c:if>
									   <!--  &nbsp;BL No. :  BL No
									    	&nbsp;Sailing Date :&nbsp; Fetch slDate - sailing date<br>
									    	&nbsp;Exchange Rate :&nbsp; fetch exchange Rate  -->
										</b></span>
									</td>							
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td colspan="3"><br>
						</td>                  
					</tr>
					<tr>
						<td colspan="4">
							<table class="table table-striped b-t b-light" align="left" border="1"  bordercolor="" cellPadding="0" cellSpacing="0" width=100%>
								<thead>					
									<tr class="description1">
										<th class="width_50" height="10" align="center"  style="border-right: 0pt;"><span class="bold">Description of Charges</span></th>
										<!-- <th class="width_20" align="center"><span class="bold">Sub Account</span></th>		 -->					
										<th class="width_25" height="10" align="center" nowrap="nowrap"  style="border-right: 0pt;"><span class="bold"> Amount (${object1.currencyCode})</span></th>
										<th class="width_25" height="10" align="center" nowrap="nowrap" style="border-right: 0pt;"><span class="bold"> Amount (${object1.companyCurrency})</span></th>
										
									</tr>
								</thead>
								<tbody>
									<tr  border="0">
										<td colspan="4" class="width_60" height="10" align="left" valign="top" class="tablespace"  style="border-right: 0pt;">
												<span class="normal"><b>Subject :   ${object1.narration}</b></span>
										</td>												
									</tr>	
									<c:forEach var="ob" items="${debitNodeList.debittables}" varStatus="status" > 
										<tr class="description">
											<td class=" width_50" align="left" valign="top" height="10"  style="border-right: 0pt;">
												<span class=normal>
												<font face="arial" size="2"> Sub Group Code:- ${ob.subGroupCode}  </font><br>
												<font class="bold" face="arial" size="2">${ob.subGroupName}</font><br>									
												<font face="arial" size="2"> Account Code:- ${ob.drdtlAccountHead}</font><br>
												<font face="arial" size="2"> Sub Account Code:- ${ob.subAcctName}</font><br>
												<font class="bold" face="arial" size="2">${ob.accountHeadName}</font><br>
												<font class="bold" face="arial" size="2"> Narration:- ${ob.dtlNarration}</font>
												<%-- <c:forEach var="obb" items="${vesselVoyageWithInvoiceNo.vesselvoyagelist[status.index]}"> --%>
												<font class="bold" face="arial" size="2"> Vessel:- ${vesselVoyageWithInvoiceNo.vesselvoyagelist[status.index].vesselName} </font>
												<font class="bold" face="arial" size="2"> Voyage:- ${vesselVoyageWithInvoiceNo.vesselvoyagelist[status.index].voyage}</font>
												<%-- </c:forEach> --%>
												</span>
											</td>
											
											<%-- <td class="subcolor width_20 text-wrap" align="left"  valign="top" nowrap="nowrap">
												<font class="bold" face="arial" size="2">${ob.subAcctName}</font>
											</td> --%>
											
				                            <c:if test="${!object1.debitNoteNo.contains('SIDR')}">
				                            
											<td class="subcolor width_25" align="right" height="10" nowrap="nowrap"  style="border-right: 0pt;">
											<span class="normal"> 
											${ob.tcAmount} 
											</span></td>
											<td class="subcolor width_25" align="right" height="10" nowrap="nowrap" style="border-right: 0pt;"><span class="normal"> 
											${ob.bcAmount} 
											</span></td>
											
											</c:if>
											
											<c:if test="${object1.debitNoteNo.contains('SIDR')}">
											
											<td class="subcolor width_25" align="right" height="10" nowrap="nowrap"  style="border-right: 0pt;">
											<span class="normal"> 
											<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${ob.tcAmount}" />
											</span></td>
											<td class="subcolor width_25" align="right" height="10" nowrap="nowrap" style="border-right: 0pt;">
											<span class="normal"> 
											<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${ob.bcAmount}" />
											</span></td>
											
											</c:if>
											
										</tr>
										<tr class="description blank_row">
								            <td bgcolor="#FFFFFF" colspan="" height="10"  style="border-right: 0pt;">&nbsp;</td>
								            <td bgcolor="#FFFFFF" height="10"  style="border-right: 0pt;">&nbsp;</td>
								            <td bgcolor="#FFFFFF" height="10"  style="border-right: 0pt;">&nbsp;</td>
								    	</tr>
									</c:forEach>
									
									<tr class="description">
											<td class="width_70 normal" height="150" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
											<td class="width_25 normal" height="150" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>
											<td class="width_25 normal" height="150" align="left" valign="top" style="border-right: 0pt;"><span class="normal">&nbsp;</span> </td>	
									</tr>						
										<tr>
										<c:if test="${!object1.debitNoteNo.contains('SIDR')}">
											<td class="width_50" align="right" valign="top" style="border-right: 0pt;">
											</td>											
											<td class="width_25" align="right" style="border-right: 0pt;">
												<span class="normal"><b><!-- total TC Amount -->
												${object1.totalTCAmount}</b></span>
											</td>
											<td class="width_25" align="right">
												<span class="normal"> <b> <!-- total BC Amount (USD) -->  
												${object1.totalBCAmount}</b></span></td>
										</c:if>	
										
										<c:if test="${object1.debitNoteNo.contains('SIDR')}">
											<td class="width_50" align="right" valign="top" style="border-right: 0pt;">
											</td>											
											<td class="width_25" align="right" style="border-right: 0pt;">
												<span class="normal"><b><!-- total TC Amount -->
												<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalTCAmount}" />
												</b></span>
											</td>
											<td class="width_25" align="right">
												<span class="normal"> <b> <!-- total BC Amount (USD) -->  
												<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${object1.totalBCAmount}" />
												</b></span></td>
										</c:if>	
											
										</tr>
								</tbody>		
							</table>					
						</td>
					</tr>
				</table>
				</td>
			</tr>
			<tr>
				<td align="left" class="tablespace"><span class="normal"><b>E and O.E.</b><br>
				<!-- Fetch TC Amount in words --> ${object1.totalTCAmountInWords}<br>
				<!-- Fetch BC Amount (USD) in words --> ${object1.totalBCAmountInWords} </span></td>
			</tr>
			
			<td>
			<table align ="right" class="width_100" border=0 cellspacing=0 	cellpadding=0>
				<tr>
														<td class="normal">&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
														&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
																	&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
														
																			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		
															&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
														
																														&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
																														&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
																														&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
																														&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
																														&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
																														&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
														
														&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
														
														<c:choose>
														<c:when test="${object1.debitNoteNo.contains('SIDR')}">
														<b>FOR MARSALINER SHIPPING PTE LTD</b>
														</c:when>
														
														<c:when test="${!object1.debitNoteNo.contains('SIDR')}">
														<b>FOR MARSALINER OCEAN SHIPPING LLC</b>
														</c:when>
														
														</c:choose>
														
														</td>
													</tr>
													
													
													
										<tr>
			<td align="left" class="tablespace"><span class="normal"><br>
					<font style="font-style: italic;"><b>Note:<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
				&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			
																												
													
					
					
					
					
				<b>	${object1.createdUser}</b><br> IN
							CASE OF ANY DISCREPANCIES , PLEASE NOTIFY WITHIN 10 DAYS FROM THE
							DATE OF RECEIPT
							
							</b>
							</font>
							</span>
							</td>
							</tr>
							</table>
					
	
					<%-- </b>&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;${object1.createdUser}</font> </span></td>
		</tr>			
												</table>
											</td>
			 --%>
			<tr>
					<c:if test="${object1.paymentCenter == 'C0003' || object1.paymentCenter == 'C0028'}">
					  <td class="padding-top-10"><span class="normal"> <b><u>BANK DETAILS</u> : </u></b></span> <BR></td>
					</c:if>
					<c:if test="${!(object1.paymentCenter == 'C0003' || object1.paymentCenter == 'C0028')}">
					  <td class="padding-top-10"><span class="normal"> <b><u>BANK DETAILS</u> :</b></span> <BR></td>
					</c:if>
					</tr>
			
			<tr>
					<td class="padding-top-10" valign="top">
					
					<table border=0 cellPadding=0 cellSpacing=0 class="width_100"
									style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">
									<tr>
										<td>
											<table align=left border=1 cellPadding=0 cellSpacing=0
												class="width_100" height=100% style="border-left-width: 0px; border-right-width: 0px; border-top-width: 0px; border-bottom-width: 0px;">									
		
 <br>
								
								
												<c:choose>
													
									<c:when test="${object1.paymentCenter== 'C0007'}">
									</c:when>
									
									 <c:when test="${object1.paymentCenter== 'C0016'}">
															</c:when>
									
									<c:when test="${object1.paymentCenter == 'C0003' || object1.paymentCenter == 'C0028'}">
												</c:when>
												
                                                    <c:when test="${object1.paymentCenter == 'C0004' || object1.paymentCenter == 'C0029'}">
												</c:when>
												<c:when test="${object1.companyLocation ==  'INDIA'}">
									</c:when>
									<c:when test="${object1.companyLocation ==  'SRILANKA'}">
									</c:when>
									<c:when test="${object1.companyLocation== 'DUBAI'}">
												  </c:when>
											
									
									<c:when
										test="${object1.companyLocation =='SINGAPORE'}">
												  </c:when>
									
													<c:otherwise>
													</c:otherwise>
								
								
								
								
								
								
								
								
								
								
								
								
									 
								</c:choose>
							</table>
						</td>
					
			</tr>
		</table>
	<br><br><br><br><br><br><br><br>
	<table border="1" width="90%" cellpadding="0" cellspacing="0"
		bgcolor="FFFFFF" bordercolor="#cccccc" align=center>
		<tr>
			<td class="gridheadercell" colspan="13">CONTAINERS DETAILS</td>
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
			<td class="gridheadercell">Slot Loss</td>
		</tr>
		<c:set var="index" value="0"></c:set>
		<%
			int i = 1;
		%>
		<c:forEach var="slotmessageList" items="${containerList}">
			<tr>
				<td class="tablespace"><span class=normal><%=i++%></span></td>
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
				<td class="tablespace"><span class=normal>${slotmessageList.slotloss}</span></td>
			</tr>
		</c:forEach>
	</table>
			
	</body>
</html>


