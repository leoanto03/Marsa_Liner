<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<html>
<head>

<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta name="GENERATOR" content="IBM WebSphere Studio">
<meta http-equiv="Content-Style-Type" content="text/css">


<title>Marsa Ocean-Purchase Order</title>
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
</style>
</head>
	<body>
		<c:set var="object1" value="${puchaseOrder}" />
		<c:set var="object2" value="${vesselVoyageWithInvoiceNo}" />
		
		<table class="width_100" align="center" border="0" cellPadding="0" cellSpacing="0">
			<tr>
				<td>
				<br>
			<br>
			<table border="0" width="100%" cellpadding="0" cellspacing="0" bgcolor="FFFFFF" bordercolor="" align="center">		
				<tr>
					<td><img src='/MARSALINER/img/marsalogo.png'/>'</td>
				</tr>
			</table>
			<br>
			<br>
				<font size="5" face="arial"><b>Purchase Order</b></font>
				<p>
				<table width=100% align="center" border="0" cellPadding="0" cellSpacing="0">
					<tr>
						<td width=24% height=100%>
						<table width="100%" border="0" cellspacing="0" cellpadding="2">	
							<tr>	
								<td class="width_20" align="left"><font face="arial" size="2"> <b>Purchase No</b> : ${object1.purchaseOrderNo}<br><br></font></td>
								<td class="width_20" align="left"><font face="arial" size="2"> <b>Vessel</b> : ${object1.vessel}<br><br></font></td>
								<td class="width_20" align="left"><font face="arial" size="2"> <b>Contact Person</b> :${object1.contactPerson}<br><br></font></td>
							</tr>
							<tr>	
								<td class="width_20" align="left"><font face="arial" size="2"> <b>Voyage</b> : ${object1.voyage}<br><br></font></td>
								<td class="width_20" align="left"><font face="arial" size="2"> <b>Port Of Supply</b> : ${object1.port}<br><br></font></td>
								<td class="width_20" align="left"><font face="arial" size="2"> <b>Fax No.</b> :${object1.faxNo}<br><br></font></td>
							</tr>
							<tr>	
								<td class="width_20" align="left"><font face="arial" size="2"> <b>Supplier Name</b> :${object1.supplierName}<br><br></font></td>
								<td class="width_20" align="left"><font face="arial" size="2"> <b>Telephone No.</b> : ${object1.telephoneNo}<br><br></font></td>
								<td class="width_20" align="left"><font face="arial" size="2"> <b>Address</b> :${object1.address}<br><br></font></td>
							</tr>
						</table>
						</td>
						<td width=2% height=100%><br>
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
									<tr>
										<th class="width_35" align="center"><span class="bold">Type of Fuel</span></th>
										<th class="width_15" align="center"><span class="bold">Qty Req(Mt)</span></th>							
										<th class="width_10" align="center"><span class="bold">Grade</span></th>
										<th class="width_15" align="center"><span class="bold">Amount/unit</span></th>
										<th class="width_15" align="center"><span class="bold">Qty Supplied(Mt)</span></th>
										<th class="width_15" align="center"><span class="bold">Platts Bunkerwire</span></th>
										<th class="width_15" align="center"><span class="bold">BW Platts - Port</span></th>
										<th class="width_20" align="center"><span class="bold">Amount</span></th>
									</tr>
								</thead>
								<tbody>
									<c:forEach var="obj" items="${puchaseOrder.purchaseTable}"> 
										<tr>
											
											<td class="subcolor width_35 text-wrap" align="left"  valign="top" nowrap="nowrap">
												<font class="bold" face="arial" size="2">${obj.typeOfFuel}</font>
											</td>


											<td class="subcolor width_15" align="right" nowrap="nowrap"><span
												class="normal">${obj.qtyReq}
											</span></td>
											<td class="subcolor width_10" align="right" nowrap="nowrap"><span
												class="normal"> ${obj.grade} </span></td>
											<td class="subcolor width_15" align="right" nowrap="nowrap"><span
												class="normal"> <fmt:formatNumber type="number"
														pattern="#,##0.00" value="${obj.amountUnit}" />
											</span></td>
											<td class="subcolor width_15" align="right" nowrap="nowrap"><span
												class="normal">${obj.qtySupplied}
											</span></td>
											<td class="subcolor width_15" align="right" nowrap="nowrap"><span
												class="normal"> ${obj.marketRateDtl} </span></td>
											<td class="subcolor width_10" align="right" nowrap="nowrap"><span
												class="normal"> ${obj.bwPlattsPort} </span></td>
											<td class="subcolor width_20" align="right" nowrap="nowrap"><span
												class="normal"> <fmt:formatNumber type="number"
														pattern="#,##0.00" value="${obj.amount}" />
											</span></td>
										</tr>
										
									</c:forEach>									
										
										<tr>
											<td class="width_35" align="right" valign="top">
											</td>
											<td class="width_15" align="right" valign="top">
											</td>
											<td class="width_10" align="right">
											</td>
											<td class="width_15" align="right">
												<span class="normal"> <b>
												Total</b></span></td>
											<td class="width_15" align="right">
												<span class="normal"><b><fmt:formatNumber type="number"
														pattern="#,##0.00" value="${object1.totalBunkerQty}" /> 
												</b></span></td>
											<td class="width_10" align="right">
											</td>
											<td class="width_10" align="right">
											</td>
											<td class="width_20" align="right">
												<span class="normal"><b><fmt:formatNumber type="number"
														pattern="#,##0.00" value="${object1.totalBunkerValue}" /> 
												</b></span></td>
										</tr>
								</tbody>		
							</table>					
						</td>
					</tr>
					<tr>
						<td colspan="5"><br>
						</td>                  
					</tr>
					<tr>
						<td colspan="6">
							<table width="100%" border="0" cellspacing="0" cellpadding="2">	
							<tr>	
								<td class="width_20" align="left"><font face="arial" size="2"> <b>Due Date</b> : ${object1.supplyDate}<br><br></font></td>
								<td class="width_20" align="left"><font face="arial" size="2"> <b>Remarks</b> : ${object1.remarks}<br><br></font></td>
							</tr>
						</table>
						</td>
					</tr>
					<tr>
						<td colspan="7"><br>
						</td>                  
					</tr>
					<tr>
						<td colspan="8">
							<table width="100%" border="0" cellspacing="0" cellpadding="2">
								<tr>
									<td align="center"><span><font face="arial"
											size="2">Office 1810 Citadel Tower, Business Bay,
												Dubai, UAE Tel.:+971 48346896 e-mail: ${object1.mailId}</font></span></td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
				</td>
			</tr>
		</table>
	</body>
</html>
