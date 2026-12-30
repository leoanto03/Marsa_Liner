<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Quotation</title>
<style type="text/css">
body {
	background-color: #FFFFFF;
	color: #333366;
	font-family: 'Times New Roman';
}

.form-horizontal {
	margin-right: -15px;
	margin-left: -15px;
}

.padding-20p {
	padding: 20px;
}

.custom-color-1 .table-striped>thead>tr>th {
	color: #fff;
	border-bottom: 1px solid rgba(255, 255, 225, .15);
	border-left: 1px solid rgba(255, 255, 225, .15);
	border-top: 1px solid rgba(255, 255, 225, .15);
	background: #42a5f5 !important;
}

@media print
   {
      .remarks{text-overflow :ellipsis !important; width:200px !important;  overflow:hidden !important;}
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

.footer {
	width: 100%;
	position: fixed;
	bottom: 0px;
}

.footer-text {
	font-family: Arial, Helvetica, sans-serif;
	font-size: 8pt;
	font-style: normal;
	font-weight: normal;
	color: #000000;
	text-decoration: none;
}

.header-bg {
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

.bold {
	font-weight: bold;
}
</style>
</head>
<body>
 <c:set var="fullobj" value="${lQuotationobj}" />
 <c:set var="usrnameObject" value="${userName}" />
 <form class="form-horizontal" action="printCashbankpayment">
  <c:forEach var="object1" items="${fullobj}">
   <table align="center" class="padding-20p" border="0" cellpadding="0" width="95%" cellspacing="0">
    <tr>
     <td>
      <table width="100%" border="0" cellspacing="0" cellpadding="2">
       <tr>
        <td colspan=3 align="center">
         <font face="arial" size="4">
          <b>
           Quotation
           <br>
           <br>
          </b>
         </font>
        </td>
       </tr>
       <tr>
        <td class="width_20" align="left">
         <font face="arial" size="2">
          <b>Quotation No</b>
          : ${object1.quotationNo}
          <br>
          <br>
         </font>
        </td>
        <td class="width_10" align="left">
         <font face="arial" style="margin-buttom: 10px" size="2">
          <b>Customer</b>
          :
          <br>
         </font>
        </td>
        <td class="width_20" align="left">
         <font face="arial" size="2">
          ${object1.mloCode},
          <br>
          ${object1.address}
          <br>
         </font>
        </td>
        <td class="width_20" align="left">
         <font face="arial" size="2">
          <b>Quotation Dt</b>
          :${object1.dataOfIssue}
          <br>
          <br>
         </font>
        </td>
       </tr>
       <tr>
        <td class="width_20" align="left">
         <font face="arial" size="2">
          <b>Quotation Type</b>
          : ${object1.quotationType}
          <br>
          <br>
         </font>
        </td>
        <td class="width_10" align="left">
         <font face="arial" style="margin-buttom: 10px" size="2">
          <b>Vessel</b>
          :
          <br>
         </font>
        </td>
        <td class="width_20" align="left">
         <font face="arial" size="2"> ${object1.vessel}</font>
        </td>
        <td class="width_20" align="left">
         <font face="arial" size="2">
          <b>Voyage</b>
          :${object1.voyage}
          <br>
          <br>
         </font>
        </td>
       </tr>
      </table>
      <!-- Detail Table ---- Starts -->
      <c:forEach var="charge" items="${object1.charges}">
       <table class="table table-striped b-t b-light" width=100% border="1" bordercolor="" cellspacing="0" cellpadding="2" align="center">
        <c:forEach var="chargesDetails" items="${charge.chargesDetails}">
         <thead>
          <tr>
           <th colspan=1 class="borderclass">TERMS OF SHIPMENT</th>
           <th class="width_10" align="center">
            <span class="bold">SERVICE</span>
           </th>
           <th class="width_10" align="center">
            <span class="bold">FROM PORT</span>
           </th>
           <!-- <th class="width_20 text-wrap" align="center"><span class="bold">Sub Account Name</span></th> -->
           <th class="width_10" align="center">
            <span class="bold">TO PORT</span>
           </th>
           <th class="width_20" align="center">
            <span class="bold">PAYER</span>
           </th>
           <th class="width_10" align="center">
            <span class="bold">PAYMENT CENTER</span>
           </th>
           <th class="width_10" align="center">
            <span class="bold">VALID FROM</span>
           </th>
           <th class="width_10" align="center">
            <span class="bold">VALID TILL</span>
           </th>
           <th class="width_10 remarks" align="center" >
            <span class="bold"> Remarks</span>
           </th>
          </tr>
         </thead>
         <tbody>
          <tr>
           <td colspan=1 class="borderclass">${chargesDetails.termsofshipment}</td>
           <td class="subcolor width_10" align="left" valign="top">
            <font face="arial" size="2"> ${chargesDetails.sectorName} </font>
           </td>
           <td class="subcolor width_10" align="left" valign="top">
            <font class="bold" face="arial" size="2">${chargesDetails.pol}</font>
           </td>
           <td class="subcolor width_10" align="left" valign="top">
            <font class="bold" face="arial" size="2">${chargesDetails.pod}</font>
           </td>
           <td class="subcolor width_10" align="left" valign="top">
            <span class="normal"> ${chargesDetails.payerCode}, </span>
            <br>
            <span class="normal"> ${chargesDetails.address} </span>
           </td>
           <td class="subcolor width_10" align="left" valign="top">
            <font face="arial" size="2"> ${chargesDetails.payment}</font>
           </td>
           <td class="subcolor width_20" align="left" valign="top" nowrap="nowrap">
            <span class="normal"> ${chargesDetails.validFrom} </span>
           </td>
           <td class="subcolor width_10" align="left" valign="top" nowrap="nowrap">
            <span class="normal"> ${chargesDetails.validTill} </span>
           </td>
           <td class="subcolor width_10 remarks" align="left" valign="top" nowrap="nowrap">
            <br>
            <span class="normal "> ${chargesDetails.remarks} </span>
           </td>
          </tr>
          
          <tr>
          <th colspan=1 class="borderclass" align="left" style="font-size: 15px;">LUMP SUM</th>
           <th colspan=1 class="width_10" align="left" style="font-size: 12px;">
            <span class="bold">QTY-1&nbsp;:&nbsp;&nbsp; ${chargesDetails.qty1}</span>
           </th>
           <th  colspan=2 class="width_10" align="left">
            <span class="bold">RATE-1&nbsp;:&nbsp;&nbsp;${chargesDetails.rate1}</span>
           </th>         
            <th colspan=1 class="width_10" align="left">
            <span class="bold">QTY-2&nbsp;:&nbsp;&nbsp;${chargesDetails.qty2}</span>
           </th>
           <th colspan=2 class="width_20" align="left">
            <span class="bold">RATE-2&nbsp;:&nbsp;&nbsp;${chargesDetails.rate2}</span>
           </th>
           <th colspan=1 class="width_10" align="left" style="font-size: 13px;">
            <span class="bold">QTY-3&nbsp;:&nbsp;&nbsp;${chargesDetails.qty3}</span>
           </th>
           <th  colspan=1 class="width_10" align="left">
            <span class="bold">RATE-3&nbsp;:&nbsp;&nbsp;${chargesDetails.rate3}</span>
           </th>
          </tr>
          
          <tr>
           <th class="width_10" align="center" colspan=3>
            <span class="bold">TYPE OF CHARGES</span>
           </th>
           <th class="width_10" align="center">
            <span class="bold">M20</span>
           </th>
           <th class="width_10" align="center">
            <span class="bold">M40</span>
           </th>
           <!-- <th class="width_20 text-wrap" align="center"><span class="bold">Sub Account Name</span></th> -->
           <th class="width_10" align="center">
            <span class="bold">M45</span>
           </th>
           <th class="width_20" align="center">
            <span class="bold">D20</span>
           </th>
           <th class="width_10" align="center">
            <span class="bold">D40</span>
           </th>
           <th class="width_10" align="center">
            <span class="bold">D45</span>
           </th>
          </tr>
          <c:forEach var="handson" items="${chargesDetails.handson}">
           <tr>
            <td class="subcolor width_10" align="left" valign="top" colspan=3>
             <font face="arial" size="2"> ${handson.Type} </font>
            </td>
            <td class="subcolor width_10" align="right" valign="top">
             <font class="bold" face="arial" size="2">${handson.M20}</font>
            </td>
            <td class="subcolor width_10" align="right" valign="top">
             <font face="arial" size="2"> ${handson.M40} </font>
            </td>
            <td class="subcolor width_10" align="right" valign="top">
             <font class="bold" face="arial" size="2">${handson.M45}</font>
            </td>
            <td class="subcolor width_10" align="right" valign="top">
             <font class="bold" face="arial" size="2">${handson.D20}</font>
            </td>
            <%-- <td class="subcolor width_20 text-wrap" align="left"  valign="top" nowrap="nowrap">
										<font class="bold" face="arial" size="2">${ob.subAccountName}</font>
									</td> --%>
            <td class="subcolor width_10" align="right" valign="top">
             <span class="normal"> ${handson.D40} </span>
            </td>
            <td class="subcolor width_20" align="right" valign="top" nowrap="nowrap">
             <span class="normal"> ${handson.D45} </span>
            </td>
           </tr>
          </c:forEach>
          <!-- write -->
         </tbody>
        </c:forEach>
       </table>
      </c:forEach>
      <!-- Detail Table ---- Endss -->
     </td>
    </tr>
   </table>
  </c:forEach>
 </form>
</body>
</html>