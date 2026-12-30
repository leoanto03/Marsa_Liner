<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
	<head>
		<style>
			.wrapper-md {
			  padding: 4px 20px !important;
              margin-bottom: 20px !important;
			}
			.panel-default {
			 /*  border-color: #ddd; */
			}
			.panel-default-form {
			  margin-bottom: 5px;
			  border: 0px;
			}
			.panel {
			  margin-bottom: 20px;
			  background-color: #fff;
			  /* border: 1px solid transparent; */
			  border-radius: 4px;
			  /* -webkit-box-shadow: 0 1px 1px rgba(0, 0, 0, .05);
			  box-shadow: 0 1px 1px rgba(0, 0, 0, .05); */
			}
			.row {
			  margin-right: -15px;
			  margin-left: -15px;
			}
			.col-xs-1, .col-sm-1, .col-md-1, .col-lg-1, .col-xs-2, .col-sm-2, .col-md-2, .col-lg-2, .col-xs-3, .col-sm-3, .col-md-3, .col-lg-3, .col-xs-4, .col-sm-4, .col-md-4, .col-lg-4, .col-xs-5, .col-sm-5, .col-md-5, .col-lg-5, .col-xs-6, .col-sm-6, .col-md-6, .col-lg-6, .col-xs-7, .col-sm-7, .col-md-7, .col-lg-7, .col-xs-8, .col-sm-8, .col-md-8, .col-lg-8, .col-xs-9, .col-sm-9, .col-md-9, .col-lg-9, .col-xs-10, .col-sm-10, .col-md-10, .col-lg-10, .col-xs-11, .col-sm-11, .col-md-11, .col-lg-11, .col-xs-12, .col-sm-12, .col-md-12, .col-lg-12 {
			  position: relative;
			  min-height: 1px;
			  padding-right: 15px;
			  padding-left: 15px;
			}
			.col-lg-1, .col-lg-2, .col-lg-3, .col-lg-4, .col-lg-5, .col-lg-6, .col-lg-7, .col-lg-8, .col-lg-9, .col-lg-10, .col-lg-11, .col-lg-12 {
			  float: left;
			}
			@media (min-width: 1200px){
				.col-lg-1, .col-lg-2, .col-lg-3, .col-lg-4, .col-lg-5, .col-lg-6, .col-lg-7, .col-lg-8, .col-lg-9, .col-lg-10, .col-lg-11, .col-lg-12 {
				  float: left;
				}
				.col-lg-12 {
				  width: 100%;
				}
			}
			@media (min-width: 1200px){
			.col-lg-6 {
			  width: 50%;
			}
			.col-lg-1, .col-lg-2, .col-lg-3, .col-lg-4, .col-lg-5, .col-lg-6, .col-lg-7, .col-lg-8, .col-lg-9, .col-lg-10, .col-lg-11, .col-lg-12 {
			  float: left;
			}
			}
			.text-center {
			  text-align: center !important;
			}
			.text-left {
			  text-align: left;
			}
			.text-right {
			  text-align: right;
			}
			.m-n {
			  margin: 0 !important;
			}
			.no-border {
			  border: 0px;
			}
			fieldset {
			  min-width: 0;
			  padding: 0;
			  margin: 0;
			  border: 0;
			}
			legend {
			  display: block;
			  width: 100%;
			  padding: 0;
			  margin-bottom: 20px;
			  font-size: 21px;
			  line-height: inherit;
			  color: #333;
			  border: 0;
			  border-bottom: 1px solid #e5e5e5;
			}
			table {
			  border-spacing: 0;
			  border-collapse: collapse;
			}
			table {
			  background-color: transparent;
			}
			td, th {
			  padding: 5px;
			}
			th {
			  text-align: left;
			}
			.width_20{
			  width: 20%;
			}
			.width_100{
				width: 100%;
			}
			.width_55{
				width: 55%;
			}
			.width_50{
				width: 50%;
			}.width_40{
				width: 40%;
			}
			.width_35{
				width: 35%;
			}
			.width_75 {
			  width: 75%;
			}
			.col-xs-12 {
			  width: 80%;
			}
			.col-xs-1, .col-xs-2, .col-xs-3, .col-xs-4, .col-xs-5, .col-xs-6, .col-xs-7, .col-xs-8, .col-xs-9, .col-xs-10, .col-xs-11, .col-xs-12 {
			  float: left;
			}
			.col-xs-1, .col-sm-1, .col-md-1, .col-lg-1, .col-xs-2, .col-sm-2, .col-md-2, .col-lg-2, .col-xs-3, .col-sm-3, .col-md-3, .col-lg-3, .col-xs-4, .col-sm-4, .col-md-4, .col-lg-4, .col-xs-5, .col-sm-5, .col-md-5, .col-lg-5, .col-xs-6, .col-sm-6, .col-md-6, .col-lg-6, .col-xs-7, .col-sm-7, .col-md-7, .col-lg-7, .col-xs-8, .col-sm-8, .col-md-8, .col-lg-8, .col-xs-9, .col-sm-9, .col-md-9, .col-lg-9, .col-xs-10, .col-sm-10, .col-md-10, .col-lg-10, .col-xs-11, .col-sm-11, .col-md-11, .col-lg-11, .col-xs-12, .col-sm-12, .col-md-12, .col-lg-12 {
			  position: relative;
			  min-height: 1px;
			  padding-right: 15px;
			  padding-left: 15px;
			}
			
			
			.padding-left-10 {
			  padding-left: 10px !important;
			}
			.col-xs-4 {
			  width: 33.33333333%;
			}
			.form-group {
			  margin-bottom: 5px !important;
			}
			.bold {
			  font-weight: bold;
			}
			.bg-bank-accounts{
			background-color:#cfdadd
			}
			.text-font-size-15p{
				font-size: 15px;
			}
			.text-font-size-20p{
				font-size: 20px;
			}
			
			.height-38p{
				height: 38px;
			}
			.padding-top-10 {
				padding-top: 10px !important;
			}
			.padding-top-20 {
				padding-top: 20px !important;
			}
			.padding-top-30{
				padding-top: 30px !important;
			}
			.padding-top-40{
				padding-top: 40px !important;
			}
			.padding-top-50{
				padding-top: 50px !important;
			}
			.padding-top-55{
				padding-top: 55px !important;
			}
			.padding-top-60{
				padding-top: 60px !important;
			}
			
		@page {
		  size: A4;
	      margin: 7mm auto 7mm auto;
		}
		 .page {
	        width: 190mm;
	        
	        padding: 10mm;
	        margin: 5mm auto 5mm auto;
	      
	        border-radius: 5px;
	        background: white;
	        border: solid;
	    }
		@media print {
				 html, body {
				    width: 190mm;
				    height: 297mm;
				  }
				
			  a[href]:after {
			    content: " (" attr(href) ")";
			  }
		  	#section-to-print {
				position: absolute !important;
				left: 0 !important;
				top: 90px !important;
			}
			
			
		}
			
			
		</style>
	</head>
	 
	<body style="font-family: Calibri;">
	<c:set var="object1" value="${charterReportList}" />
	<c:set var="objUser" value="${userName}" />
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<div class="wrapper-md">
					  <div class="wrapper-md row">
							     <div class="col-sm-12 col-md-12 col-lg-12 width_100 pull-left">
					  			<div class="col-sm-3 col-md-3 col-lg-3">
						     		<img src="/MARSALINER/img/marsalogo.png">
								</div>
					  			<div class="col-sm-6 col-md-6 col-lg-6 width_50">
						     		<fieldset class="b-a">
					  					<legend class="width_70 text-center no-border m-n" style="font-size:25px"><b>Marsa Liner Shipping LLC</b></legend>
					  					<legend class="width_70 text-center no-border m-n" style="font-size:15px">P.O. Box 23174, Business Bay, Dubai UAE</legend>
					  				</fieldset>
								</div>
								</div>
					  </div>
					  <div id="generatePdf">
							<div class="row page" id="section-to-print">
							     <div class="col-sm-12 col-md-12 col-lg-12 width_100 pull-left">
								     <div class="col-sm-6 col-md-6 col-lg-6 width_50">
									    <div class="form-group">
								     		<label class="control-label" style="padding-top: 7px;margin-bottom: 0;text-align: right;">Date : ${object1.date}</label>
								     		<label class="control-label" style="padding-top: 7px;margin-bottom: 0;text-align: right;"></label>					     		
								     	</div>
								     	<div class="form-group">					     		
								     		<label class="control-label" style="padding-top: 7px;margin-bottom: 0;text-align: right;">Charter Hire No : ${object1.srNo}</label>
								     		<label class="control-label" style="padding-top: 7px;margin-bottom: 0;text-align: right;"> </label>
								     	</div>
								     </div>
							     </div>						      
							      <div class="col-sm-12 col-md-12 col-lg-12 width_100" st-table="displayedCollection" st-safe-src="rowCollection">
						     		<fieldset class="b-a">
							      		<legend class="width_100 text-center no-border m-n"><b>CHARTER HIRE STATEMENT</b></legend>
							      		
							      		<legend class="width_100 text-center no-border m-n text-font-size-20p">Vessel: ${object1.vesselName}</legend>
							      	
										<table align="center" width="100%">
											<thead border="1">
												<tr>
													<th colspan=1 class="width_2 no-border height-38p"></th>
													<th colspan=1 class="width_70 height-38p text-center no-border"></th>
													<th colspan=1 class="width_20 text-center height-38p bold" style="background-color: #bfbbbb8f; border-width: 2px; border-style: solid;">
													Total in USD
													</th>							
												</tr>
											</thead>
											<tbody>
												<tr>
													<td class="width_2 bold">A</td>
													<td class="width_70">
														<div class="col-xs-8 text-left bold">
															PERIOD
														</div>													
													</td>
													<td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;"></td>
												</tr>
												<tr>
													<td class="width_2"></td>
													<td class="width_70">											
														<div class="padding-top-10 row">
															<div class="col-xs-12">
																<div class="col-xs-4">
																	<div class="form-group">
																		From
																	</div>												
																</div>
																<div class="col-xs-4">
																	<div class="form-group">
																		<span>${object1.fromDate}</span>
																	</div>												
																</div>
															</div>
															<div class="col-xs-12">
																<div class="col-xs-4">
																	<div class="form-group">
																		Till
																	</div>												
																</div>
																<div class="col-xs-4">
																	<div class="form-group">
																		<span>${object1.toDate}</span>														
																	</div>												
																</div>
															</div>
															<div class="col-xs-12">
																<div class="col-xs-4">
																	<div class="form-group">
																		i.e.
																	</div>												
																</div>
																<div class="col-xs-4">
																	<div class="form-group">
																		<span>
																	  ${object1.days}  </span>
																		days x 
																		<span>
																		USD</span>
																		${object1.perDayUSD} pdpr
																	</div>												
																</div>
															</div>
														</div>
													</td>
													<td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">
														
														<div class="padding-top-20 row">														
															<div class="col-xs-12">															
																<div class="text-right form-group padding-top-55">
																	<span>${object1.charterAmount}</span>																
																</div>
															</div>
														</div>
																								 
													</td>
												</tr>
												<tr>
	                                             <td class="width_2 bold">B</td>
	                                             <td class="width_70">
	                                              <div class="col-xs-8 text-left bold">
	                                               Address Commission (2.5%)
	                                              </div>
	                                             </td>
	                                             <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">
	                                             <div class="row">														
															<div class="col-xs-12">															
																<div class="text-right form-group">
																	<span>${object1.addCommission}</span>																
																</div>
															</div>
														</div>
	                                             </td> 
	                                            </tr>
												<tr>
	                                             <td class="width_2 bold">C</td>
	                                             <td class="width_70">
	                                              <div class="col-xs-8 text-left bold">CHARTERER'S EXPENSE
	                                              </div>
	                                             </td>
	                                             <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;"></td> 
	                                            </tr>
	                                            <c:if test="${object1.communication != null && object1.communication!= 0}">
	                                            <tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-4">
	                                                 <div class="form-group">
	                                                  Communication
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">
	                                               <div class="row">              
	                                                <div class="col-xs-12">               
	                                                 <div class="text-right form-group font-red">
	                                                  <span>${object1.communication}</span>                
	                                                 </div>
	                                                </div>
	                                               </div>                       
	                                              </td>
	                                             </tr>
												</c:if>
	                                            <c:if test="${object1.entertainment != null && object1.entertainment != 0}">
	                                             <tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-4">
	                                                 <div class="form-group">
	                                                  EVR
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">
	                                               <div class="row">              
	                                                <div class="col-xs-12">               
	                                                 <div class="text-right form-group font-red">
	                                                  <span>${object1.entertainment}</span>                
	                                                 </div>
	                                                </div>
	                                               </div>                       
	                                              </td>
	                                             </tr>
												</c:if>
	                                            <c:if test="${object1.victualing != null && object1.victualing != 0}">
	                                             <tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-4">
	                                                 <div class="form-group">
	                                                  Victualling
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">
	                                               <div class="row">              
	                                                <div class="col-xs-12">               
	                                                 <div class="text-right form-group font-red">
	                                                  <span>${object1.victualing}</span>                
	                                                 </div>
	                                                </div>
	                                               </div>                       
	                                              </td>
	                                             </tr>
												</c:if>
	                                            <c:if test="${object1.lashing != null && object1.lashing!= 0}">
	                                             <tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-4">
	                                                 <div class="form-group">
	                                                  Lashing Expense
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">
	                                               <div class="row">              
	                                                <div class="col-xs-12">               
	                                                 <div class="text-right form-group font-red">
	                                                  <span>${object1.lashing}</span>                
	                                                 </div>
	                                                </div>
	                                               </div>                       
	                                              </td>
	                                             </tr>
												</c:if>
	                                            <c:if test="${object1.ls1 != null && object1.ls1!= 0}">
	                                             <tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-4">
	                                                 <div class="form-group">
	                                                  Comm/EVR
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">
	                                               <div class="row">              
	                                                <div class="col-xs-12">               
	                                                 <div class="text-right form-group font-red">
	                                                  <span>${object1.ls1}</span>                
	                                                 </div>
	                                                </div>
	                                               </div>                       
	                                              </td>
	                                             </tr>
												</c:if>
	                                            <c:if test="${object1.ls2 != null && object1.ls2 != 0}">
	                                             <tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-4">
	                                                 <div class="form-group">
	                                                  Comm/EVR/Lashing
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">
	                                               <div class="row">              
	                                                <div class="col-xs-12">               
	                                                 <div class="text-right form-group font-red">
	                                                  <span>${object1.ls2}</span>                
	                                                 </div>
	                                                </div>
	                                               </div>                       
	                                              </td>
	                                             </tr>
												</c:if>
	                                            <c:if test="${object1.survey != null && object1.survey!= 0}">
	                                             <tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-4">
	                                                 <div class="form-group">
	                                                  Survey
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">
	                                               <div class="row">              
	                                                <div class="col-xs-12">               
	                                                 <div class="text-right form-group font-red">
	                                                  <span>${object1.survey}</span>                
	                                                 </div>
	                                                </div>
	                                               </div>                       
	                                              </td>
	                                             </tr>
												</c:if>
	                                            <c:if test="${object1.offhireBunker != null && object1.offhireBunker!= 0}">
	                                             <tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-4">
	                                                 <div class="form-group">
	                                                  Bunker(DEL/REDEL)
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">
	                                               <div class="row">              
	                                                <div class="col-xs-12">               
	                                                 <div class="text-right form-group font-red">
	                                                  <span>${object1.offhireBunker}</span>                
	                                                 </div>
	                                                </div>
	                                               </div>                       
	                                              </td>
	                                             </tr>
												</c:if>
	                                            <c:if test="${object1.miscAgency != null && object1.miscAgency!= 0}">
	                                             <tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-4">
	                                                 <div class="form-group">
	                                                  Misc. Agency
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">
	                                               <div class="row">              
	                                                <div class="col-xs-12">               
	                                                 <div class="text-right form-group font-red">
	                                                  <span>${object1.miscAgency}</span>                
	                                                 </div>
	                                                </div>
	                                               </div>                       
	                                              </td>
	                                             </tr>
												</c:if>
												<c:forEach var="otherExpLis" items="${object1.otherExpensesList}">
	                                            <c:if test="${otherExpLis.otherExpensesTypePart != null && otherExpLis.otherExpensesTypePart != ''}">
	                                             <tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-10">
	                                                 <div class="form-group">
	                                                  <span><b>${otherExpLis.otherExpensesTypePart}</b></span>
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">                     
	                                              </td>
	                                             </tr>
												</c:if>
	                                            <c:if test="${otherExpLis.otherExpensesType != null && otherExpLis.otherExpensesType != ''}">
	                                             <tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-10">
	                                                 <div class="form-group">
	                                                  <span>${otherExpLis.otherExpensesType}</span>
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;"> 
	                                               <div class="row">    
	                                              <div class="col-xs-12">
	                                                 <div class="text-right form-group">
	                                                  <span>${otherExpLis.otherExpensesAmount}</span>       
	                                                </div>            
	                                               </div>              
	                                               </div>                  
	                                              </td>
	                                             </tr>
												</c:if>
												</c:forEach>
												<tr>
													<td class="width_2 bold">D</td>
													<td class="width_70">
														<div class="col-xs-8 text-left bold">OWNER EXPENSE
														</div>
													</td>
													<td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;"></td>	
												</tr>
												<c:forEach var="ownerExpLis" items="${object1.ownerExpensesList}">
	                                            <c:if test="${ownerExpLis.ownerExpensesTypePart != null && ownerExpLis.ownerExpensesTypePart != ''}">
	                                             <tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-10">
	                                                 <div class="form-group">
	                                                  <span><b>${ownerExpLis.ownerExpensesTypePart}</b></span>
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">                     
	                                              </td>
	                                             </tr>
												</c:if>
	                                            <c:if test="${ownerExpLis.ownerExpensesType != null && ownerExpLis.ownerExpensesType != ''}">
	                                             <tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-10">
	                                                 <div class="form-group">
	                                                  <span>${ownerExpLis.ownerExpensesType}</span>
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;"> 
	                                              <div class="col-xs-12">
	                                                 <div class="text-right form-group">
	                                                  <span>${ownerExpLis.ownerExpensesAmount}</span>
	                                                </div>            
	                                               </div>                    
	                                              </td>
	                                             </tr>
												</c:if>
												</c:forEach>
												
												<c:if test="${object1.insuranceTotal != null && object1.insuranceTotal != 0}">
												<tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-8">
	                                                 <div class="form-group">
	                                                  <span>${object1.insuranceType}</span>
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">
													<div class="col-xs-12">
	                                                 <div class="text-right form-group">
	                                                  <span>${object1.insuranceTotal}</span>
	                                                </div>            
	                                               </div>                    
	                                              </td>
	                                             </tr>
												</c:if>	
												
												
												
												<c:if test="${object1.srNo != null && object1.srNo == 1}">
												<tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-4">
	                                                 <div class="form-group">
	                                                  On-hire Bunker
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">                   
	                                              </td>
	                                             </tr>
												<tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-8">
	                                                 <div class="form-group">
	                                                  <span>${object1.foType}</span>
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 0px 2px; border-style: solid;">
													<div class="col-xs-12">
	                                                 <div class="text-right form-group">
	                                                  <span>${object1.foTotal}</span>
	                                                </div>            
	                                               </div>                    
	                                              </td>
	                                             </tr>
												<tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-8">
	                                                 <div class="form-group">
	                                                  <span>${object1.goType}</span>
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 2px 2px; border-style: solid;">
													<div class="col-xs-12">
	                                                 <div class="text-right form-group">
	                                                  <span>${object1.goTotal}</span>
	                                                </div>            
	                                               </div>                     
	                                              </td>
	                                             </tr>
												</c:if>	
												<c:if test="${object1.srNo != null && object1.srNo > 1}">
												<tr>
	                                              <td class="width_2"></td>
	                                              <td class="width_70">
	                                               <div class="col-xs-12">
	                                                <div class="col-xs-4">
	                                                 <div class="form-group">
	                                                  Others
	                                                 </div>            
	                                                </div>            
	                                               </div>
	                                              </td>
	                                              <td class="width_20" style="border-width: 0px 2px 2px 2px; border-style: solid;">    
	                                              <div class="col-xs-12">
	                                                 <div class="text-right form-group">
	                                                  <span>${object1.other}</span>
	                                                </div>            
	                                               </div>                
	                                              </td>
	                                             </tr>
												</c:if>							
												<tr><td style="padding-top: 25px;"></td></tr>
												
												<tr>
													<td class="width_2"></td>
													<td class="width_70">
														<div class="col-xs-12">
															<div class="col-xs-8">
																<div class="form-group bold">
																	Net Due to Owners
																</div>																									
															</div>												
														</div>
													</td>
	                                                 <td class="width_20" style="background-color: #bfbbbb8f; border-width: 2px 2px 2px 2px; border-style: solid;">
	                                                  <div class="row">              
	                                                   <div class="col-xs-12">               
	                                                    <div class="text-right form-group font-red bold">
	                                                     <span>${object1.total}</span>                
	                                                    </div>
	                                                   </div>
	                                                  </div>                       
	                                                 </td>
												</tr>	
											</tbody>
										</table>
									</fieldset>
								</div> <!-- /col-sm-12 -->			    
							    <div class="col-sm-12 col-md-12 col-lg-12 width_100">
										<div class="form-group padding-left-10" style="padding-left:10px">Owners Banking Details:</div>
						     		<fieldset class="b-a" style="border: solid;">
									<div class="col-sm-8 col-md-8 col-lg-8" style="padding-top : 10px;">
									<div class="col-sm-12 col-md-12 col-lg-12">
										<c:choose>
											<c:when test="${empty object1.bankDetailList}">
												<div class="form-group">
													<label class="control-label">${object1.bankDetails}</label>
												</div>
											</c:when>
											<c:otherwise>
												<div class="form-group">
													<c:forEach var="ob" items="${object1.bankDetailList}">
														<label class="control-label">${ob}</label>
														<br>
													</c:forEach>
												</div>
											</c:otherwise>
										</c:choose>
									</div>
								</div>
									</fieldset>
							    </div>		    
					   </div> <!-- /generatePdf -->
				 </div>
			</div>
		</div>
		</div>
	</body>
</html>
v